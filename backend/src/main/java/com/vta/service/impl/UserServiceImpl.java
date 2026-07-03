package com.vta.service.impl;

import com.vta.dto.request.UserRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.UserResponse;
import com.vta.entity.Role;
import com.vta.entity.User;
import com.vta.enums.RoleType;
import com.vta.exception.BadRequestException;
import com.vta.exception.DuplicateResourceException;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.UserMapper;
import com.vta.repository.RoleRepository;
import com.vta.repository.UserRepository;
import com.vta.service.interfaces.AuditService;
import com.vta.service.interfaces.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final AuditService auditService;

    @Override
    public PagedResponse<UserResponse> getAllUsers(int page, int size, String sortBy, String sortDir, String search) {
        Sort sort = sortDir.equalsIgnoreCase("asc") ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);

        Page<User> users = search != null && !search.isEmpty()
            ? userRepository.findByUsernameContainingIgnoreCaseOrEmailContainingIgnoreCase(search, search, pageable)
            : userRepository.findAll(pageable);

        List<UserResponse> content = users.getContent().stream()
            .map(userMapper::toResponse)
            .collect(Collectors.toList());

        return PagedResponse.<UserResponse>builder()
            .content(content)
            .page(users.getNumber())
            .size(users.getSize())
            .totalElements(users.getTotalElements())
            .totalPages(users.getTotalPages())
            .first(users.isFirst())
            .last(users.isLast())
            .empty(users.isEmpty())
            .build();
    }

    @Override
    public UserResponse getUserById(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public UserResponse createUser(UserRequest request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("User", "username", request.getUsername());
        }
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("User", "email", request.getEmail());
        }

        Set<Role> roles = new HashSet<>();
        if (request.getRoles() != null) {
            for (RoleType roleType : request.getRoles()) {
                Role role = roleRepository.findByName(roleType)
                    .orElseThrow(() -> new ResourceNotFoundException("Role", "name", roleType));
                roles.add(role);
            }
        }

        User user = userMapper.toEntity(request);
        user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        user.setRoles(roles);
        user = userRepository.save(user);

        auditService.log("CREATE_USER", "User", user.getId(), "User created: " + user.getUsername(), "SUCCESS");

        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public UserResponse updateUser(Long id, UserRequest request) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));

        if (!user.getUsername().equals(request.getUsername()) && userRepository.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("User", "username", request.getUsername());
        }
        if (!user.getEmail().equals(request.getEmail()) && userRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("User", "email", request.getEmail());
        }

        userMapper.updateEntity(user, request);

        if (request.getPassword() != null && !request.getPassword().isEmpty()) {
            user.setPasswordHash(passwordEncoder.encode(request.getPassword()));
        }
        if (request.getRoles() != null) {
            Set<Role> roles = new HashSet<>();
            for (RoleType roleType : request.getRoles()) {
                Role role = roleRepository.findByName(roleType)
                    .orElseThrow(() -> new ResourceNotFoundException("Role", "name", roleType));
                roles.add(role);
            }
            user.setRoles(roles);
        }

        user = userRepository.save(user);
        auditService.log("UPDATE_USER", "User", id, "User updated: " + user.getUsername(), "SUCCESS");

        return userMapper.toResponse(user);
    }

    @Override
    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        user.setIsDeleted(true);
        user.setIsActive(false);
        userRepository.save(user);
        auditService.log("DELETE_USER", "User", id, "User deleted: " + user.getUsername(), "SUCCESS");
    }

    @Override
    @Transactional
    public void toggleUserStatus(Long id, boolean isActive) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        user.setIsActive(isActive);
        userRepository.save(user);
        auditService.log(isActive ? "ENABLE_USER" : "DISABLE_USER", "User", id,
            "User " + (isActive ? "enabled" : "disabled") + ": " + user.getUsername(), "SUCCESS");
    }

    @Override
    @Transactional
    public void resetUserPassword(Long id, String newPassword) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("User", "id", id));
        user.setPasswordHash(passwordEncoder.encode(newPassword));
        userRepository.save(user);
        auditService.log("RESET_USER_PASSWORD", "User", id, "Password reset for user: " + user.getUsername(), "SUCCESS");
    }

    @Override
    public List<UserResponse> getAllUsersList() {
        return userRepository.findAll().stream()
            .map(userMapper::toResponse)
            .collect(Collectors.toList());
    }
}

package com.vta.service.interfaces;

import com.vta.dto.request.UserRequest;
import com.vta.dto.response.PagedResponse;
import com.vta.dto.response.UserResponse;

import java.util.List;

public interface UserService {
    PagedResponse<UserResponse> getAllUsers(int page, int size, String sortBy, String sortDir, String search);
    UserResponse getUserById(Long id);
    UserResponse createUser(UserRequest request);
    UserResponse updateUser(Long id, UserRequest request);
    void deleteUser(Long id);
    void toggleUserStatus(Long id, boolean isActive);
    void resetUserPassword(Long id, String newPassword);
    List<UserResponse> getAllUsersList();
}

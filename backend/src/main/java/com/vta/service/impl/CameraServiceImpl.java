package com.vta.service.impl;

import com.vta.dto.response.CameraResponse;
import com.vta.dto.request.CameraRequest;
import com.vta.entity.Camera;
import com.vta.enums.CameraStatus;
import com.vta.exception.ResourceNotFoundException;
import com.vta.mapper.CameraMapper;
import com.vta.repository.CameraRepository;
import com.vta.service.interfaces.CameraService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CameraServiceImpl implements CameraService {

    private final CameraRepository cameraRepository;
    private final CameraMapper cameraMapper;

    @Override
    public List<CameraResponse> getAllCameras() {
        return cameraRepository.findByIsActiveTrue().stream()
            .map(cameraMapper::toResponse)
            .collect(Collectors.toList());
    }

    @Override
    public CameraResponse getCameraById(Long id) {
        Camera camera = cameraRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Camera", "id", id));
        return cameraMapper.toResponse(camera);
    }

    @Override
    @Transactional
    public CameraResponse createCamera(CameraRequest request) {
        Camera camera = cameraMapper.toEntity(request);
        camera.setStatus(CameraStatus.OFFLINE);
        camera = cameraRepository.save(camera);
        return cameraMapper.toResponse(camera);
    }

    @Override
    @Transactional
    public CameraResponse updateCamera(Long id, CameraRequest request) {
        Camera camera = cameraRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Camera", "id", id));
        cameraMapper.updateEntity(camera, request);
        camera = cameraRepository.save(camera);
        return cameraMapper.toResponse(camera);
    }

    @Override
    @Transactional
    public void deleteCamera(Long id) {
        Camera camera = cameraRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Camera", "id", id));
        camera.setIsActive(false);
        camera.setIsDeleted(true);
        cameraRepository.save(camera);
    }

    @Override
    @Transactional
    public void toggleCameraStatus(Long id, boolean isActive) {
        Camera camera = cameraRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Camera", "id", id));
        camera.setIsActive(isActive);
        if (!isActive) {
            camera.setStatus(CameraStatus.DISABLED);
        }
        cameraRepository.save(camera);
    }

    @Override
    public CameraResponse getCameraHealth(Long id) {
        Camera camera = cameraRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Camera", "id", id));
        if (camera.getLastHeartbeatAt() != null
            && camera.getLastHeartbeatAt().isAfter(LocalDateTime.now().minusMinutes(5))) {
            camera.setStatus(CameraStatus.ONLINE);
        } else {
            camera.setStatus(CameraStatus.OFFLINE);
        }
        cameraRepository.save(camera);
        return cameraMapper.toResponse(camera);
    }
}

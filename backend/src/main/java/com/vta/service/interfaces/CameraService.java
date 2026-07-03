package com.vta.service.interfaces;

import com.vta.dto.request.CameraRequest;
import com.vta.dto.response.CameraResponse;

import java.util.List;

public interface CameraService {
    List<CameraResponse> getAllCameras();
    CameraResponse getCameraById(Long id);
    CameraResponse createCamera(CameraRequest request);
    CameraResponse updateCamera(Long id, CameraRequest request);
    void deleteCamera(Long id);
    void toggleCameraStatus(Long id, boolean isActive);
    CameraResponse getCameraHealth(Long id);
}

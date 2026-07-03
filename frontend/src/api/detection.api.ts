import client from './client';
import { VehicleDetection } from '@/types/vehicle.types';
import { PagedResponse } from '@/types/common.types';

export const detectionApi = {
  getAll: (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string }) =>
    client.get<PagedResponse<VehicleDetection>>('/detections', { params }).then((res) => res.data),

  getById: (id: number) =>
    client.get<VehicleDetection>(`/detections/${id}`).then((res) => res.data),

  getByVehicleId: (vehicleId: number, page = 0, size = 10) =>
    client.get<PagedResponse<VehicleDetection>>(`/detections/vehicle/${vehicleId}`, { params: { page, size } }).then((res) => res.data),

  getByCameraId: (cameraId: number, page = 0, size = 10) =>
    client.get<PagedResponse<VehicleDetection>>(`/detections/camera/${cameraId}`, { params: { page, size } }).then((res) => res.data),
};

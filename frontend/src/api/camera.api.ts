import client from './client';
import { Camera, CameraFormData } from '@/types/camera.types';

export const cameraApi = {
  getAll: () =>
    client.get<Camera[]>('/cameras').then((res) => res.data),

  getById: (id: number) =>
    client.get<Camera>(`/cameras/${id}`).then((res) => res.data),

  create: (data: CameraFormData) =>
    client.post<Camera>('/cameras', data).then((res) => res.data),

  update: (id: number, data: Partial<CameraFormData>) =>
    client.put<Camera>(`/cameras/${id}`, data).then((res) => res.data),

  delete: (id: number) =>
    client.delete(`/cameras/${id}`).then((res) => res.data),

  toggleStatus: (id: number, active: boolean) =>
    client.patch(`/cameras/${id}/status?active=${active}`).then((res) => res.data),

  getHealth: (id: number) =>
    client.get<Camera>(`/cameras/${id}/health`).then((res) => res.data),
};

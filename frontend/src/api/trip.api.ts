import client from './client';
import { Trip, Report } from '@/types/common.types';
import { PagedResponse } from '@/types/common.types';

export const tripApi = {
  getAll: (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string; search?: string }) =>
    client.get<PagedResponse<Trip>>('/trips', { params }).then((res) => res.data),

  getById: (id: number) =>
    client.get<Trip>(`/trips/${id}`).then((res) => res.data),

  create: (data: any) =>
    client.post<Trip>('/trips', data).then((res) => res.data),

  update: (id: number, data: any) =>
    client.put<Trip>(`/trips/${id}`, data).then((res) => res.data),

  delete: (id: number) =>
    client.delete(`/trips/${id}`).then((res) => res.data),
};

export const reportApi = {
  getAll: (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string }) =>
    client.get<PagedResponse<Report>>('/reports', { params }).then((res) => res.data),

  getById: (id: number) =>
    client.get<Report>(`/reports/${id}`).then((res) => res.data),

  generate: (data: any) =>
    client.post<Report>('/reports/generate', data).then((res) => res.data),

  download: (id: number) =>
    client.get(`/reports/${id}/download`, { responseType: 'blob' }).then((res) => res.data),

  delete: (id: number) =>
    client.delete(`/reports/${id}`).then((res) => res.data),
};

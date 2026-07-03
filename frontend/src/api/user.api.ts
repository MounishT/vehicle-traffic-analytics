import client from './client';
import { User } from '@/types/auth.types';
import { PagedResponse } from '@/types/common.types';

export const userApi = {
  getAll: (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string; search?: string }) =>
    client.get<PagedResponse<User>>('/users', { params }).then((res) => res.data),

  getList: () =>
    client.get<User[]>('/users/list').then((res) => res.data),

  getById: (id: number) =>
    client.get<User>(`/users/${id}`).then((res) => res.data),

  create: (data: any) =>
    client.post<User>('/users', data).then((res) => res.data),

  update: (id: number, data: any) =>
    client.put<User>(`/users/${id}`, data).then((res) => res.data),

  delete: (id: number) =>
    client.delete(`/users/${id}`).then((res) => res.data),

  toggleStatus: (id: number, active: boolean) =>
    client.patch(`/users/${id}/status?active=${active}`).then((res) => res.data),

  resetPassword: (id: number, newPassword: string) =>
    client.post(`/users/${id}/reset-password?newPassword=${newPassword}`).then((res) => res.data),
};

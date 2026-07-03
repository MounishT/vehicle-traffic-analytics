import client from './client';
import { Alert } from '@/types/common.types';
import { PagedResponse } from '@/types/common.types';

export const alertApi = {
  getAll: (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string; search?: string }) =>
    client.get<PagedResponse<Alert>>('/alerts', { params }).then((res) => res.data),

  getById: (id: number) =>
    client.get<Alert>(`/alerts/${id}`).then((res) => res.data),

  acknowledge: (id: number) =>
    client.patch<Alert>(`/alerts/${id}/acknowledge`).then((res) => res.data),

  getUnacknowledgedCount: () =>
    client.get<number>('/alerts/unacknowledged/count').then((res) => res.data),
};

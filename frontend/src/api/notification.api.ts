import client from './client';
import { Notification } from '@/types/common.types';
import { PagedResponse } from '@/types/common.types';

export const notificationApi = {
  getAll: (page = 0, size = 20) =>
    client.get<PagedResponse<Notification>>('/notifications', { params: { page, size } }).then((res) => res.data),

  getUnreadCount: () =>
    client.get<number>('/notifications/unread-count').then((res) => res.data),

  markAsRead: (id: number) =>
    client.patch(`/notifications/${id}/read`).then((res) => res.data),

  markAllAsRead: () =>
    client.patch('/notifications/read-all').then((res) => res.data),
};

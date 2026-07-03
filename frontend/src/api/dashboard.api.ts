import client from './client';
import { DashboardData } from '@/types/dashboard.types';

export const dashboardApi = {
  getStats: () =>
    client.get<DashboardData>('/dashboard/stats').then((res) => res.data),
};

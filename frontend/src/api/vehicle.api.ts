import client from './client';
import { Vehicle } from '@/types/vehicle.types';
import { PagedResponse } from '@/types/common.types';

export const vehicleApi = {
  getAll: (params?: { page?: number; size?: number; sortBy?: string; sortDir?: string; search?: string }) =>
    client.get<PagedResponse<Vehicle>>('/vehicles', { params }).then((res) => res.data),

  getById: (id: number) =>
    client.get<Vehicle>(`/vehicles/${id}`).then((res) => res.data),

  getByPlateNumber: (plateNumber: string) =>
    client.get<Vehicle>(`/vehicles/plate/${plateNumber}`).then((res) => res.data),

  search: (query: string, page = 0, size = 10) =>
    client.get<PagedResponse<Vehicle>>('/vehicles/search', { params: { query, page, size } }).then((res) => res.data),

  getBrands: () =>
    client.get<string[]>('/vehicles/brands').then((res) => res.data),

  getModelsByBrand: (brand: string) =>
    client.get<string[]>(`/vehicles/brands/${brand}/models`).then((res) => res.data),
};

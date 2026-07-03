export interface PagedResponse<T> {
  content: T[];
  page: number;
  size: number;
  totalElements: number;
  totalPages: number;
  first: boolean;
  last: boolean;
  empty: boolean;
}

export interface Alert {
  id: number;
  type: string;
  severity: string;
  message: string;
  source: string;
  acknowledged: boolean;
  status: string;
  createdAt: string;
  resolvedAt?: string;
  resolvedBy?: string;
  cameraId?: number;
  cameraName?: string;
  vehicleNumber?: string;
}

export interface Notification {
  id: number;
  type: string;
  title: string;
  message: string;
  isRead: boolean;
  createdAt: string;
  metadata?: Record<string, unknown>;
}

export interface Trip {
  id: number;
  vehicleId: number;
  vehicleNumber: string;
  vehiclePlate?: string;
  vehicleType: string;
  driverName: string;
  startTime: string;
  endTime?: string;
  startLocation: string;
  endLocation: string;
  route?: string;
  distance: number;
  duration: number;
  distanceMeters?: number;
  durationSeconds: number;
  startedAt: string;
  status: string;
  averageSpeed: number;
  maxSpeed: number;
  passengerCount: number;
  notes?: string;
}

export interface Report {
  id: number;
  name: string;
  title?: string;
  type: string;
  format: string;
  status: string;
  generatedAt: string;
  createdAt: string;
  createdBy: string;
  startDate?: string;
  endDate?: string;
  fileSize?: number;
  downloadUrl?: string;
}

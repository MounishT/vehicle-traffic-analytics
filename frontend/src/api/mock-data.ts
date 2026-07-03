import type { DashboardData } from '@/types/dashboard.types';
import type { Alert, PagedResponse, Trip, Report, Notification } from '@/types/common.types';
import type { Vehicle, VehicleDetection } from '@/types/vehicle.types';
import type { Camera } from '@/types/camera.types';
import type { User } from '@/types/auth.types';

export const MOCK_USER = {
  id: 1,
  username: 'admin',
  email: 'admin@vta.com',
  firstName: 'System',
  lastName: 'Admin',
  phone: '+1-555-0100',
  avatarUrl: undefined,
  isActive: true,
  isAccountLocked: false,
  lastLoginAt: new Date().toISOString(),
  createdAt: '2024-01-01T00:00:00.000Z',
  roles: ['ADMIN', 'SUPERVISOR', 'TRAFFIC_OFFICER', 'VIEWER'],
  permissions: ['READ', 'CREATE', 'UPDATE', 'DELETE', 'EXPORT', 'MANAGE_USERS', 'MANAGE_CAMERAS', 'MANAGE_REPORTS', 'MANAGE_SETTINGS'],
};

export const MOCK_DASHBOARD: DashboardData = {
  vehicleStats: { totalVehicles: 12543, cars: 8230, bikes: 2104, buses: 876, trucks: 1120, emergencyVehicles: 213, todayCount: 847 },
  trafficStats: { averageSpeed: 52.4, maxSpeed: 128, trafficDensity: 0.73, overspeedCount: 89, detectionRate: 98.2 },
  cameraStats: { activeCameras: 42, offlineCameras: 3, totalCameras: 45 },
  speedStats: { averageSpeed: 52.4, maxSpeed: 128, overspeedCount: 89 },
  tripStats: { onTimeArrivals: 312, lateArrivals: 28, totalTrips: 340 },
  systemHealth: { aiServiceStatus: 'healthy', backendStatus: 'healthy', databaseStatus: 'healthy', cpuUsage: 34.2, memoryUsage: 61.8, storageUsage: 47.5, apiResponseTime: 142, uptime: 345600 },
  vehicleTypeDistribution: [
    { label: 'Car', value: 8230 }, { label: 'Bike', value: 2104 }, { label: 'Bus', value: 876 },
    { label: 'Truck', value: 1120 }, { label: 'Emergency', value: 213 },
  ],
  brandDistribution: [
    { label: 'Toyota', value: 2840 }, { label: 'Honda', value: 1950 }, { label: 'Suzuki', value: 1720 },
    { label: 'Hyundai', value: 1480 }, { label: 'Mahindra', value: 980 }, { label: 'Tata', value: 870 },
    { label: 'Other', value: 2703 },
  ],
  dailyTraffic: [
    { label: 'Mon', value: 1240 }, { label: 'Tue', value: 1380 }, { label: 'Wed', value: 1420 },
    { label: 'Thu', value: 1310 }, { label: 'Fri', value: 1560 }, { label: 'Sat', value: 980 }, { label: 'Sun', value: 720 },
  ],
  hourlyTraffic: [
    { label: '00', value: 45 }, { label: '02', value: 22 }, { label: '04', value: 38 }, { label: '06', value: 210 },
    { label: '08', value: 890 }, { label: '10', value: 760 }, { label: '12', value: 680 }, { label: '14', value: 720 },
    { label: '16', value: 910 }, { label: '18', value: 1050 }, { label: '20', value: 540 }, { label: '22', value: 210 },
  ],
  speedDistribution: [
    { label: '0-20', value: 45 }, { label: '20-40', value: 289 }, { label: '40-60', value: 623 },
    { label: '60-80', value: 421 }, { label: '80-100', value: 156 }, { label: '100+', value: 43 },
  ],
  cameraPerformance: [
    { label: 'Main St', value: 98.2 }, { label: 'Broadway', value: 97.5 }, { label: '5th Ave', value: 96.8 },
    { label: 'Park Rd', value: 95.1 }, { label: 'Elm St', value: 94.7 },
  ],
  weeklyComparison: [
    { label: 'Week 1', value: 7240 }, { label: 'Week 2', value: 8120 }, { label: 'Week 3', value: 7650 },
    { label: 'Week 4', value: 8910 },
  ],
  topBusyRoads: [
    { roadName: 'Main Street', vehicleCount: 3420, averageSpeed: 38.5 },
    { roadName: 'Broadway Ave', vehicleCount: 2890, averageSpeed: 42.1 },
    { roadName: 'Park Road', vehicleCount: 2450, averageSpeed: 45.8 },
    { roadName: 'Elm Street', vehicleCount: 1980, averageSpeed: 51.2 },
    { roadName: 'Oak Avenue', vehicleCount: 1650, averageSpeed: 47.3 },
  ],
  trafficHeatmap: [
    { latitude: 40.7128, longitude: -74.006, intensity: 85, location: 'Main St & Broadway' },
    { latitude: 40.7138, longitude: -74.007, intensity: 72, location: 'Park Rd & Elm St' },
    { latitude: 40.7148, longitude: -74.008, intensity: 63, location: '5th Ave & Oak Ave' },
  ],
};

export const MOCK_VEHICLES: Vehicle[] = [
  { id: 1, plateNumber: 'ABC-1234', type: 'CAR', brand: 'Toyota', model: 'Camry', color: 'White', year: 2022, country: 'US', state: 'CA', confidence: 98.5, firstSeenAt: '2024-01-15T08:30:00Z', lastSeenAt: '2024-07-02T14:22:00Z', totalDetections: 142, imageUrl: '', isBlacklisted: false, isUnauthorized: false },
  { id: 2, plateNumber: 'XYZ-5678', type: 'CAR', brand: 'Honda', model: 'Civic', color: 'Blue', year: 2023, country: 'US', state: 'NY', confidence: 97.2, firstSeenAt: '2024-02-20T09:15:00Z', lastSeenAt: '2024-07-02T13:45:00Z', totalDetections: 98, imageUrl: '', isBlacklisted: false, isUnauthorized: false },
  { id: 3, plateNumber: 'DEF-9012', type: 'BIKE', brand: 'Harley-Davidson', model: 'Street 750', color: 'Black', year: 2021, country: 'US', state: 'TX', confidence: 96.8, firstSeenAt: '2024-03-10T10:00:00Z', lastSeenAt: '2024-07-01T18:30:00Z', totalDetections: 56, imageUrl: '', isBlacklisted: false, isUnauthorized: false },
  { id: 4, plateNumber: 'GHI-3456', type: 'BUS', brand: 'Volvo', model: 'City Bus', color: 'Yellow', year: 2020, country: 'US', state: 'IL', confidence: 99.1, firstSeenAt: '2024-01-05T06:00:00Z', lastSeenAt: '2024-07-02T07:15:00Z', totalDetections: 210, imageUrl: '', isBlacklisted: false, isUnauthorized: false },
  { id: 5, plateNumber: 'JKL-7890', type: 'TRUCK', brand: 'Ford', model: 'F-150', color: 'Red', year: 2023, country: 'US', state: 'FL', confidence: 95.4, firstSeenAt: '2024-04-12T11:30:00Z', lastSeenAt: '2024-07-01T22:00:00Z', totalDetections: 34, imageUrl: '', isBlacklisted: true, isUnauthorized: false },
  { id: 6, plateNumber: 'MNO-1234', type: 'BIKE', brand: 'Yamaha', model: 'MT-07', color: 'Blue', year: 2022, country: 'US', state: 'WA', confidence: 94.7, firstSeenAt: '2024-05-01T15:45:00Z', lastSeenAt: '2024-07-02T12:10:00Z', totalDetections: 22, imageUrl: '', isBlacklisted: false, isUnauthorized: true },
  { id: 7, plateNumber: 'PQR-5678', type: 'CAR', brand: 'Hyundai', model: 'Elantra', color: 'Silver', year: 2023, country: 'US', state: 'AZ', confidence: 98.9, firstSeenAt: '2024-01-20T07:00:00Z', lastSeenAt: '2024-07-02T15:00:00Z', totalDetections: 167, imageUrl: '', isBlacklisted: false, isUnauthorized: false },
  { id: 8, plateNumber: 'STU-9012', type: 'TRUCK', brand: 'Chevrolet', model: 'Silverado', color: 'White', year: 2021, country: 'US', state: 'CO', confidence: 93.2, firstSeenAt: '2024-06-01T09:30:00Z', lastSeenAt: '2024-07-01T20:45:00Z', totalDetections: 15, imageUrl: '', isBlacklisted: false, isUnauthorized: false },
];

export const MOCK_CAMERAS: Camera[] = [
  { id: 1, name: 'Main St - North', location: 'Main Street & Broadway', latitude: 40.7128, longitude: -74.006, type: 'IP', url: 'rtsp://camera1.local/stream', status: 'ONLINE', speedLimit: 45, direction: 'NORTHBOUND', laneCount: 4, lastHeartbeatAt: new Date().toISOString(), isActive: true, rtspUrl: 'rtsp://camera1.local/stream', streamUrl: '' },
  { id: 2, name: 'Broadway - South', location: 'Broadway Avenue & Park Rd', latitude: 40.7150, longitude: -74.008, type: 'IP', url: 'rtsp://camera2.local/stream', status: 'ONLINE', speedLimit: 35, direction: 'SOUTHBOUND', laneCount: 3, lastHeartbeatAt: new Date().toISOString(), isActive: true, rtspUrl: 'rtsp://camera2.local/stream', streamUrl: '' },
  { id: 3, name: 'Park Rd - East', location: 'Park Road & Elm Street', latitude: 40.7135, longitude: -74.010, type: 'IP', url: 'rtsp://camera3.local/stream', status: 'ONLINE', speedLimit: 30, direction: 'EASTBOUND', laneCount: 2, lastHeartbeatAt: new Date().toISOString(), isActive: true, rtspUrl: 'rtsp://camera3.local/stream', streamUrl: '' },
  { id: 4, name: 'Elm St - West', location: 'Elm Street & 5th Ave', latitude: 40.7140, longitude: -74.012, type: 'USB', url: '/dev/video0', status: 'OFFLINE', speedLimit: 25, direction: 'WESTBOUND', laneCount: 2, lastHeartbeatAt: '2024-07-01T10:00:00Z', isActive: false, rtspUrl: '', streamUrl: '' },
  { id: 5, name: 'Highway 101 - NB', location: 'Highway 101, Mile 45', latitude: 40.7200, longitude: -74.020, type: 'RTSP', url: 'rtsp://camera5.local/stream', status: 'ONLINE', speedLimit: 65, direction: 'NORTHBOUND', laneCount: 6, lastHeartbeatAt: new Date().toISOString(), isActive: true, rtspUrl: 'rtsp://camera5.local/stream', streamUrl: '' },
];

export const MOCK_ALERTS: Alert[] = [
  { id: 1, type: 'OVERSPEED', severity: 'HIGH', message: 'Vehicle ABC-1234 detected at 128 km/h in 65 km/h zone', source: 'Highway 101 - NB', acknowledged: false, status: 'ACTIVE', createdAt: '2024-07-02T13:30:00Z', cameraId: 5, cameraName: 'Highway 101 - NB', vehicleNumber: 'ABC-1234' },
  { id: 2, type: 'CAMERA_OFFLINE', severity: 'CRITICAL', message: 'Camera Elm St - West has been offline for 24 hours', source: 'Elm St - West', acknowledged: false, status: 'ACTIVE', createdAt: '2024-07-01T10:00:00Z', cameraId: 4, cameraName: 'Elm St - West' },
  { id: 3, type: 'BLACKLISTED_VEHICLE', severity: 'HIGH', message: 'Blacklisted vehicle JKL-7890 detected at Main St', source: 'Main St - North', acknowledged: true, status: 'RESOLVED', createdAt: '2024-07-02T11:15:00Z', resolvedAt: '2024-07-02T11:45:00Z', resolvedBy: 'admin', cameraId: 1, cameraName: 'Main St - North', vehicleNumber: 'JKL-7890' },
  { id: 4, type: 'WRONG_WAY', severity: 'MEDIUM', message: 'Vehicle detected driving wrong way on Broadway Ave', source: 'Broadway - South', acknowledged: false, status: 'ACTIVE', createdAt: '2024-07-02T12:00:00Z', cameraId: 2, cameraName: 'Broadway - South' },
  { id: 5, type: 'ACCIDENT', severity: 'CRITICAL', message: 'Possible accident detected at Park Rd & Elm St intersection', source: 'Park Rd - East', acknowledged: false, status: 'ACTIVE', createdAt: '2024-07-02T14:05:00Z', cameraId: 3, cameraName: 'Park Rd - East' },
];

function parseBody(data: unknown): Record<string, unknown> {
  if (!data) return {};
  if (typeof data === 'string') {
    try { return JSON.parse(data); } catch { return {}; }
  }
  return data as Record<string, unknown>;
}

const EMPTY_PAGE: PagedResponse<never> = { content: [], page: 0, size: 20, totalElements: 0, totalPages: 0, first: true, last: true, empty: true };

const MOCK_USERS: User[] = [
  { id: 1, username: 'admin', email: 'admin@vta.com', firstName: 'System', lastName: 'Admin', phone: '+1-555-0100', isActive: true, isAccountLocked: false, lastLoginAt: new Date().toISOString(), createdAt: '2024-01-01T00:00:00.000Z', roles: ['ADMIN'], permissions: ['READ', 'CREATE', 'UPDATE', 'DELETE', 'EXPORT', 'MANAGE_USERS', 'MANAGE_CAMERAS', 'MANAGE_REPORTS', 'MANAGE_SETTINGS'] },
  { id: 2, username: 'supervisor', email: 'supervisor@vta.com', firstName: 'Jane', lastName: 'Supervisor', phone: '+1-555-0101', isActive: true, isAccountLocked: false, lastLoginAt: new Date().toISOString(), createdAt: '2024-01-15T00:00:00.000Z', roles: ['SUPERVISOR'], permissions: ['READ', 'CREATE', 'UPDATE', 'EXPORT', 'MANAGE_CAMERAS', 'MANAGE_REPORTS'] },
  { id: 3, username: 'officer', email: 'officer@vta.com', firstName: 'John', lastName: 'Officer', phone: '+1-555-0102', isActive: true, isAccountLocked: false, lastLoginAt: new Date().toISOString(), createdAt: '2024-02-01T00:00:00.000Z', roles: ['TRAFFIC_OFFICER'], permissions: ['READ', 'CREATE', 'UPDATE'] },
  { id: 4, username: 'viewer', email: 'viewer@vta.com', firstName: 'Guest', lastName: 'Viewer', phone: '+1-555-0103', isActive: true, isAccountLocked: false, lastLoginAt: new Date().toISOString(), createdAt: '2024-03-01T00:00:00.000Z', roles: ['VIEWER'], permissions: ['READ'] },
];

const MOCK_TRIPS: Trip[] = [
  { id: 1, vehicleId: 1, vehicleNumber: 'ABC-1234', vehiclePlate: 'ABC-1234', vehicleType: 'CAR', driverName: 'John Doe', startTime: '2024-07-02T08:00:00Z', endTime: '2024-07-02T09:30:00Z', startLocation: 'Downtown', endLocation: 'Airport', route: 'Main St - Highway 101', distance: 45.2, duration: 90, distanceMeters: 45200, durationSeconds: 5400, startedAt: '2024-07-02T08:00:00Z', status: 'COMPLETED', averageSpeed: 52.4, maxSpeed: 78, passengerCount: 2, notes: '' },
  { id: 2, vehicleId: 2, vehicleNumber: 'XYZ-5678', vehiclePlate: 'XYZ-5678', vehicleType: 'CAR', driverName: 'Jane Smith', startTime: '2024-07-02T10:00:00Z', endTime: '2024-07-02T11:15:00Z', startLocation: 'Suburb', endLocation: 'City Center', route: 'Park Rd - Broadway', distance: 32.1, duration: 75, distanceMeters: 32100, durationSeconds: 4500, startedAt: '2024-07-02T10:00:00Z', status: 'COMPLETED', averageSpeed: 45.8, maxSpeed: 65, passengerCount: 1, notes: '' },
  { id: 3, vehicleId: 4, vehicleNumber: 'GHI-3456', vehiclePlate: 'GHI-3456', vehicleType: 'BUS', driverName: 'Mike Johnson', startTime: '2024-07-02T06:00:00Z', endTime: '2024-07-02T22:00:00Z', startLocation: 'Depot', endLocation: 'Depot', route: 'Route 42 - City Loop', distance: 210.5, duration: 960, distanceMeters: 210500, durationSeconds: 57600, startedAt: '2024-07-02T06:00:00Z', status: 'IN_PROGRESS', averageSpeed: 22.1, maxSpeed: 55, passengerCount: 45, notes: '' },
];

const MOCK_DETECTIONS: VehicleDetection[] = [
  { id: 1, vehicleId: 1, plateNumber: 'ABC-1234', vehicleType: 'CAR', vehicleBrand: 'Toyota', vehicleColor: 'White', cameraId: 1, cameraName: 'Main St - North', cameraLocation: 'Main Street & Broadway', trackingId: 'TRK-001', confidence: 98.5, speed: 52, lane: 'Center', direction: 'NORTHBOUND', gpsLatitude: 40.7128, gpsLongitude: -74.006, detectedAt: new Date().toISOString(), imageUrl: '', plateImageUrl: '', detectedPlateNumber: 'ABC-1234', plateConfidence: 99.1, boundingBox: '', status: 'VERIFIED', brandInfo: { brand: 'Toyota', model: 'Camry', confidence: 97.2 }, passengerInfo: { count: 2, seatOccupancy: 0.4, driverCount: 1, frontPassengerCount: 1, rearPassengerCount: 0 } },
  { id: 2, vehicleId: 2, plateNumber: 'XYZ-5678', vehicleType: 'CAR', vehicleBrand: 'Honda', vehicleColor: 'Blue', cameraId: 2, cameraName: 'Broadway - South', cameraLocation: 'Broadway Avenue & Park Rd', trackingId: 'TRK-002', confidence: 97.2, speed: 45, lane: 'Right', direction: 'SOUTHBOUND', gpsLatitude: 40.715, gpsLongitude: -74.008, detectedAt: new Date().toISOString(), imageUrl: '', plateImageUrl: '', detectedPlateNumber: 'XYZ-5678', plateConfidence: 96.8, boundingBox: '', status: 'VERIFIED', brandInfo: { brand: 'Honda', model: 'Civic', confidence: 95.4 }, passengerInfo: { count: 1, seatOccupancy: 0.2, driverCount: 1, frontPassengerCount: 0, rearPassengerCount: 0 } },
];

const MOCK_REPORTS: Report[] = [
  { id: 1, name: 'Daily Traffic Report', title: 'Daily Traffic Report - Jul 1, 2024', type: 'DAILY', format: 'PDF', status: 'COMPLETED', generatedAt: '2024-07-01T23:00:00Z', createdAt: '2024-07-01T23:00:00Z', createdBy: 'admin', startDate: '2024-07-01T00:00:00Z', endDate: '2024-07-01T23:59:59Z', fileSize: 245000, downloadUrl: '' },
  { id: 2, name: 'Weekly Analytics', title: 'Weekly Analytics - Week 26', type: 'WEEKLY', format: 'EXCEL', status: 'COMPLETED', generatedAt: '2024-06-30T23:00:00Z', createdAt: '2024-06-30T23:00:00Z', createdBy: 'admin', startDate: '2024-06-24T00:00:00Z', endDate: '2024-06-30T23:59:59Z', fileSize: 520000, downloadUrl: '' },
  { id: 3, name: 'Speed Violation Report', title: 'Speed Violation Report - Jun 2024', type: 'MONTHLY', format: 'PDF', status: 'GENERATING', generatedAt: '2024-07-01T00:00:00Z', createdAt: '2024-07-01T00:00:00Z', createdBy: 'supervisor', startDate: '2024-06-01T00:00:00Z', endDate: '2024-06-30T23:59:59Z', fileSize: 0, downloadUrl: '' },
];

const MOCK_NOTIFICATIONS: Notification[] = [
  { id: 1, type: 'ALERT', title: 'Overspeed Detected', message: 'Vehicle ABC-1234 exceeded speed limit', isRead: false, createdAt: '2024-07-02T13:30:00Z' },
  { id: 2, type: 'SYSTEM', title: 'Camera Offline', message: 'Elm St - West camera is offline', isRead: false, createdAt: '2024-07-01T10:00:00Z' },
  { id: 3, type: 'INFO', title: 'Report Ready', message: 'Daily Traffic Report is ready for download', isRead: true, createdAt: '2024-07-01T23:00:00Z' },
];

export function getMockResponse(url: string = '', method: string = 'GET', data?: unknown): unknown {
  const body = parseBody(data);

  if (url.endsWith('/dashboard/stats') && method === 'GET') return MOCK_DASHBOARD;
  if (url.endsWith('/auth/me') && method === 'GET') return MOCK_USER;
  if (url.startsWith('/vehicles/search') && method === 'GET') {
    return { content: MOCK_VEHICLES, page: 0, size: 20, totalElements: MOCK_VEHICLES.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<Vehicle>;
  }
  if (url.startsWith('/vehicles') && method === 'GET' && !url.includes('/brands') && !url.includes('/plate/')) {
    return { content: MOCK_VEHICLES, page: 0, size: 20, totalElements: MOCK_VEHICLES.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<Vehicle>;
  }
  if (url.match(/\/vehicles\/\d+$/) && method === 'GET') return MOCK_VEHICLES[0];
  if (url.match(/\/vehicles\/plate\//) && method === 'GET') return MOCK_VEHICLES[0];
  if (url.endsWith('/vehicles/brands') && method === 'GET') return ['Toyota', 'Honda', 'Suzuki', 'Hyundai', 'Ford', 'Chevrolet', 'Volvo', 'Yamaha', 'Harley-Davidson', 'Mahindra', 'Tata'];
  if (url.startsWith('/cameras') && method === 'GET' && !url.includes('/health')) {
    return MOCK_CAMERAS;
  }
  if (url.match(/\/cameras\/\d+$/) && method === 'GET') return MOCK_CAMERAS[0];
  if (url.startsWith('/alerts') && method === 'GET' && url.includes('/unacknowledged/count')) return 2;
  if (url.startsWith('/alerts') && method === 'GET') {
    return { content: MOCK_ALERTS, page: 0, size: 20, totalElements: MOCK_ALERTS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<Alert>;
  }
  if (url.endsWith('/auth/login') && method === 'POST') {
    return { id: MOCK_USER.id, username: MOCK_USER.username, email: MOCK_USER.email, firstName: MOCK_USER.firstName, lastName: MOCK_USER.lastName, accessToken: 'demo-token', refreshToken: 'demo-refresh-token', tokenType: 'Bearer', expiresIn: 86400000, roles: MOCK_USER.roles, permissions: MOCK_USER.permissions };
  }
  if (url.endsWith('/auth/register') && method === 'POST') {
    return { id: 10, username: body.username || 'user', email: body.email || '', firstName: '', lastName: '', accessToken: 'demo-token', refreshToken: 'demo-refresh-token', tokenType: 'Bearer', expiresIn: 86400000, roles: ['VIEWER'], permissions: ['READ'] };
  }
  if (url.endsWith('/auth/refresh') && method === 'POST') {
    return { accessToken: 'demo-token-refreshed', refreshToken: 'demo-refresh-token-refreshed', tokenType: 'Bearer', expiresIn: 86400000 };
  }
  if (url.endsWith('/auth/logout') && method === 'POST') return null;
  if (url.endsWith('/auth/forgot-password') && method === 'POST') return { message: 'Password reset link sent if account exists' };
  if (url.endsWith('/auth/reset-password') && method === 'POST') return { message: 'Password has been reset successfully' };
  if (url.endsWith('/auth/change-password') && method === 'POST') return { message: 'Password changed successfully' };
  if (url.includes('/auth/validate-reset-token') && method === 'GET') return { valid: true };
  if (url.endsWith('/auth/profile') && method === 'PUT') return { ...MOCK_USER, ...body };
  if (url.endsWith('/alerts/acknowledge') && method === 'PATCH') return { ...MOCK_ALERTS[0], acknowledged: true };

  if (url.startsWith('/users/list') && method === 'GET') return MOCK_USERS;
  if (url.startsWith('/users') && method === 'GET' && !url.includes('/reset-password')) {
    const match = url.match(/\/users\/(\d+)$/);
    if (match) return MOCK_USERS.find(u => u.id === Number(match[1])) || MOCK_USERS[0];
    return { content: MOCK_USERS, page: 0, size: 20, totalElements: MOCK_USERS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<User>;
  }
  if (url.startsWith('/users') && method === 'POST') return MOCK_USERS[0];
  if (url.match(/\/users\/\d+$/) && method === 'PUT') return { ...MOCK_USERS[0], ...body };
  if (url.match(/\/users\/\d+$/) && method === 'DELETE') return null;
  if (url.match(/\/users\/\d+\/status/) && method === 'PATCH') return MOCK_USERS[0];
  if (url.match(/\/users\/\d+\/reset-password/) && method === 'POST') return { message: 'Password reset successfully' };

  if (url.startsWith('/trips') && method === 'GET' && !url.includes('/reports')) {
    const match = url.match(/\/trips\/(\d+)$/);
    if (match) return MOCK_TRIPS.find(t => t.id === Number(match[1])) || MOCK_TRIPS[0];
    return { content: MOCK_TRIPS, page: 0, size: 20, totalElements: MOCK_TRIPS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<Trip>;
  }
  if (url.startsWith('/trips') && method === 'POST') return MOCK_TRIPS[0];
  if (url.match(/\/trips\/\d+$/) && method === 'PUT') return { ...MOCK_TRIPS[0], ...body };
  if (url.match(/\/trips\/\d+$/) && method === 'DELETE') return null;

  if (url.startsWith('/detections/vehicle/') && method === 'GET') {
    return { content: MOCK_DETECTIONS, page: 0, size: 10, totalElements: MOCK_DETECTIONS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<VehicleDetection>;
  }
  if (url.startsWith('/detections') && method === 'GET') {
    const match = url.match(/\/detections\/(\d+)$/);
    if (match) return MOCK_DETECTIONS[0];
    return { content: MOCK_DETECTIONS, page: 0, size: 20, totalElements: MOCK_DETECTIONS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<VehicleDetection>;
  }

  if (url.startsWith('/reports') && method === 'GET') {
    const match = url.match(/\/reports\/(\d+)$/);
    if (match) return MOCK_REPORTS.find(r => r.id === Number(match[1])) || MOCK_REPORTS[0];
    return { content: MOCK_REPORTS, page: 0, size: 20, totalElements: MOCK_REPORTS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<Report>;
  }
  if (url.endsWith('/reports/generate') && method === 'POST') return MOCK_REPORTS[0];
  if (url.match(/\/reports\/\d+$/) && method === 'DELETE') return null;

  if (url.startsWith('/notifications') && method === 'GET' && url.includes('/unread-count')) return 2;
  if (url.startsWith('/notifications') && method === 'GET') {
    return { content: MOCK_NOTIFICATIONS, page: 0, size: 20, totalElements: MOCK_NOTIFICATIONS.length, totalPages: 1, first: true, last: true, empty: false } as PagedResponse<Notification>;
  }
  if (url.match(/\/notifications\/\d+\/read/) && method === 'PATCH') return { ...MOCK_NOTIFICATIONS[0], isRead: true };
  if (url.endsWith('/notifications/read-all') && method === 'PATCH') return null;

  if (method === 'GET') return EMPTY_PAGE;
  if (['POST', 'PUT', 'PATCH', 'DELETE'].includes(method)) return { message: 'Success' };

  return undefined;
}

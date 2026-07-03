export interface VehicleStats {
  totalVehicles: number;
  cars: number;
  bikes: number;
  buses: number;
  trucks: number;
  emergencyVehicles: number;
  todayCount: number;
}

export interface TrafficStats {
  averageSpeed: number;
  maxSpeed: number;
  trafficDensity: number;
  overspeedCount: number;
  detectionRate: number;
}

export interface CameraStats {
  activeCameras: number;
  offlineCameras: number;
  totalCameras: number;
}

export interface SpeedStats {
  averageSpeed: number;
  maxSpeed: number;
  overspeedCount: number;
}

export interface TripStats {
  onTimeArrivals: number;
  lateArrivals: number;
  totalTrips: number;
}

export interface SystemHealth {
  aiServiceStatus: string;
  backendStatus: string;
  databaseStatus: string;
  cpuUsage: number;
  memoryUsage: number;
  storageUsage: number;
  apiResponseTime: number;
  uptime: number;
}

export interface ChartDataPoint {
  label: string;
  value: number;
  color?: string;
}

export interface TopRoadData {
  roadName: string;
  vehicleCount: number;
  averageSpeed: number;
}

export interface HeatmapPoint {
  latitude: number;
  longitude: number;
  intensity: number;
  location: string;
}

export interface DashboardData {
  vehicleStats: VehicleStats;
  trafficStats: TrafficStats;
  cameraStats: CameraStats;
  speedStats: SpeedStats;
  tripStats: TripStats;
  systemHealth: SystemHealth;
  vehicleTypeDistribution: ChartDataPoint[];
  brandDistribution: ChartDataPoint[];
  dailyTraffic: ChartDataPoint[];
  hourlyTraffic: ChartDataPoint[];
  speedDistribution: ChartDataPoint[];
  cameraPerformance: ChartDataPoint[];
  weeklyComparison: ChartDataPoint[];
  topBusyRoads: TopRoadData[];
  trafficHeatmap: HeatmapPoint[];
}

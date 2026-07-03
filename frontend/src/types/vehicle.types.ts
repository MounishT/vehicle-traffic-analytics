export interface Vehicle {
  id: number;
  plateNumber: string;
  type: string;
  brand: string;
  model: string;
  color: string;
  year: number;
  country: string;
  state: string;
  confidence: number;
  firstSeenAt: string;
  lastSeenAt: string;
  totalDetections: number;
  imageUrl: string;
  isBlacklisted: boolean;
  isUnauthorized: boolean;
}

export interface VehicleDetection {
  id: number;
  vehicleId: number;
  plateNumber: string;
  vehicleType: string;
  vehicleBrand: string;
  vehicleColor: string;
  cameraId: number;
  cameraName: string;
  cameraLocation: string;
  trackingId: string;
  confidence: number;
  speed: number;
  lane: string;
  direction: string;
  gpsLatitude: number;
  gpsLongitude: number;
  detectedAt: string;
  imageUrl: string;
  plateImageUrl: string;
  detectedPlateNumber: string;
  plateConfidence: number;
  boundingBox: string;
  status: string;
  brandInfo: BrandInfo;
  passengerInfo: PassengerInfo;
}

export interface BrandInfo {
  brand: string;
  model: string;
  confidence: number;
}

export interface PassengerInfo {
  count: number;
  seatOccupancy: number;
  driverCount: number;
  frontPassengerCount: number;
  rearPassengerCount: number;
}

export interface VehicleTracking {
  id: number;
  vehicleId: number;
  detectionId: number;
  trackingId: string;
  entryTime: string;
  exitTime: string;
  durationSeconds: number;
  distanceMeters: number;
  averageSpeed: number;
  maximumSpeed: number;
  movementHistory: string;
  isActive: boolean;
}

export interface VehicleImage {
  id: number;
  vehicleId: number;
  url: string;
  imageType: string;
  capturedAt: string;
}

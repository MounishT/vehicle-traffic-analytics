export interface Camera {
  id: number;
  name: string;
  location: string;
  latitude: number;
  longitude: number;
  type: string;
  url: string;
  status: string;
  speedLimit: number;
  direction: string;
  laneCount: number;
  lastHeartbeatAt: string;
  isActive: boolean;
  rtspUrl: string;
  streamUrl: string;
}

export interface CameraFormData {
  name: string;
  location: string;
  latitude: number;
  longitude: number;
  type: string;
  url: string;
  username: string;
  password: string;
  speedLimit: number;
  direction: string;
  laneCount: number;
  isActive: boolean;
}

import numpy as np

from app.config import settings


class SpeedEstimator:
    def __init__(self) -> None:
        self.tracks: dict[int, list[dict]] = {}

    def update_track(
        self, track_id: int, bbox: list[float], timestamp: float
    ) -> None:
        cx = (bbox[0] + bbox[2]) / 2.0
        cy = (bbox[1] + bbox[3]) / 2.0

        if track_id not in self.tracks:
            self.tracks[track_id] = []

        self.tracks[track_id].append({
            "cx": cx,
            "cy": cy,
            "timestamp": timestamp,
        })

        if len(self.tracks[track_id]) > 30:
            self.tracks[track_id].pop(0)

    def estimate_speed(self, track_id: int) -> float | None:
        points = self.tracks.get(track_id)
        if not points or len(points) < 2:
            return None

        dx = points[-1]["cx"] - points[0]["cx"]
        dy = points[-1]["cy"] - points[0]["cy"]
        dt = points[-1]["timestamp"] - points[0]["timestamp"]

        if dt <= 0:
            return None

        pixel_distance = np.sqrt(dx**2 + dy**2)
        meters = pixel_distance / settings.speed_pixels_per_meter
        speed_mps = meters / dt

        speed_kmh = speed_mps * 3.6
        return round(max(0.0, speed_kmh), 2)

    def reset(self) -> None:
        self.tracks.clear()

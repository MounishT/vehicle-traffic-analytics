import cv2
import numpy as np
from PIL import Image
from ultralytics import YOLO

from app.config import settings

VEHICLE_CLASSES = {
    2: "car",
    3: "motorcycle",
    5: "bus",
    7: "truck",
}


class VehicleDetector:
    def __init__(self) -> None:
        self.model: YOLO | None = None
        self.loaded: bool = False

    def load_model(self) -> None:
        self.model = YOLO(settings.yolo_model_path)
        self.loaded = True

    def unload_model(self) -> None:
        self.model = None
        self.loaded = False

    def detect(self, image: np.ndarray) -> list[dict]:
        if self.model is None:
            raise RuntimeError("Model not loaded")

        results = self.model(
            image,
            conf=settings.yolo_confidence,
            iou=settings.yolo_iou,
            verbose=False,
        )

        detections: list[dict] = []
        for result in results:
            for box in result.boxes:
                cls_id = int(box.cls.item())
                if cls_id not in VEHICLE_CLASSES:
                    continue

                x1, y1, x2, y2 = box.xyxy[0].tolist()
                confidence = round(box.conf.item(), 4)
                class_name = VEHICLE_CLASSES[cls_id]

                detections.append({
                    "class_name": class_name,
                    "confidence": confidence,
                    "bbox": [x1, y1, x2, y2],
                })

        return detections

    def detect_plate_crop(
        self, image: np.ndarray, detection: dict
    ) -> np.ndarray | None:
        x1, y1, x2, y2 = [int(v) for v in detection["bbox"]]
        h, w = image.shape[:2]
        x1, y1 = max(0, x1), max(0, y1)
        x2, y2 = min(w, x2), min(h, y2)
        if x2 <= x1 or y2 <= y1:
            return None
        return image[y1:y2, x1:x2]

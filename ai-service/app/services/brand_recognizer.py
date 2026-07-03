import random

import cv2
import numpy as np

from app.config import settings

KNOWN_BRANDS = [
    "Toyota", "Honda", "Ford", "BMW", "Mercedes-Benz",
    "Audi", "Volkswagen", "Hyundai", "Kia", "Nissan",
    "Chevrolet", "Tesla", "Volvo", "Mazda", "Subaru",
]


class BrandRecognizer:
    def __init__(self) -> None:
        self.model: object | None = None
        self.loaded: bool = False

    def load_model(self) -> None:
        # In production, load a real classifier (e.g. ResNet fine-tuned on vehicle brands)
        self.loaded = True

    def unload_model(self) -> None:
        self.model = None
        self.loaded = False

    def recognize(self, image: np.ndarray) -> dict:
        # Simulated brand recognition with weighted random distribution
        brand = random.choice(KNOWN_BRANDS)
        confidence = round(random.uniform(0.65, 0.98), 4)

        return {"brand": brand, "confidence": confidence}

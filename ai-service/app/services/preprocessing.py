import cv2
import numpy as np

from app.config import settings


def resize_image(image: np.ndarray) -> np.ndarray:
    return cv2.resize(
        image,
        (settings.preprocessing_resize_width, settings.preprocessing_resize_height),
        interpolation=cv2.INTER_LINEAR,
    )


def normalize_image(image: np.ndarray) -> np.ndarray:
    mean = np.array(settings.preprocessing_mean, dtype=np.float32)
    std = np.array(settings.preprocessing_std, dtype=np.float32)
    return (image.astype(np.float32) - mean) / std


def preprocess(image: np.ndarray) -> np.ndarray:
    resized = resize_image(image)
    normalized = normalize_image(resized)
    return normalized


def convert_color(image: np.ndarray, code: int = cv2.COLOR_BGR2RGB) -> np.ndarray:
    return cv2.cvtColor(image, code)


def read_image_from_bytes(data: bytes) -> np.ndarray:
    arr = np.frombuffer(data, dtype=np.uint8)
    image = cv2.imdecode(arr, cv2.IMREAD_COLOR)
    if image is None:
        raise ValueError("Failed to decode image from bytes")
    return image

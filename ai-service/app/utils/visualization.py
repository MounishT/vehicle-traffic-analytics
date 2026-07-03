import cv2
import numpy as np


COLORS = {
    "car": (0, 255, 0),
    "motorcycle": (0, 165, 255),
    "bus": (255, 0, 0),
    "truck": (0, 0, 255),
}
DEFAULT_COLOR = (255, 255, 255)


def draw_bbox(
    image: np.ndarray,
    bbox: list[float],
    label: str | None = None,
    color: tuple[int, int, int] | None = None,
    thickness: int = 2,
) -> np.ndarray:
    x1, y1, x2, y2 = [int(v) for v in bbox]
    if color is None:
        color = DEFAULT_COLOR
    cv2.rectangle(image, (x1, y1), (x2, y2), color, thickness)
    if label:
        text_size = cv2.getTextSize(label, cv2.FONT_HERSHEY_SIMPLEX, 0.6, 2)[0]
        cv2.rectangle(
            image,
            (x1, y1 - text_size[1] - 6),
            (x1 + text_size[0] + 4, y1),
            color,
            -1,
        )
        cv2.putText(
            image,
            label,
            (x1 + 2, y1 - 4),
            cv2.FONT_HERSHEY_SIMPLEX,
            0.6,
            (0, 0, 0),
            2,
        )
    return image


def draw_detections(
    image: np.ndarray,
    detections: list[dict],
) -> np.ndarray:
    out = image.copy()
    for det in detections:
        class_name = det.get("class_name", "unknown")
        conf = det.get("confidence", 0.0)
        bbox = det.get("bbox", [0, 0, 0, 0])
        track_id = det.get("track_id")
        color = COLORS.get(class_name, DEFAULT_COLOR)
        label = f"{class_name} {conf:.2f}"
        if track_id is not None:
            label = f"ID{track_id} {label}"
        out = draw_bbox(out, bbox, label, color)
    return out


def draw_plate_text(
    image: np.ndarray,
    text: str,
    position: tuple[int, int],
    color: tuple[int, int, int] = (0, 255, 255),
) -> np.ndarray:
    cv2.putText(
        image,
        f"Plate: {text}",
        position,
        cv2.FONT_HERSHEY_SIMPLEX,
        0.7,
        color,
        2,
    )
    return image


def draw_speed(
    image: np.ndarray,
    speed_kmh: float,
    position: tuple[int, int] = (10, 30),
    color: tuple[int, int, int] = (0, 255, 255),
) -> np.ndarray:
    cv2.putText(
        image,
        f"Speed: {speed_kmh:.1f} km/h",
        position,
        cv2.FONT_HERSHEY_SIMPLEX,
        0.8,
        color,
        2,
    )
    return image

import cv2
import numpy as np

from app.config import settings


class OcrReader:
    def __init__(self) -> None:
        self.reader: object | None = None
        self.loaded: bool = False

    def load_reader(self) -> None:
        import easyocr

        self.reader = easyocr.Reader(
            settings.ocr_languages, gpu=settings.ocr_gpu
        )
        self.loaded = True

    def unload_reader(self) -> None:
        self.reader = None
        self.loaded = False

    def read_plate(self, image: np.ndarray) -> dict | None:
        if self.reader is None:
            raise RuntimeError("OCR reader not loaded")

        gray = cv2.cvtColor(image, cv2.COLOR_BGR2GRAY)
        results = self.reader.readtext(gray)

        if not results:
            return None

        best = max(results, key=lambda r: r[2])
        bbox, text, confidence = best

        return {
            "plate_text": text,
            "confidence": round(float(confidence), 4),
            "bbox": [float(bbox[0][0]), float(bbox[0][1]),
                     float(bbox[2][0]), float(bbox[2][1])],
        }

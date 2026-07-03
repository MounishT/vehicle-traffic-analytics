from pydantic import BaseModel, Field


class DetectionResult(BaseModel):
    class_name: str
    confidence: float
    bbox: list[float]
    track_id: int | None = None


class PlateResult(BaseModel):
    plate_text: str
    confidence: float
    bbox: list[float] | None = None


class BrandResult(BaseModel):
    brand: str
    confidence: float


class TrackResult(BaseModel):
    track_id: int
    detections: list[DetectionResult]
    plate: PlateResult | None = None
    brand: BrandResult | None = None
    speed_kmh: float | None = None


class HealthResponse(BaseModel):
    status: str = Field(default="ok")
    version: str
    model_loaded: bool
    ocr_loaded: bool

from fastapi import APIRouter

from app.config import settings
from app.models.schemas import HealthResponse
from app.routes.detect import detector, ocr

router = APIRouter(prefix="/api/v1", tags=["health"])


@router.get("/health", response_model=HealthResponse)
async def health_check() -> HealthResponse:
    return HealthResponse(
        status="ok",
        version=settings.app_version,
        model_loaded=detector is not None and detector.loaded if detector else False,
        ocr_loaded=ocr is not None and ocr.loaded if ocr else False,
    )

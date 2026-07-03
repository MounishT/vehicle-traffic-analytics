from collections.abc import AsyncIterator
from contextlib import asynccontextmanager

from fastapi import FastAPI
from fastapi.middleware.cors import CORSMiddleware

from app.config import settings
from app.routes import detect, health


@asynccontextmanager
async def lifespan(app: FastAPI) -> AsyncIterator[None]:
    from app.services.detector import VehicleDetector
    from app.services.ocr_reader import OcrReader
    from app.services.brand_recognizer import BrandRecognizer

    detector = VehicleDetector()
    detector.load_model()
    detect.detector = detector

    ocr_reader = OcrReader()
    ocr_reader.load_reader()
    detect.ocr = ocr_reader

    brander = BrandRecognizer()
    brander.load_model()
    detect.brander = brander

    yield

    detector.unload_model()
    ocr_reader.unload_reader()
    brander.unload_model()


app = FastAPI(
    title=settings.app_name,
    version=settings.app_version,
    lifespan=lifespan,
)

app.add_middleware(
    CORSMiddleware,
    allow_origins=settings.cors_allow_origins,
    allow_credentials=settings.cors_allow_credentials,
    allow_methods=settings.cors_allow_methods,
    allow_headers=settings.cors_allow_headers,
)

app.include_router(detect.router)
app.include_router(health.router)

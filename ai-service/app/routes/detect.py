import time

from fastapi import APIRouter, File, UploadFile, HTTPException

from app.models.schemas import DetectionResult, PlateResult, BrandResult
from app.services.detector import VehicleDetector
from app.services.ocr_reader import OcrReader
from app.services.brand_recognizer import BrandRecognizer
from app.services.preprocessing import read_image_from_bytes

router = APIRouter(prefix="/api/v1/detect", tags=["detect"])

detector: VehicleDetector | None = None
ocr: OcrReader | None = None
brander: BrandRecognizer | None = None


def get_detector() -> VehicleDetector:
    global detector
    if detector is None:
        raise HTTPException(503, "Detector not initialized")
    return detector


def get_ocr() -> OcrReader:
    global ocr
    if ocr is None:
        raise HTTPException(503, "OCR reader not initialized")
    return ocr


def get_brander() -> BrandRecognizer:
    global brander
    if brander is None:
        raise HTTPException(503, "Brand recognizer not initialized")
    return brander


@router.post("")
async def detect_vehicles(file: UploadFile = File(...)) -> list[DetectionResult]:
    data = await file.read()
    image = read_image_from_bytes(data)
    dets = get_detector().detect(image)
    return [DetectionResult(**d) for d in dets]


@router.post("/plate")
async def detect_plate(file: UploadFile = File(...)) -> list[PlateResult]:
    data = await file.read()
    image = read_image_from_bytes(data)
    dets = get_detector().detect(image)

    results: list[PlateResult] = []
    for det in dets:
        crop = get_detector().detect_plate_crop(image, det)
        if crop is None:
            continue
        plate_data = get_ocr().read_plate(crop)
        if plate_data is not None:
            results.append(PlateResult(**plate_data))

    return results


@router.post("/brand")
async def detect_brand(file: UploadFile = File(...)) -> list[BrandResult]:
    data = await file.read()
    image = read_image_from_bytes(data)
    dets = get_detector().detect(image)

    results: list[BrandResult] = []
    for det in dets:
        crop = get_detector().detect_plate_crop(image, det)
        if crop is None:
            continue
        brand_data = get_brander().recognize(crop)
        results.append(BrandResult(**brand_data))

    return results

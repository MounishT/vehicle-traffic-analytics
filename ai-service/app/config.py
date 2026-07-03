from pydantic_settings import BaseSettings


class Settings(BaseSettings):
    app_name: str = "Vehicle Traffic AI Service"
    app_version: str = "1.0.0"
    debug: bool = False

    host: str = "0.0.0.0"
    port: int = 8000

    model_dir: str = "models"
    yolo_model_path: str = "models/yolov8n.pt"
    yolo_confidence: float = 0.5
    yolo_iou: float = 0.45

    ocr_languages: list[str] = ["en"]
    ocr_gpu: bool = False

    brand_model_path: str = "models/brand_classifier.pt"

    speed_focal_length: float = 800.0
    speed_pixels_per_meter: float = 100.0
    speed_fps: float = 30.0

    preprocessing_resize_width: int = 640
    preprocessing_resize_height: int = 640
    preprocessing_mean: list[float] = [0.0, 0.0, 0.0]
    preprocessing_std: list[float] = [1.0, 1.0, 1.0]

    cors_allow_origins: list[str] = ["*"]
    cors_allow_credentials: bool = True
    cors_allow_methods: list[str] = ["*"]
    cors_allow_headers: list[str] = ["*"]

    class Config:
        env_file = ".env"
        env_file_encoding = "utf-8"
        env_nested_delimiter = "__"


settings = Settings()

from functools import lru_cache
from typing import List, Optional

from pydantic import BaseSettings, AnyUrl


class Settings(BaseSettings):
    """通过环境变量管理应用配置。"""

    app_name: str = "AI 学习平台 API"
    api_prefix: str = "/api"
    debug: bool = True
    secret_key: str = "changeme"

    database_url: str = "sqlite+aiosqlite:///./app.db"
    allowed_origins: List[AnyUrl] = []

    openai_api_key: Optional[str] = None

    class Config:
        env_file = ".env"
        env_file_encoding = "utf-8"


@lru_cache
def get_settings() -> Settings:
    return Settings()

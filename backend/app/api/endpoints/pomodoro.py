from typing import List

from fastapi import APIRouter

from ...schemas.pomodoro import PomodoroSessionCreate, PomodoroSessionRead, PomodoroRecommendation
from ...services.pomodoro_service import PomodoroService

router = APIRouter()
service = PomodoroService()


@router.post("/sessions", response_model=PomodoroSessionRead)
async def create_session(payload: PomodoroSessionCreate) -> PomodoroSessionRead:
    return await service.create_session(payload)


@router.get("/sessions", response_model=List[PomodoroSessionRead])
async def list_sessions() -> List[PomodoroSessionRead]:
    return await service.list_sessions()


@router.get("/recommendation", response_model=PomodoroRecommendation)
async def get_recommendation() -> PomodoroRecommendation:
    return await service.recommend_schedule()

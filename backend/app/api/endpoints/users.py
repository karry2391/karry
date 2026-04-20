from typing import List

from fastapi import APIRouter

from ...schemas.users import UserCreate, UserRead
from ...services.ai_service import AIService

router = APIRouter()
service = AIService()


@router.post("/", response_model=UserRead)
async def create_user(user: UserCreate) -> UserRead:
    return await service.create_user(user)


@router.get("/", response_model=List[UserRead])
async def list_users() -> List[UserRead]:
    return await service.list_users()

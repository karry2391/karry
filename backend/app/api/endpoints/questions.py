from typing import List

from fastapi import APIRouter

from ...schemas.questions import QuestionCreate, QuestionRead, QuestionInsight
from ...services.question_service import QuestionService

router = APIRouter()
service = QuestionService()


@router.post("/", response_model=QuestionRead)
async def add_question(payload: QuestionCreate) -> QuestionRead:
    return await service.add_question(payload)


@router.get("/", response_model=List[QuestionRead])
async def list_questions() -> List[QuestionRead]:
    return await service.list_questions()


@router.get("/{question_id}/insight", response_model=QuestionInsight)
async def get_insight(question_id: int) -> QuestionInsight:
    return await service.generate_insight(question_id)

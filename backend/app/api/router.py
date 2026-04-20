from fastapi import APIRouter

from .endpoints import analysis, knowledge, notes, pomodoro, questions, users

api_router = APIRouter()
api_router.include_router(users.router, prefix="/users", tags=["users"])
api_router.include_router(pomodoro.router, prefix="/pomodoro", tags=["pomodoro"])
api_router.include_router(notes.router, prefix="/notes", tags=["notes"])
api_router.include_router(questions.router, prefix="/questions", tags=["questions"])
api_router.include_router(knowledge.router, prefix="/knowledge", tags=["knowledge"])
api_router.include_router(analysis.router, prefix="/analysis", tags=["analysis"])

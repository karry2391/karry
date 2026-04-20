from datetime import datetime
from typing import List, Optional

from pydantic import BaseModel


class QuestionBase(BaseModel):
    subject: str
    difficulty: str
    content: str
    answer: Optional[str] = None


class QuestionCreate(QuestionBase):
    pass


class QuestionRead(QuestionBase):
    id: int
    created_at: datetime

    class Config:
        orm_mode = True


class QuestionInsight(BaseModel):
    explanation: str
    similar_questions: List[str]
    weak_points: List[str]

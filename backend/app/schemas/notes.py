from datetime import datetime
from typing import List, Optional

from pydantic import BaseModel


class NoteBase(BaseModel):
    title: str
    content: str
    tags: List[str] = []


class NoteCreate(NoteBase):
    pass


class NoteRead(NoteBase):
    id: int
    created_at: datetime

    class Config:
        orm_mode = True


class NoteSummary(BaseModel):
    summary: str
    quality_score: float

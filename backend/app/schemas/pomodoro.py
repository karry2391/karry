from datetime import datetime, timedelta
from typing import Optional

from pydantic import BaseModel


class PomodoroSessionBase(BaseModel):
    task_name: str
    tag: Optional[str] = None
    focus_minutes: int
    break_minutes: int


class PomodoroSessionCreate(PomodoroSessionBase):
    pass


class PomodoroSessionRead(PomodoroSessionBase):
    id: int
    started_at: datetime

    class Config:
        orm_mode = True


class PomodoroRecommendation(BaseModel):
    optimal_focus_minutes: int
    optimal_break_minutes: int
    message: str

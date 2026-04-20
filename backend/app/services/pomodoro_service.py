from __future__ import annotations

from datetime import datetime
from statistics import mean
from typing import List

from ..schemas.pomodoro import PomodoroRecommendation, PomodoroSessionCreate, PomodoroSessionRead


class PomodoroService:
    _sessions: List[PomodoroSessionRead] = []
    _sequence: int = 1

    async def create_session(self, payload: PomodoroSessionCreate) -> PomodoroSessionRead:
        session = PomodoroSessionRead(
            id=self._sequence,
            task_name=payload.task_name,
            tag=payload.tag,
            focus_minutes=payload.focus_minutes,
            break_minutes=payload.break_minutes,
            started_at=datetime.utcnow(),
        )
        self._sequence += 1
        self._sessions.append(session)
        return session

    async def list_sessions(self) -> List[PomodoroSessionRead]:
        return list(self._sessions)

    async def recommend_schedule(self) -> PomodoroRecommendation:
        if not self._sessions:
            return PomodoroRecommendation(
                optimal_focus_minutes=25,
                optimal_break_minutes=5,
                message="建议先采用经典的 25 分钟专注 / 5 分钟休息节奏。"
            )
        focus_avg = int(mean(session.focus_minutes for session in self._sessions))
        break_avg = int(mean(session.break_minutes for session in self._sessions))
        return PomodoroRecommendation(
            optimal_focus_minutes=focus_avg,
            optimal_break_minutes=break_avg,
            message="以上建议基于你的历史专注数据生成。"
        )

from __future__ import annotations

from random import random

from ..schemas.analysis import AnalyticsOverview
from ..services.pomodoro_service import PomodoroService


class AnalysisService:
    def __init__(self) -> None:
        self.pomodoro_service = PomodoroService()

    async def get_overview(self) -> AnalyticsOverview:
        sessions = await self.pomodoro_service.list_sessions()
        total_focus = sum(session.focus_minutes for session in sessions)
        completion_rate = 1.0 if sessions else 0.0
        mastery = {"数学": 0.7, "英语": 0.6, "编程": 0.8}
        accuracy = 0.75 if sessions else 0.0
        forecast = round(0.6 + random() * 0.4, 2)
        status = "稳定" if forecast > 0.7 else "需要关注"
        return AnalyticsOverview(
            total_focus_minutes=total_focus,
            pomodoro_completion_rate=completion_rate,
            mastery_distribution=mastery,
            accuracy_rate=accuracy,
            forecasted_efficiency=forecast,
            status=status,
        )

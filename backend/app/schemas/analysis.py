from typing import Dict

from pydantic import BaseModel


class AnalyticsOverview(BaseModel):
    total_focus_minutes: int
    pomodoro_completion_rate: float
    mastery_distribution: Dict[str, float]
    accuracy_rate: float
    forecasted_efficiency: float
    status: str

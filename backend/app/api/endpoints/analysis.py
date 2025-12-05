from fastapi import APIRouter

from ...schemas.analysis import AnalyticsOverview
from ...services.analysis_service import AnalysisService

router = APIRouter()
service = AnalysisService()


@router.get("/overview", response_model=AnalyticsOverview)
async def get_overview() -> AnalyticsOverview:
    return await service.get_overview()

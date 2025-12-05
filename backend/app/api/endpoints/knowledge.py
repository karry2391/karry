from typing import List

from fastapi import APIRouter

from ...schemas.knowledge import KnowledgeNodeCreate, KnowledgeNodeRead, LearningPath
from ...services.knowledge_service import KnowledgeService

router = APIRouter()
service = KnowledgeService()


@router.post("/nodes", response_model=KnowledgeNodeRead)
async def add_node(payload: KnowledgeNodeCreate) -> KnowledgeNodeRead:
    return await service.add_node(payload)


@router.get("/nodes", response_model=List[KnowledgeNodeRead])
async def list_nodes() -> List[KnowledgeNodeRead]:
    return await service.list_nodes()


@router.get("/paths", response_model=LearningPath)
async def recommend_path() -> LearningPath:
    return await service.recommend_path()

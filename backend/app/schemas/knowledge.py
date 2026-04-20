from typing import List

from pydantic import BaseModel


class KnowledgeNodeBase(BaseModel):
    name: str
    description: str
    prerequisites: List[int] = []


class KnowledgeNodeCreate(KnowledgeNodeBase):
    pass


class KnowledgeNodeRead(KnowledgeNodeBase):
    id: int

    class Config:
        orm_mode = True


class LearningPath(BaseModel):
    path: List[str]
    recommendation: str

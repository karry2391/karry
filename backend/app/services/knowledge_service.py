from __future__ import annotations

from typing import List

from ..schemas.knowledge import KnowledgeNodeCreate, KnowledgeNodeRead, LearningPath


class KnowledgeService:
    _nodes: List[KnowledgeNodeRead] = []
    _sequence: int = 1

    async def add_node(self, payload: KnowledgeNodeCreate) -> KnowledgeNodeRead:
        node = KnowledgeNodeRead(
            id=self._sequence,
            name=payload.name,
            description=payload.description,
            prerequisites=payload.prerequisites,
        )
        self._sequence += 1
        self._nodes.append(node)
        return node

    async def list_nodes(self) -> List[KnowledgeNodeRead]:
        return list(self._nodes)

    async def recommend_path(self) -> LearningPath:
        ordered_nodes = sorted(self._nodes, key=lambda node: len(node.prerequisites))
        path = [node.name for node in ordered_nodes]
        recommendation = "学习进阶内容前，请先复习对应的前置知识点。"
        return LearningPath(path=path, recommendation=recommendation)

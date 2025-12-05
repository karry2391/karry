from __future__ import annotations

from datetime import datetime
from typing import List

from ..schemas.users import UserCreate, UserRead


class AIService:
    """基于内存的简易用户管理，并返回模拟的 AI 提示。"""

    _users: List[UserRead] = []
    _sequence: int = 1

    async def create_user(self, payload: UserCreate) -> UserRead:
        user = UserRead(
            id=self._sequence,
            email=payload.email,
            full_name=payload.full_name,
            created_at=datetime.utcnow(),
        )
        self._sequence += 1
        self._users.append(user)
        return user

    async def list_users(self) -> List[UserRead]:
        return list(self._users)

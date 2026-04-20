from __future__ import annotations

from datetime import datetime
from typing import List

from ..schemas.questions import QuestionCreate, QuestionInsight, QuestionRead


class QuestionService:
    _questions: List[QuestionRead] = []
    _sequence: int = 1

    async def add_question(self, payload: QuestionCreate) -> QuestionRead:
        question = QuestionRead(
            id=self._sequence,
            subject=payload.subject,
            difficulty=payload.difficulty,
            content=payload.content,
            answer=payload.answer,
            created_at=datetime.utcnow(),
        )
        self._sequence += 1
        self._questions.append(question)
        return question

    async def list_questions(self) -> List[QuestionRead]:
        return list(self._questions)

    async def generate_insight(self, question_id: int) -> QuestionInsight:
        question = next((item for item in self._questions if item.id == question_id), None)
        if not question:
            return QuestionInsight(
                explanation="未找到对应的题目。",
                similar_questions=[],
                weak_points=[],
            )
        similar = [f"多练习 {question.subject} 相关题目"]
        difficulty_text = (question.difficulty or "").lower()
        is_easy = question.difficulty == "简单" or difficulty_text == "easy"
        weak_points = [] if is_easy else [question.subject]
        explanation = (
            f"建议重点回顾该题涉及的核心知识点：{question.content[:60]}..."
        )
        return QuestionInsight(
            explanation=explanation,
            similar_questions=similar,
            weak_points=weak_points,
        )

from __future__ import annotations

from datetime import datetime
from typing import List

from ..schemas.notes import NoteCreate, NoteRead, NoteSummary


class NoteService:
    _notes: List[NoteRead] = []
    _sequence: int = 1

    async def create_note(self, payload: NoteCreate) -> NoteRead:
        note = NoteRead(
            id=self._sequence,
            title=payload.title,
            content=payload.content,
            tags=payload.tags,
            created_at=datetime.utcnow(),
        )
        self._sequence += 1
        self._notes.append(note)
        return note

    async def list_notes(self) -> List[NoteRead]:
        return list(self._notes)

    async def summarize(self, note_id: int) -> NoteSummary:
        note = next((note for note in self._notes if note.id == note_id), None)
        if not note:
            return NoteSummary(summary="", quality_score=0.0)
        summary = note.content[:140] + ("..." if len(note.content) > 140 else "")
        quality_score = min(1.0, len(note.content) / 500)
        return NoteSummary(summary=summary, quality_score=round(quality_score, 2))

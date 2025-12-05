from typing import List

from fastapi import APIRouter

from ...schemas.notes import NoteCreate, NoteRead, NoteSummary
from ...services.note_service import NoteService

router = APIRouter()
service = NoteService()


@router.post("/", response_model=NoteRead)
async def create_note(payload: NoteCreate) -> NoteRead:
    return await service.create_note(payload)


@router.get("/", response_model=List[NoteRead])
async def list_notes() -> List[NoteRead]:
    return await service.list_notes()


@router.get("/{note_id}/summary", response_model=NoteSummary)
async def summarize(note_id: int) -> NoteSummary:
    return await service.summarize(note_id)

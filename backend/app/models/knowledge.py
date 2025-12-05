from sqlalchemy import Column, ForeignKey, Integer, String, Table
from sqlalchemy.orm import Mapped, mapped_column, relationship

from ..core.database import Base


association_table = Table(
    "knowledge_relations",
    Base.metadata,
    Column("parent_id", ForeignKey("knowledge_nodes.id"), primary_key=True),
    Column("child_id", ForeignKey("knowledge_nodes.id"), primary_key=True),
)


class KnowledgeNode(Base):
    __tablename__ = "knowledge_nodes"

    id: Mapped[int] = mapped_column(Integer, primary_key=True)
    name: Mapped[str] = mapped_column(String, unique=True)
    description: Mapped[str] = mapped_column(String)

    prerequisites = relationship(
        "KnowledgeNode",
        secondary=association_table,
        primaryjoin=id == association_table.c.child_id,
        secondaryjoin=id == association_table.c.parent_id,
        backref="dependents",
    )

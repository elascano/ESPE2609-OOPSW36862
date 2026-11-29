from pydantic import BaseModel
from typing import Optional

class Customer(BaseModel):
    id: Optional[int] = None
    name: Optional[str] = None
    age: Optional[int] = None
    moneySpent: Optional[float] = None
# @author Paucar Matias, ByteWorks, @ESPE
from pydantic import BaseModel, Field


class CustomerData(BaseModel):
    """Data that can change after the customer is created."""

    name: str
    age: int | None = Field(default=None, ge=0)
    moneySpent: float = Field(default=0, ge=0)


class Customer(CustomerData):
    id: int

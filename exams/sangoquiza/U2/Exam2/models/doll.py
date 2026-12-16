from dataclasses import dataclass


@dataclass
class Doll:
    doll_id: int
    description: str
    unit_price: float
    total_value: float
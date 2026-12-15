"""Model: Keyboard entity with its business logic."""


class Keyboard:
    """A keyboard sold by the ACME Company.

    Stored attributes: id, name, unit_price, quantity.
    Computed value (business logic): total_value = unit_price * quantity.
    """

    def __init__(self, id, name: str, unit_price: float, quantity: int):
        self._id = id
        self._name = name
        self._unit_price = unit_price
        self._quantity = quantity

    def calculate_total_value(self) -> float:
        """Inventory value of this keyboard (unit price x quantity)."""
        return round(self._unit_price * self._quantity, 2)

    @staticmethod
    def from_document(document: dict) -> "Keyboard":
        """Build a Keyboard from a MongoDB document."""
        try:
            return Keyboard(document["_id"], str(document["name"]),
                            float(document["unitPrice"]), int(document["quantity"]))
        except (KeyError, TypeError, ValueError):
            raise ValueError(f"Invalid keyboard document: {document}")

    @property
    def id(self):
        return self._id

    @property
    def name(self) -> str:
        return self._name

    @property
    def unit_price(self) -> float:
        return self._unit_price

    @property
    def quantity(self) -> int:
        return self._quantity

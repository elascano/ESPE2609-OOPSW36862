"""Controller: connects the view (FrmKeyboards) with the model."""
from typing import List, Optional

from ec.edu.espe.acmeproducts.model.keyboard import Keyboard
from ec.edu.espe.acmeproducts.model.keyboard_dao import KeyboardDAO


class KeyboardController:

    def __init__(self, dao: Optional[KeyboardDAO] = None):
        self._dao = dao or KeyboardDAO()

    def read_all_keyboards(self) -> List[Keyboard]:
        return self._dao.find_all()

    def calculate_inventory_value(self, keyboards: List[Keyboard]) -> float:
        """Business rule AFTER the CRUD operation: add the total value of every keyboard read."""
        return round(sum(keyboard.calculate_total_value() for keyboard in keyboards), 2)

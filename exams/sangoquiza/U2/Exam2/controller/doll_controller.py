from typing import Dict, List, Optional, Tuple
from models.doll import Doll
from views.console_view import ConsoleView


class DollController:
    QUANTITY_MULTIPLIER = 3
    TAX_RATE = 0.15
    DISCOUNT_RATE = 0.10

    def __init__(self, view: ConsoleView) -> None:
        self.view = view
        self._storage: Dict[int, Doll] = {}

    def create_doll(self, doll_id: int, description: str, unit_price: float) -> Doll:
        total_value = round(unit_price * self.QUANTITY_MULTIPLIER, 2)
        doll = Doll(
            doll_id=doll_id,
            description=description,
            unit_price=unit_price,
            total_value=total_value,
        )
        self._storage[doll_id] = doll
        return doll

    def list_all_dolls(self) -> List[Tuple[int, str, float, float]]:
        result: List[Tuple[int, str, float, float]] = []
        for doll in self._storage.values():
            price_only = doll.unit_price
            computed_tax = round(price_only * self.TAX_RATE, 2)
            result.append((doll.doll_id, doll.description, price_only, computed_tax))
        return result

    def find_doll_by_id(self, doll_id: int) -> Optional[Tuple[int, str, float]]:
        doll = self._storage.get(doll_id)
        if doll is None:
            return None
        price_only = doll.unit_price
        discounted_price = round(price_only * (1 - self.DISCOUNT_RATE), 2)
        return (doll.doll_id, doll.description, discounted_price)

    def update_doll(self, doll_id: int, description: str, unit_price: float) -> Optional[Doll]:
        if doll_id not in self._storage:
            return None
        total_value = round(unit_price * self.QUANTITY_MULTIPLIER, 2)
        updated = Doll(
            doll_id=doll_id,
            description=description,
            unit_price=unit_price,
            total_value=total_value,
        )
        self._storage[doll_id] = updated
        return updated

    def delete_doll(self, doll_id: int, threshold: int) -> Tuple[bool, str]:
        current_count = len(self._storage)
        if current_count >= threshold:
            return (
                False,
                f"Cannot delete: current product count ({current_count}) reached or exceeded threshold ({threshold}).",
            )
        if doll_id not in self._storage:
            return False, "Doll not found."
        del self._storage[doll_id]
        return True, "Doll deleted successfully."

    def run(self) -> None:
        while True:
            choice = self.view.show_menu()
            if choice == "1":
                doll_id, description, unit_price = self.view.prompt_create_doll()
                doll = self.create_doll(doll_id, description, unit_price)
                self.view.display_doll_created(doll)
            elif choice == "2":
                rows = self.list_all_dolls()
                self.view.display_all_dolls(rows)
            elif choice == "3":
                doll_id = self.view.prompt_doll_id()
                found = self.find_doll_by_id(doll_id)
                self.view.display_found_doll(found)
            elif choice == "4":
                doll_id, description, unit_price = self.view.prompt_update_doll()
                updated = self.update_doll(doll_id, description, unit_price)
                if updated is None:
                    self.view.display_message("Doll not found.")
                else:
                    self.view.display_doll_created(updated)
            elif choice == "5":
                threshold = self.view.prompt_deletion_threshold()
                doll_id = self.view.prompt_doll_id()
                _, message = self.delete_doll(doll_id, threshold)
                self.view.display_message(message)
            elif choice == "6":
                break
            else:
                self.view.display_message("Invalid option.")
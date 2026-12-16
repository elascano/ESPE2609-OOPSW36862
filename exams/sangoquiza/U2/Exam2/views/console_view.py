from typing import List, Optional
from models.doll import Doll


class ConsoleView:
    def show_menu(self) -> str:
        print("\n=== ACME DOLLS CRUD MENU ===")
        print("1. Create doll")
        print("2. List all dolls")
        print("3. Find doll by ID")
        print("4. Update doll")
        print("5. Delete doll")
        print("6. Exit")
        return input("Select an option: ").strip()

    def prompt_create_doll(self) -> tuple[int, str, float]:
        doll_id = int(input("Enter doll ID: "))
        description = input("Enter doll description: ").strip()
        unit_price = float(input("Enter unit price: "))
        return doll_id, description, unit_price

    def prompt_doll_id(self) -> int:
        return int(input("Enter doll ID: "))

    def prompt_update_doll(self) -> tuple[int, str, float]:
        doll_id = int(input("Enter doll ID to update: "))
        description = input("Enter new description: ").strip()
        unit_price = float(input("Enter new unit price: "))
        return doll_id, description, unit_price

    def prompt_deletion_threshold(self) -> int:
        return int(input("Enter maximum allowed stock threshold to delete: "))

    def display_doll_created(self, doll: Doll) -> None:
        print(
            f"Saved -> ID: {doll.doll_id}, Description: {doll.description}, "
            f"Unit Price: {doll.unit_price:.2f}, Computed Total Value: {doll.total_value:.2f}"
        )

    def display_all_dolls(self, rows: List[tuple[int, str, float, float]]) -> None:
        if not rows:
            print("No dolls found.")
            return
        for doll_id, description, unit_price, computed_metric in rows:
            print(
                f"ID: {doll_id} | Description: {description} | "
                f"Unit Price: {unit_price:.2f} | Computed Tax (15%): {computed_metric:.2f}"
            )

    def display_found_doll(self, info: Optional[tuple[int, str, float]]) -> None:
        if info is None:
            print("Doll not found.")
            return
        doll_id, description, discounted_price = info
        print(
            f"Found -> ID: {doll_id} | Description: {description} | "
            f"Computed Discounted Price (10% off): {discounted_price:.2f}"
        )

    def display_message(self, message: str) -> None:
        print(message)
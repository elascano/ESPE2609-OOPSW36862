import json
import os

class Bed:
    def __init__(self, bed_id, description, unit_price, stock_quantity, total_value=0.0):
        self.bed_id = bed_id
        self.description = description
        self.unit_price = float(unit_price)
        self.stock_quantity = int(stock_quantity)
        self.total_value = float(total_value)

    def calculate_inventory_value(self):
        self.total_value = round(self.unit_price * self.stock_quantity, 2)
        return self.total_value

    def calculate_taxed_value(self):
        return round((self.unit_price * self.stock_quantity) * 1.15, 2)

    def to_dict(self):
        return {
            "bed_id": self.bed_id,
            "description": self.description,
            "unit_price": self.unit_price,
            "stock_quantity": self.stock_quantity,
            "total_value": self.total_value
        }

    @staticmethod
    def from_dict(data):
        return Bed(
            bed_id=data["bed_id"],
            description=data["description"],
            unit_price=data["unit_price"],
            stock_quantity=data["stock_quantity"],
            total_value=data.get("total_value", 0.0)
        )


class BedModel:
    def __init__(self, filename="beds_db.json"):
        self.filename = filename
        self.beds = self.load_data()

    def load_data(self):
        if not os.path.exists(self.filename):
            return []
        try:
            with open(self.filename, "r", encoding="utf-8") as file:
                data = json.load(file)
                return [Bed.from_dict(item) for item in data]
        except (json.JSONDecodeError, KeyError):
            return []

    def save_data(self):
        with open(self.filename, "w", encoding="utf-8") as file:
            json.dump([bed.to_dict() for bed in self.beds], file, indent=4)

    def add_bed(self, bed):
        if any(b.bed_id == bed.bed_id for b in self.beds):
            return False, "Bed ID already exists."
        bed.calculate_inventory_value()
        self.beds.append(bed)
        self.save_data()
        return True, f"Bed saved. Computed Total Inventory Value: ${bed.total_value:.2f}"

    def get_all_beds(self):
        return self.beds

    def find_bed_by_id(self, bed_id):
        for bed in self.beds:
            if bed.bed_id == bed_id:
                return bed
        return None

    def update_bed(self, bed_id, description, unit_price, stock_quantity):
        bed = self.find_bed_by_id(bed_id)
        if not bed:
            return False, "Bed ID not found."
        bed.description = description
        bed.unit_price = float(unit_price)
        bed.stock_quantity = int(stock_quantity)
        bed.calculate_inventory_value()
        self.save_data()
        return True, f"Bed updated. New Inventory Value: ${bed.total_value:.2f}"

    def delete_bed(self, bed_id):
        bed = self.find_bed_by_id(bed_id)
        if not bed:
            return False, "Bed ID not found."
        if bed.stock_quantity >= 5:
            return False, f"Cannot delete: Stock quantity is {bed.stock_quantity} (minimum threshold to block deletion is 5)."
        self.beds.remove(bed)
        self.save_data()
        return True, "Bed deleted successfully."
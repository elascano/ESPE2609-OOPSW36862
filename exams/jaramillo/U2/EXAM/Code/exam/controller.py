from model import Bed, BedModel
from view import BedView

class BedController:
    def __init__(self):
        self.model = BedModel()
        self.view = BedView(self)
        self.handle_list_all()

    def run(self):
        self.view.mainloop()

    def validate_numeric_inputs(self, price_str, stock_str):
        try:
            price = float(price_str)
            stock = int(stock_str)
            if price < 0 or stock < 0:
                return None, None, "Price and Stock must be non-negative values."
            return price, stock, None
        except ValueError:
            return None, None, "Unit Price must be a valid number and Stock must be an integer."

    def handle_create(self):
        bed_id, desc, price_str, stock_str = self.view.get_inputs()
        if not bed_id or not desc or not price_str or not stock_str:
            self.view.show_error("Validation Error", "All fields are required.")
            return

        price, stock, error = self.validate_numeric_inputs(price_str, stock_str)
        if error:
            self.view.show_error("Input Error", error)
            return

        new_bed = Bed(bed_id, desc, price, stock)
        success, message = self.model.add_bed(new_bed)
        if success:
            self.view.show_info("Success", message)
            self.view.clear_fields()
            self.handle_list_all()
        else:
            self.view.show_error("Error", message)

    def handle_find(self):
        bed_id, _, _, _ = self.view.get_inputs()
        if not bed_id:
            self.view.show_error("Validation Error", "Please enter a Bed ID to search.")
            return

        bed = self.model.find_bed_by_id(bed_id)
        if bed:
            self.view.set_inputs(bed)
            self.view.update_table([bed])
            taxed = bed.calculate_taxed_value()
            self.view.show_info(
                "Bed Found",
                f"ID: {bed.bed_id}\nDescription: {bed.description}\n"
                f"Computed Value + 15% Tax: ${taxed:.2f}"
            )
        else:
            self.view.show_error("Not Found", f"No bed found with ID '{bed_id}'.")

    def handle_update(self):
        bed_id, desc, price_str, stock_str = self.view.get_inputs()
        if not bed_id or not desc or not price_str or not stock_str:
            self.view.show_error("Validation Error", "All fields are required for updating.")
            return

        price, stock, error = self.validate_numeric_inputs(price_str, stock_str)
        if error:
            self.view.show_error("Input Error", error)
            return

        success, message = self.model.update_bed(bed_id, desc, price, stock)
        if success:
            self.view.show_info("Updated", message)
            self.view.clear_fields()
            self.handle_list_all()
        else:
            self.view.show_error("Error", message)

    def handle_delete(self):
        bed_id, _, _, _ = self.view.get_inputs()
        if not bed_id:
            self.view.show_error("Validation Error", "Please enter or select a Bed ID to delete.")
            return

        success, message = self.model.delete_bed(bed_id)
        if success:
            self.view.show_info("Deleted", message)
            self.view.clear_fields()
            self.handle_list_all()
        else:
            self.view.show_error("Deletion Blocked", message)

    def handle_list_all(self):
        beds = self.model.get_all_beds()
        self.view.update_table(beds)
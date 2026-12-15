from model.product import Product
from model.product_dao import ProductDAO


class ProductController:
    def __init__(self, view):
        self.view = view
        self.dao = ProductDAO()
        self.products = []
        self.setup_events()

    def setup_events(self):
        self.view.btn_refresh.config(command=self.load_all_products)
        self.view.btn_save.config(command=self.add_product)

    def calculate_total_value(self, product):
        return product.price * product.stock

    def load_all_products(self):
        try:
            self.products = self.dao.get_all_products()
            total_inventory = 0.0
            for p in self.products:
                p.total_value = self.calculate_total_value(p)
                total_inventory += p.total_value

            self.view.show_products(self.products)
            self.view.show_total_sum(total_inventory)
        except Exception as e:
            self.view.show_message("Database Error", f"Could not load products: {e}", True)

    def add_product(self):
        p_id = self.view.txt_id.get().strip()
        name = self.view.txt_name.get().strip()
        price_str = self.view.txt_price.get().strip()
        stock_str = self.view.txt_stock.get().strip()

        if not p_id or not name or not price_str or not stock_str:
            self.view.show_message("Validation", "All fields are required", True)
            return

        try:
            price = float(price_str)
            stock = int(stock_str)

            if price < 0 or stock < 0:
                self.view.show_message("Validation", "Price and stock must be positive numbers", True)
                return

            new_product = Product(p_id, name, price, stock)
            self.dao.insert_product(new_product)
            self.view.clear_inputs()
            self.load_all_products()
            self.view.show_message("Success", "Product saved to MongoDB")
        except ValueError:
            self.view.show_message("Validation", "Price must be a decimal and stock must be an integer", True)
        except Exception as e:
            self.view.show_message("Error", f"Failed to save product: {e}", True)

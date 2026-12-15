class Product:
    def __init__(self, id, name, price, stock, total_value=None):
        self.id = str(id)
        self.name = str(name)
        self.price = float(price)
        self.stock = int(stock)
        if total_value is None:
            self.total_value = self.compute_total()
        else:
            self.total_value = float(total_value)

    def compute_total(self):
        return round(self.price * self.stock, 2)

from view.product_list_view import ProductListView
from controller.product_controller import ProductController


if __name__ == "__main__":
    app_view = ProductListView()
    app_controller = ProductController(app_view)
    app_controller.load_all_products()
    app_view.mainloop()

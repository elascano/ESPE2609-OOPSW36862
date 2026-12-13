# @author Carlos Parra, ByteWorks, @ESPE
from controller.product_repository import ProductRepository
from model.product import Product


def read_int(message: str) -> int:
    while True:
        try:
            return int(input(message))
        except ValueError:
            print("Please write a whole number")


def read_float(message: str) -> float:
    while True:
        try:
            return float(input(message))
        except ValueError:
            print("Please write a number")


def read_product(id: int) -> Product:
    name = input("Name: ")
    brand = input("Brand: ")
    price = read_float("Price: ")
    stock = read_int("Stock: ")
    return Product(id, name, brand, price, stock)


def show_menu(repository: ProductRepository) -> None:
    while True:
        print("\n===== Carlos Computers Store - MongoDB =====")
        print("1. Create product")
        print("2. List products")
        print("3. Search product by id")
        print("4. Update product")
        print("5. Delete product")
        print("6. Products with low stock")
        print("0. Exit")
        option = input("Choose an option: ")

        if option == "1":
            product = read_product(read_int("Id: "))
            print("Product saved" if repository.create(product) else "That id already exists")
        elif option == "2":
            products = repository.read_all()
            if not products:
                print("There are no products")
            for product in products:
                print(product)
        elif option == "3":
            product = repository.read_by_id(read_int("Id: "))
            print(product if product else "Product not found")
        elif option == "4":
            id = read_int("Id of the product to update: ")
            if repository.read_by_id(id) is None:
                print("Product not found")
                continue
            print("Product updated" if repository.update(read_product(id)) else "Product not found")
        elif option == "5":
            print("Product deleted" if repository.delete(read_int("Id: ")) else "Product not found")
        elif option == "6":
            for product in repository.find_low_stock(read_int("Minimum stock: ")):
                print(product)
        elif option == "0":
            print("Bye!")
            break
        else:
            print("Invalid option")

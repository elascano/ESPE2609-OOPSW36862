# @author Carlos Parra, ByteWorks, @ESPE
from dotenv import load_dotenv

from controller.product_repository import ProductRepository
from view.menu import show_menu

if __name__ == "__main__":
    load_dotenv()
    show_menu(ProductRepository())

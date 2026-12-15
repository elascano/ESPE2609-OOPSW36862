import sys

from PySide6.QtWidgets import QApplication

from ec.edu.espe.acmeproducts.view.products_splash_screen import ProductsSplashScreen


def main():
    app = QApplication(sys.argv)
    app.setStyle("Fusion")
    splash = ProductsSplashScreen()
    splash.show()
    sys.exit(app.exec())


if __name__ == "__main__":
    main()

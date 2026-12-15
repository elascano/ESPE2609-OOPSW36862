from PySide6.QtCore import Qt
from PySide6.QtGui import QAction
from PySide6.QtWidgets import QMainWindow, QLabel, QApplication, QMessageBox

from ec.edu.espe.acmeproducts.view.styles import STYLE


class FrmProductsMain(QMainWindow):
    """Main window with the menu. Menu Keyboard > List all opens the (only) implemented screen."""

    def __init__(self):
        super().__init__()
        self.init_components()

    def init_components(self):
        self.setWindowTitle("ACME Products")
        self.setStyleSheet(STYLE)
        self.resize(640, 420)
        self.setCentralWidget(QLabel("ACME Products Manager\n\nUse the menu: Keyboard > List all",
                                     alignment=Qt.AlignCenter))

        self.mnu_products = self.menuBar().addMenu("ACME Products")
        self.itm_about = QAction("About", self)
        self.itm_exit = QAction("Exit", self)
        self.itm_about.triggered.connect(self.itm_about_action_performed)
        self.itm_exit.triggered.connect(QApplication.quit)
        self.mnu_products.addAction(self.itm_about)
        self.mnu_products.addAction(self.itm_exit)

        self.mnu_keyboard = self.menuBar().addMenu("Keyboard")
        self.itm_list_keyboards = QAction("List all", self)
        self.itm_list_keyboards.triggered.connect(self.itm_list_keyboards_action_performed)
        self.mnu_keyboard.addAction(self.itm_list_keyboards)

    def itm_about_action_performed(self):
        QMessageBox.information(self, "About", "ACME Products Manager 0.9.0\n(C) 2026")

    def itm_list_keyboards_action_performed(self):
        from ec.edu.espe.acmeproducts.view.frm_keyboards import FrmKeyboards
        self.frm_keyboards = FrmKeyboards()
        self.hide()
        self.frm_keyboards.show()

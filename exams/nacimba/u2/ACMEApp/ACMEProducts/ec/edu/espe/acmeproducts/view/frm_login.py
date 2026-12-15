from PySide6.QtCore import Qt
from PySide6.QtWidgets import (QWidget, QLabel, QLineEdit, QComboBox, QPushButton, QFrame,
                               QVBoxLayout, QHBoxLayout, QFormLayout, QMessageBox, QApplication)

from ec.edu.espe.acmeproducts.view.styles import STYLE


class FrmLogin(QWidget):
    """Login form (the user is hard coded, as in the Swing example)."""

    USER = "admin"
    PASSWORD = "acme2026"

    def __init__(self):
        super().__init__()
        self.init_components()

    def init_components(self):
        self.setObjectName("root")
        self.setWindowTitle("Login")
        self.setStyleSheet(STYLE)
        self.setFixedSize(380, 330)

        pnl_title = QFrame(objectName="pnlTitle")
        title = QLabel("LOGIN TO ACME PRODUCTS", alignment=Qt.AlignCenter)
        QVBoxLayout(pnl_title).addWidget(title)

        self.txt_user_name = QLineEdit()
        self.pwd_password = QLineEdit()
        self.pwd_password.setEchoMode(QLineEdit.Password)
        self.cmb_user_type = QComboBox()
        self.cmb_user_type.addItems(["Administrator", "Seller"])
        pnl_data = QFrame(objectName="pnlData")
        form = QFormLayout(pnl_data)
        form.setContentsMargins(18, 18, 18, 18)
        form.setVerticalSpacing(12)
        form.addRow("User Name:", self.txt_user_name)
        form.addRow("Password:", self.pwd_password)
        form.addRow("Type:", self.cmb_user_type)

        self.btn_login = QPushButton("Login")
        self.btn_cancel = QPushButton("Cancel")
        self.btn_login.clicked.connect(self.btn_login_action_performed)
        self.btn_cancel.clicked.connect(QApplication.quit)
        pnl_buttons = QFrame(objectName="pnlButtons")
        row = QHBoxLayout(pnl_buttons)
        row.addStretch(); row.addWidget(self.btn_login); row.addWidget(self.btn_cancel); row.addStretch()

        layout = QVBoxLayout(self)
        layout.setContentsMargins(14, 14, 14, 14)
        layout.addWidget(pnl_title); layout.addWidget(pnl_data); layout.addWidget(pnl_buttons)

    def btn_login_action_performed(self):
        self.validate_user_and_password(self.USER, self.PASSWORD)

    def validate_user_and_password(self, user: str, password: str):
        if self.txt_user_name.text() == user and self.pwd_password.text() == password:
            from ec.edu.espe.acmeproducts.view.frm_products_main import FrmProductsMain
            self.frm_main = FrmProductsMain()
            self.hide()
            self.frm_main.show()
        else:
            QMessageBox.information(self, "Login", "User or password are wrong")

from PySide6.QtCore import Qt
from PySide6.QtWidgets import QWidget, QLabel, QPushButton, QVBoxLayout

from ec.edu.espe.acmeproducts.view.styles import STYLE


class ProductsSplashScreen(QWidget):
    """First screen: name of the application and a CONTINUE button."""

    def __init__(self):
        super().__init__()
        self.init_components()

    def init_components(self):
        self.setObjectName("root")
        self.setWindowTitle("ACME Products")
        self.setStyleSheet(STYLE)
        self.setFixedSize(460, 300)

        self.lbl_title = QLabel("ACME Products Manager")
        self.lbl_title.setStyleSheet("font-size: 17pt; font-weight: bold; color: #3b5b86;")
        self.lbl_subtitle = QLabel("OOP Python Developers for fun")
        self.lbl_copyright = QLabel("(C) 2026")
        self.lbl_version = QLabel("0.9.0")
        self.btn_continue = QPushButton("CONTINUE")
        self.btn_continue.clicked.connect(self.btn_continue_action_performed)

        layout = QVBoxLayout(self)
        layout.setContentsMargins(30, 30, 30, 30)
        layout.setSpacing(10)
        for label in (self.lbl_title, self.lbl_subtitle, self.lbl_copyright, self.lbl_version):
            label.setAlignment(Qt.AlignCenter)
            layout.addWidget(label)
        layout.addStretch()
        layout.addWidget(self.btn_continue, alignment=Qt.AlignCenter)

    def btn_continue_action_performed(self):
        from ec.edu.espe.acmeproducts.view.frm_login import FrmLogin
        self.frm_login = FrmLogin()
        self.hide()
        self.frm_login.show()

from PySide6.QtCore import Qt
from PySide6.QtWidgets import (QWidget, QLabel, QPushButton, QFrame, QTableWidget, QTableWidgetItem,
                               QHeaderView, QVBoxLayout, QHBoxLayout, QMessageBox)

from ec.edu.espe.acmeproducts.controller.keyboard_controller import KeyboardController
from ec.edu.espe.acmeproducts.view.styles import STYLE


class FrmKeyboards(QWidget):
    """LIST KEYBOARDS screen (READ ALL operation of the CRUD)."""

    HEADERS = ["id", "Name", "Unit Price ($)", "Quantity", "Total Value ($)"]

    def __init__(self, controller: KeyboardController = None):
        super().__init__()
        self.controller = controller or KeyboardController()
        self.init_components()
        self.load_keyboards()

    def init_components(self):
        self.setObjectName("root")
        self.setWindowTitle("List keyboards")
        self.setStyleSheet(STYLE)
        self.resize(720, 440)

        pnl_title = QFrame(objectName="pnlTitle")
        QVBoxLayout(pnl_title).addWidget(QLabel("KEYBOARDS LIST", alignment=Qt.AlignCenter))

        self.tbl_keyboards = QTableWidget(0, len(self.HEADERS))
        self.tbl_keyboards.setHorizontalHeaderLabels(self.HEADERS)
        self.tbl_keyboards.verticalHeader().setVisible(False)
        self.tbl_keyboards.setEditTriggers(QTableWidget.NoEditTriggers)
        self.tbl_keyboards.horizontalHeader().setSectionResizeMode(QHeaderView.ResizeToContents)
        self.tbl_keyboards.horizontalHeader().setSectionResizeMode(1, QHeaderView.Stretch)

        self.lbl_summary = QLabel()
        self.lbl_summary.setStyleSheet("font-weight: bold;")

        self.btn_refresh = QPushButton("Refresh")
        self.btn_system = QPushButton("System")
        self.btn_refresh.clicked.connect(self.load_keyboards)
        self.btn_system.clicked.connect(self.btn_system_action_performed)
        pnl_buttons = QFrame(objectName="pnlButtons")
        row = QHBoxLayout(pnl_buttons)
        row.addWidget(self.lbl_summary)
        row.addStretch()
        row.addWidget(self.btn_refresh)
        row.addWidget(self.btn_system)

        layout = QVBoxLayout(self)
        layout.setContentsMargins(14, 14, 14, 14)
        layout.addWidget(pnl_title)
        layout.addWidget(self.tbl_keyboards)
        layout.addWidget(pnl_buttons)

    def load_keyboards(self):
        self.tbl_keyboards.setRowCount(0)
        self.lbl_summary.setText("")
        try:
            keyboards = self.controller.read_all_keyboards()
        except Exception as error:
            QMessageBox.critical(self, "Database error",
                                 f"The keyboards could not be read from MongoDB Atlas:\n{error}")
            return

        self.tbl_keyboards.setRowCount(len(keyboards))
        for row, keyboard in enumerate(keyboards):
            values = [str(keyboard.id), keyboard.name, f"{keyboard.unit_price:.2f}",
                      str(keyboard.quantity), f"{keyboard.calculate_total_value():.2f}"]
            for column, value in enumerate(values):
                self.tbl_keyboards.setItem(row, column, QTableWidgetItem(value))

        total = self.controller.calculate_inventory_value(keyboards)
        self.lbl_summary.setText(f"Keyboards: {len(keyboards)}    Inventory value: ${total:.2f}")

    def btn_system_action_performed(self):
        from ec.edu.espe.acmeproducts.view.frm_products_main import FrmProductsMain
        self.frm_main = FrmProductsMain()
        self.hide()
        self.frm_main.show()

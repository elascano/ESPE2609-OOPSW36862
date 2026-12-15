"""Look & feel shared by all forms (similar to the Nimbus look of the Swing example)."""
INVALID_FIELD_COLOR = "#ffcdcd"

STYLE = """
QWidget { font-family: 'Segoe UI', 'DejaVu Sans', Arial; font-size: 10pt; color: #1f2933; }
QMainWindow, QDialog, QWidget#root { background: #e9edf2; }
QFrame#pnlTitle { background: #3b5b86; border-radius: 6px; }
QFrame#pnlTitle QLabel { color: white; font-size: 14pt; font-weight: bold; }
QFrame#pnlData, QFrame#pnlButtons { background: #f6f8fb; border: 1px solid #b7c2d0; border-radius: 6px; }
QLabel { background: transparent; }
QLineEdit, QComboBox { background: white; border: 1px solid #8fa0b5; border-radius: 4px; padding: 4px 6px; min-height: 22px; }
QLineEdit:focus, QComboBox:focus { border: 2px solid #3b82c4; }
QSpinBox { min-height: 24px; }
QLineEdit[readOnly="true"] { background: #e3e8ee; font-weight: bold; }
QPushButton { min-width: 90px; min-height: 28px; padding: 3px 14px; border: 1px solid #5d7494; border-radius: 6px;
              background: qlineargradient(x1:0,y1:0,x2:0,y2:1, stop:0 #ffffff, stop:1 #cfd8e3); font-weight: bold; }
QPushButton:hover { background: qlineargradient(x1:0,y1:0,x2:0,y2:1, stop:0 #ffffff, stop:1 #b9cbe3); }
QPushButton:pressed { background: #a9bdd8; }
QMenuBar { background: #d5dde8; } QMenuBar::item:selected { background: #b9cbe3; }
QMenu { background: #f6f8fb; border: 1px solid #8fa0b5; } QMenu::item:selected { background: #b9cbe3; }
QTableWidget { background: white; color: #1f2933; gridline-color: #b7c2d0; }
QTableWidget::item:selected { background: #b9cbe3; color: #1f2933; }
QHeaderView::section { background: #d5dde8; color: #1f2933; padding: 4px; border: 1px solid #b7c2d0; }
"""

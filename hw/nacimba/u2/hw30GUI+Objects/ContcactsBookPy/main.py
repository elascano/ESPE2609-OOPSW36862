"""Launcher: python main.py"""
import os
import sys

sys.path.insert(0, os.path.join(os.path.dirname(os.path.abspath(__file__)), "src", "main", "python"))

from ec.edu.espe.contactsbook.view.frm_main import main  # noqa: E402

if __name__ == "__main__":
    main()

# Contacts Book - Python (tkinter)

Requires Python 3.10+ with tkinter (included in the python.org installers; on Debian/Ubuntu: `sudo apt install python3-tk`).

    python main.py                                   # run the application
    python -m unittest discover -s tests -t .        # logic tests

Data is stored in `data/users.csv` and `data/contacts.csv` (same format as the Java version).
Print out opens the report as HTML in the browser, which shows the print dialog; Save as PDF
writes the PDF directly.

Layout: `contactsbook/model`, `controller`, `utils` (validation, PDF, reports) and `view` (screens).

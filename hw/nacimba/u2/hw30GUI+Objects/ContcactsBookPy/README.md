# Contacts Book - Python version (tkinter)

Same structure as the Java project (`model`, `controller`, `view` + `utils`), same validations.
Only the standard library is used (tkinter ships with Python; on Linux: `sudo apt install python3-tk`).

## Run it
    python main.py

## Tests
    python -m unittest discover -s src/test/python -v

## Structure
```
main.py                                   (launcher)
src/main/python/ec/edu/espe/contactsbook/
    model/contact.py
    controller/contact_controller.py
    utils/validator.py        <- all the validation rules + typing rules
    view/frm_main.py          <- menu bar + navigation
    view/frm_contacts.py      <- form with validation
    view/frm_contact_list.py  <- table of saved contacts
src/test/python/              <- tests
```

## Validation rules
| Field | Rule |
|---|---|
| Id | required, whole number 1-9 digits, no leading zero, not repeated |
| Full Name | required, letters only (accents ok), at least name + surname, 3-60 chars |
| Email | required, valid format `name@domain.com` |
| Cell Phone | required, 10 digits starting with `09` (change `_CELL_PHONE` in validator.py for other countries) |
| Instagram / Facebook | optional, only allowed characters (Facebook 5-50) |
| Birth Date | required, `dd/MM/yyyy`, real date, not in the future, max 120 years ago. The `/` is added automatically |
| Comments | optional, max 200 chars |

Wrong characters are blocked while typing; the full check happens again when pressing **Save**.

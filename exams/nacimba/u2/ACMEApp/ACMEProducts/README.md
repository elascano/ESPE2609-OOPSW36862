# ACME Products - READ ALL Keyboards (Python + PySide6 + MongoDB Atlas)

Student #14. Implements only one action / one screen: list all keyboards.

## Business rule (after the CRUD operation)
For each keyboard read: `totalValue = unitPrice x quantity`. The screen also shows the
inventory value (sum of all total values). These values are computed, not stored.

## Database (populate manually)
In Atlas create the database `acme` and the collection `keyboards`, then use
Add Data > Insert Document, switch to the `{}` view and paste the content of `keyboards.json`.

## Run
1. `python -m venv .venv` and activate it
2. `pip install -r requirements.txt`
3. Copy `.env.example` to `.env` and set your `MONGODB_URI`
4. `python main.py`
5. Login: `admin` / `acme2026`, then menu **Keyboard > List all**

## Tests
`pip install mongomock` then `python -m unittest discover -s tests -t .`

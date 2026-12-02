# Computer Store API (Python / FastAPI)

## Ejecutar
```bash
python -m venv venv
source venv/bin/activate        # Windows: venv\Scripts\activate
pip install -r requirements.txt
cp .env.example .env            # y edita MONGODB_URI
python main.py
```

## Endpoints
- GET http://localhost:3001/computerstore/customers
- GET http://localhost:3001/computerstore/customer/{id}

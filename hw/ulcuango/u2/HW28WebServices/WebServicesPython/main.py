from fastapi import FastAPI
from routes.customerRoutes import router as customer_router

app = FastAPI(title="ComputerStore API - Josselyn Ulcuango, CodeLex, @ESPE")
app.include_router(customer_router)
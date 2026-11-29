import uvicorn
from fastapi import FastAPI
from pymongo import MongoClient
from routers.customer_routers import router as customer_router

app = FastAPI()
port = 3000

# Verificación de conexión al iniciar el servidor
@app.on_event("startup")
def startup_db_client():
    try:
        client = MongoClient("mongodb+srv://dasangoquiza1_db_user:PZtLpCtxccVdj9xP@cluster0.fausufe.mongodb.net/oop")
        client.admin.command('ping')
        print("System connected to MongoDb Database")
    except Exception as error:
        print("MongoDB error:", error)

# Registramos el router con el prefijo /computerstore
app.include_router(customer_router, prefix="/computerstore")

if __name__ == "__main__":
    print(f"Daniel's computers store server is running on port {port}")
    uvicorn.run("main:app", host="0.0.0.0", port=port, reload=True)

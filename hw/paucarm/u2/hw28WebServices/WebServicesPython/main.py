# @author Paucar Matias, ByteWorks, @ESPE
import uvicorn
from fastapi import FastAPI

from routes.customer_routes import router

PORT = 3020

app = FastAPI(title="Matias's computer store")
app.include_router(router, prefix="/computerstore")

if __name__ == "__main__":
    print(f"Matias's computer store server is running on port -> {PORT}")
    uvicorn.run(app, host="127.0.0.1", port=PORT)

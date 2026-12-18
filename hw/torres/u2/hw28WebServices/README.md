# hw28 Web Services

Matias Paucar, ByteWorks, @ESPE

Computer store customers (CRUD) with MongoDB, in four languages.

| Project | Port | Install | Run |
|---|---|---|---|
| WebServicesJS | 3018 | `npm install` | `npm start` |
| WebServicesTS | 3019 | `npm install` | `npm start` |
| WebServicesPython | 3020 | `pip install -r requirements.txt` | `python main.py` |
| WebServicesJava/ComputerStore | 3021 | | `mvn spring-boot:run` |

Before running, copy `.env.example` as `.env` inside the project and write the user and password of the database.
The `.env` file is not uploaded to GitHub.

| Method | Route |
|---|---|
| GET | /computerstore/customers |
| GET | /computerstore/customers/{id} |
| POST | /computerstore/customers |
| PUT | /computerstore/customers/{id} |
| DELETE | /computerstore/customers/{id} |

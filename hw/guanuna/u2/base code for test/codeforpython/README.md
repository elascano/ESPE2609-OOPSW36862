# Contacts Book - Python

Versión en Python del proyecto **codeforjava**. Conserva las mismas
características:

- Login con usuario, contraseña y tipo de usuario.
- Contraseñas guardadas con **PBKDF2 + sal aleatoria** (nunca en texto plano).
- Formulario de contactos con validación en vivo.
- Campos inválidos en **rojo** y mensaje explicativo en el tooltip.
- Persistencia en **MongoDB Atlas**.
- Mismos usuarios iniciales: `admin` / `1234` (Manager) y `friend` / `1234` (Friends).
- Base de datos distinta a la del proyecto Java: **`contactsbook_python`**.

La interfaz está hecha con **Tkinter**, que viene incluido con Python.

## 1. Requisitos

- Python 3.10 o superior.
- Tkinter (incluido normalmente con Python en Windows).
- Visual Studio Code con la extensión **Python**.
- Conexión a Internet para MongoDB Atlas.

Comprobar que Tkinter está disponible:

```powershell
python -c "import tkinter; print(tkinter.TkVersion)"
```

## 2. Instalar dependencias

Abrir una terminal en la carpeta `codeforpython` y ejecutar:

```powershell
pip install -r requirements.txt
```

Dependencias:

- `pymongo`: conexión a MongoDB.
- `dnspython`: necesaria para las cadenas `mongodb+srv://` de Atlas.

Tkinter no se instala con `pip`; viene con Python.

## 3. Ejecutar desde Visual Studio Code

1. Abrir Visual Studio Code.
2. `File` → `Open Folder...`.
3. Seleccionar la carpeta **`codeforpython`**.
4. Instalar las dependencias si todavía no están instaladas.
5. Presionar **F5** o usar `Run and Debug` → **Ejecutar Contacts Book (Python)**.

También se puede ejecutar desde la terminal:

```powershell
python app.py
```

## 4. Usuarios iniciales

La primera vez que se ejecuta la aplicación, si la colección `users` de
`contactsbook_python` está vacía, se crean:

| Usuario | Contraseña | Tipo |
|---------|------------|------|
| `admin` | `1234` | Manager |
| `friend` | `1234` | Friends |

El combo **Type** del login debe coincidir con el rol del usuario.
La contraseña se guarda con este formato:

```text
pbkdf2_sha256$210000$<salBase64>$<hashBase64>
```

## 5. Base de datos

Configuración por defecto en `utils/config.py`:

```text
Base de datos: contactsbook_python
Colección de usuarios: users
Colección de contactos: contacts
```

Se puede cambiar sin tocar el código con variables de entorno:

```powershell
$env:MONGODB_URI="mongodb+srv://usuario:clave@cluster.mongodb.net/?retryWrites=true&w=majority"
$env:MONGODB_DB="contactsbook_python"
$env:MONGODB_USERS_COLLECTION="users"
$env:MONGODB_CONTACTS_COLLECTION="contacts"
```

También se pueden cambiar los usuarios iniciales:

```powershell
$env:APP_SEED_MANAGER_USERNAME="admin"
$env:APP_SEED_MANAGER_PASSWORD="OtraClave2026"
$env:APP_SEED_FRIEND_USERNAME="friend"
$env:APP_SEED_FRIEND_PASSWORD="OtraClave2026"
```

La colección `contacts` guarda los mismos campos que el proyecto Java:

`id`, `fullName`, `email`, `cellPhoneNumber`, `instagram`, `facebook`,
`isKnow`, `type`, `gender`, `hobbies`, `birthDate`, `comments`.

## 6. Validaciones implementadas

La validación se ejecuta mientras se escribe, al perder el foco y al presionar
**Save**. Si un dato no cumple, el campo se pinta de rojo y el tooltip explica
el error.

| Campo | Regla |
|-------|-------|
| ID | Obligatorio, numérico, mayor que 0 y no repetido en MongoDB |
| Full Name | Obligatorio, 3 a 80 caracteres, solo letras, espacios, puntos, apóstrofes y guiones |
| Email | Obligatorio, formato `nombre@dominio.com` |
| Cell Phone Number | Obligatorio, 7 a 15 dígitos, puede iniciar con `+` |
| Instagram | Opcional, usuario válido de 1 a 30 caracteres (acepta `@`) |
| Facebook | Opcional, usuario o URL válida de Facebook |
| Birth Date | Obligatoria, formato `dd/MM/yyyy`, fecha real, no futura y máximo 120 años |
| Comments | Opcional, máximo 500 caracteres |
| Type / Gender | Deben ser opciones válidas del combo |
| Login | Usuario y contraseña obligatorios; el rol debe coincidir |

## 7. Estructura de paquetes

```text
codeforpython
├── app.py                  Punto de entrada
├── smoke_test.py           Prueba del backend contra MongoDB
├── requirements.txt
├── .vscode
│   └── launch.json         Configuración para ejecutar con F5
├── model
│   ├── contact.py          Entidad Contact
│   ├── user.py             Entidad User y UserRole
│   ├── validation.py       Reglas de validación
│   └── repositories.py     MongoDB y repositorios
├── controller
│   ├── app_context.py      Composición de dependencias
│   ├── auth_controller.py  Login
│   ├── contact_controller.py Guardado de contactos
│   ├── database_bootstrap.py Índices y usuarios iniciales
│   └── results.py          Resultados de login y guardado
├── view
│   ├── login_view.py       Ventana de login
│   ├── contacts_view.py    Formulario de contactos
│   └── widgets.py          Resaltado y validación en vivo
└── utils
    ├── config.py           Configuración
    ├── date_utils.py       Fechas
    └── security.py         PBKDF2
```

## 8. Prueba rápida sin interfaz

```powershell
python smoke_test.py
```

La prueba:

- Verifica el hash PBKDF2.
- Verifica validaciones de correo y fecha.
- Inicia sesión con `admin` / `1234`.
- Guarda un contacto temporal en `contactsbook_python`.
- Comprueba que el ID duplicado se rechaza.
- Verifica que la contraseña del usuario está hasheada.
- Elimina el contacto temporal al finalizar.

## 9. Nota de seguridad

- La contraseña no se puede desencriptar: se compara el hash con la contraseña
  ingresada usando PBKDF2 y comparación en tiempo constante.
- Para un entorno real, no se debe dejar la cadena de conexión con credenciales
  dentro del repositorio; usar variables de entorno o un gestor de secretos.
- Cambiar las contraseñas de demostración antes de publicar la aplicación.

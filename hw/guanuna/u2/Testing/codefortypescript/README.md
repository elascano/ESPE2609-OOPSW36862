# Contacts Book - TypeScript

Versión en **TypeScript** del proyecto **codeforjava**. Conserva las mismas
características:

- Login con usuario, contraseña y tipo de usuario.
- Contraseñas guardadas con **PBKDF2 + sal aleatoria** (nunca en texto plano).
- Formulario de contactos con **validación en vivo**.
- Campos inválidos en **rojo** y mensaje explicativo en el tooltip (`title`).
- Persistencia en **MongoDB Atlas**.
- Mismos usuarios iniciales: `admin` / `1234` (Manager) y `friend` / `1234` (Friends).
- Base de datos distinta a las de Java y Python: **`contactsbook_typescript`**.

La interfaz es una **página web local** servida por Express, que se abre en el
navegador. Se ejecuta y depura desde Visual Studio Code igual que los otros
proyectos.

## 1. Requisitos

- Node.js 18 o superior (probado con Node.js 24).
- Visual Studio Code.
- Conexión a Internet para MongoDB Atlas.

Comprobar la instalación:

```powershell
node -v
npm -v
```

## 2. Instalar dependencias

Abrir una terminal en la carpeta `codefortypescript` y ejecutar:

```powershell
npm install
```

Dependencias:

- `express`: servidor web local.
- `mongodb`: controlador oficial de MongoDB.
- `typescript`, `@types/node` y `@types/express`: solo para desarrollo.

La caché de npm se guarda en `E:\npm-cache-codefortypescript` (configurado en
`.npmrc`) porque la unidad `C:` tiene poco espacio libre.

## 3. Ejecutar desde Visual Studio Code

1. Abrir Visual Studio Code.
2. `File` → `Open Folder...`.
3. Seleccionar la carpeta **`codefortypescript`**.
4. Presionar **F5** (configuración **"Ejecutar Contacts Book (TypeScript)"**).

La tarea previa compila el proyecto y luego se inicia el servidor. El navegador
se abre automáticamente en `http://localhost:3000`.

También se puede ejecutar desde la terminal:

```powershell
npm start
```

Si el puerto 3000 está ocupado:

```powershell
$env:PORT="3100"
npm start
```

## 4. Usuarios iniciales

La primera vez que se ejecuta la aplicación, si la colección `users` de
`contactsbook_typescript` está vacía, se crean:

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

Configuración por defecto en `utils/config.ts`:

```text
Base de datos: contactsbook_typescript
Colección de usuarios: users
Colección de contactos: contacts
```

Se puede cambiar sin tocar el código con variables de entorno:

```powershell
$env:MONGODB_URI="mongodb+srv://usuario:clave@cluster.mongodb.net/?retryWrites=true&w=majority"
$env:MONGODB_DB="contactsbook_typescript"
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
el error. El servidor vuelve a validar antes de guardar en MongoDB.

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
codefortypescript
├── app.ts                     Punto de entrada (servidor web)
├── smoke_test.ts              Prueba del backend contra MongoDB
├── package.json
├── tsconfig.json              Compilación del servidor
├── tsconfig.client.json       Compilación de la interfaz
├── .vscode
│   ├── launch.json            Ejecutar con F5
│   └── tasks.json             Compilar antes de ejecutar
├── model
│   ├── contact.ts             Entidad Contact
│   ├── user.ts                Entidad User y UserRole
│   ├── validation.ts          Reglas de validación compartidas
│   └── repositories.ts        MongoDB y repositorios
├── controller
│   ├── appContext.ts          Composición de dependencias
│   ├── authController.ts      Login
│   ├── contactController.ts   Guardado de contactos
│   ├── databaseBootstrap.ts   Índices y usuarios iniciales
│   ├── webServer.ts           Servidor Express y API
│   └── results.ts             Resultados de login y guardado
├── view
│   ├── client
│   │   ├── main.ts            Conecta login y contactos
│   │   ├── loginView.ts       Vista de login
│   │   ├── contactsView.ts    Vista de contactos
│   │   ├── fieldHighlighter.ts Validación visual en vivo
│   │   └── api.ts             Cliente HTTP
│   └── public
│       ├── index.html         Formularios
│       ├── styles.css         Estilos
│       └── js/                JavaScript compilado (se genera)
└── utils
    ├── config.ts              Configuración
    ├── dateUtils.ts           Fechas
    └── security.ts            PBKDF2
```

## 8. Prueba rápida sin navegador

```powershell
npm run smoke
```

La prueba:

- Verifica el hash PBKDF2.
- Verifica validaciones de correo y fecha.
- Inicia sesión con `admin` / `1234`.
- Guarda un contacto temporal en `contactsbook_typescript`.
- Comprueba que el ID duplicado se rechaza.
- Verifica que la contraseña del usuario está hasheada.
- Elimina el contacto temporal al finalizar.

## 9. Nota de seguridad

- La contraseña no se puede desencriptar: se compara el hash con la contraseña
  ingresada usando PBKDF2 y comparación en tiempo constante.
- Para un entorno real, no se debe dejar la cadena de conexión con credenciales
  dentro del repositorio; usar variables de entorno o un gestor de secretos.
- Cambiar las contraseñas de demostración antes de publicar la aplicación.

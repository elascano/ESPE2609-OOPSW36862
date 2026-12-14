# codeforjava

Proyecto Java de escritorio (NetBeans + Maven) basado en la interfaz **HW11GUI Interfaces**.
Se conservaron los cuatro formularios y su diseño visual; se agregó:

- Validación de datos en vivo y al guardar.
- Campos inválidos pintados en rojo con un mensaje en el tooltip.
- Persistencia de contactos y usuarios en **MongoDB Atlas**.
- Contraseñas guardadas con **PBKDF2 + sal aleatoria** (nunca en texto plano).

## 1. Requisitos

- JDK 17 o superior.
- NetBeans (el proyecto es Maven, se abre directamente).
- Conexión a Internet para MongoDB Atlas.
- No hace falta instalar MongoDB localmente.

## 2. Abrir y ejecutar en NetBeans

1. Abrir NetBeans.
2. `File` → `Open Project...`.
3. Seleccionar la carpeta `codeforjava`.
4. Ejecutar el proyecto con el botón **Run** (clase principal: `ec.edu.espe.codeforjava.controller.App`).
5. En la pantalla de bienvenida presionar **Continue**.

> Si aparece `Could not find or load main class ${packageClassName}`, NetBeans
> no tiene configurada la clase principal. El proyecto ya incluye
> `nbactions.xml` con `ec.edu.espe.codeforjava.controller.App`. Si el error
> continúa, cerrar y volver a abrir el proyecto, o ir a
> `Properties` → `Run` → `Main Class` y seleccionar esa clase.

Si se quiere preparar la base de datos sin abrir la interfaz, ejecutar como *Run File*:

```
src/main/java/ec/edu/espe/codeforjava/controller/DatabaseSetup.java
```

o desde Maven:

```bash
mvn compile exec:java -Dexec.mainClass=ec.edu.espe.codeforjava.controller.DatabaseSetup
```

## 3. Usuarios iniciales

La primera vez que se usa la aplicación, si la colección `users` está vacía, se crean:

| Usuario | Contraseña | Tipo |
|---------|------------|------|
| `admin` | `1234` | Manager |
| `friend` | `1234` | Friends |

El combo **Type** del login debe coincidir con el rol del usuario.
Las contraseñas no se guardan así: se guarda un hash con el formato:

```
pbkdf2_sha256$210000$<salBase64>$<hashBase64>
```

Para cambiar los usuarios iniciales, editar `src/main/resources/application.properties`
o definir variables de entorno antes de iniciar la aplicación:

```powershell
$env:APP_SEED_MANAGER_USERNAME="admin"
$env:APP_SEED_MANAGER_PASSWORD="UnaClaveMasSegura2026"
```

## 4. Configuración de MongoDB

Archivo: `src/main/resources/application.properties`

```properties
mongodb.uri=mongodb+srv://...
mongodb.database=contactsbook
mongodb.collection.users=users
mongodb.collection.contacts=contacts
```

Se puede sobreescribir sin recompilar:

```powershell
$env:MONGODB_URI="mongodb+srv://usuario:clave@cluster.mongodb.net/?retryWrites=true&w=majority"
$env:MONGODB_DB="contactsbook"
```

La base `contactsbook` contiene:

- `users`: usuario, hash de contraseña, rol, estado y fecha de creación.
- `contacts`: todos los datos del formulario de contacto.
- Índices únicos en `users.username` y `contacts.id`.

## 5. Validaciones implementadas

La validación se ejecuta mientras se escribe, al perder el foco y al presionar **Save**.
Si un dato no cumple, el campo se pinta de rojo y el tooltip explica el error.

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

## 6. Estructura de paquetes (POO)

```
ec.edu.espe.codeforjava
├── model
│   ├── Contact.java                  Entidad de dominio
│   ├── User.java                     Entidad de dominio
│   ├── UserRole.java                 Enum de roles
│   ├── ContactRepository.java        Contrato de persistencia
│   ├── UserRepository.java           Contrato de persistencia
│   ├── MongoConnection.java          Conexión a MongoDB
│   ├── MongoContactRepository.java   Implementación MongoDB
│   ├── MongoUserRepository.java      Implementación MongoDB
│   ├── ContactDocumentMapper.java    Entidad ↔ documento BSON
│   ├── UserDocumentMapper.java       Entidad ↔ documento BSON
│   ├── Validator.java                Interfaz de validación
│   ├── ValidationResult.java         Resultado campo → mensaje
│   ├── ContactValidator.java         Reglas de contacto
│   ├── UserValidator.java            Reglas de usuario/login
│   ├── DataAccessException.java      Error de acceso a datos
│   └── DuplicateContactException.java ID repetido
├── view
│   ├── ContactsBookSplashScreen.java Formularios NetBeans (.java + .form)
│   ├── FrmLogin.java
│   ├── FrmContactsBook.java
│   ├── FrmContacts.java
│   ├── FieldHighlighter.java         Pinta/restaura campos inválidos
│   └── FieldValidationGroup.java     Validación en vivo por campo
├── controller
│   ├── App.java                      Punto de entrada y arranque
│   ├── AppContext.java               Composition root: inyecta dependencias
│   ├── LoginController.java          Coordina login y validación
│   ├── LoginResult.java              Resultado del login
│   ├── ContactController.java        Coordina validación y guardado
│   ├── ContactSaveResult.java        Resultado del guardado
│   ├── DatabaseBootstrap.java        Índices y usuarios iniciales
│   └── DatabaseSetup.java            Ejecución opcional por consola
└── utils
    ├── AppConfig.java                Lee application.properties y variables de entorno
    ├── DateUtils.java                Conversión y formato de fechas
    ├── PasswordEncryptor.java        Contrato de protección de contraseñas
    └── Pbkdf2PasswordEncryptor.java  Implementación PBKDF2
```

Responsabilidad de cada paquete:

- **model**: entidades, reglas de negocio, validaciones y acceso a datos.
  Es el "Model" del patrón MVC.
- **view**: formularios Swing y soporte visual (resaltado y validación en vivo).
  No conoce MongoDB ni PBKDF2.
- **controller**: casos de uso, coordinación entre vista y modelo, arranque de la
  aplicación y composición de dependencias (`AppContext`).
- **utils**: utilidades reutilizables de configuración, fechas y seguridad.

Los controladores dependen de las abstracciones del modelo
(`UserRepository`, `ContactRepository`, `Validator`) y de
`PasswordEncryptor`; `AppContext` decide qué implementaciones concretas se usan.

## 7. Diseño de los formularios

Los archivos `.form` se copiaron tal cual desde HW11 y son idénticos byte a byte.
El código de `initComponents()` también conserva el diseño original.
La validación se configura en `addNotify()` y en los métodos de evento, fuera
del bloque generado por el editor de formularios de NetBeans.

## 8. Pruebas

Pruebas unitarias (no necesitan Internet):

```bash
mvn test
```

Prueba de integración real contra MongoDB Atlas:

```powershell
$env:RUN_MONGO_TESTS="true"
mvn test
```

La prueba de integración crea y elimina un contacto temporal, verifica el login
y comprueba que el hash guardado no sea la contraseña en texto plano.

## 9. Nota de seguridad

- La contraseña no se puede desencriptar: se compara el hash con la contraseña
  ingresada usando PBKDF2 y comparación en tiempo constante.
- Para un entorno real, no se debe dejar la cadena de conexión con credenciales
  dentro del repositorio; usar variables de entorno o un gestor de secretos.
- Cambiar las contraseñas de demostración antes de publicar la aplicación.

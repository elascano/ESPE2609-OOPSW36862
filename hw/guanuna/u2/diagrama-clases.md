```mermaid
classDiagram
    direction LR

    namespace utils {
        class AppConfig {
            +load() AppConfig
            +getMongoUri() String
            +getDatabaseName() String
        }
        class DateUtils {
            +parseBirthDate(String) Optional
            +formatBirthDate(LocalDate) String
        }
        class PasswordEncryptor {
            <<interface>>
            +encrypt(String) String
            +matches(String, String) boolean
        }
        class Pbkdf2PasswordEncryptor {
            +encrypt(String) String
            +matches(String, String) boolean
        }
    }

    namespace model {
        class Contact {
            +int id
            +String fullName
            +String email
            +String cellPhoneNumber
            +String instagram
            +String facebook
            +boolean isKnow
            +String type
            +String gender
            +List hobbies
            +LocalDate birthDate
            +String comments
        }
        class User {
            +String username
            +String passwordHash
            +UserRole role
            +boolean active
            +Instant createdAt
        }
        class UserRole {
            <<enumeration>>
            MANAGER
            FRIEND
            +fromDisplayName(String) Optional
        }
        class Validator {
            <<interface>>
            +validate(value) ValidationResult
        }
        class ValidationResult {
            +addError(field, message)
            +getMessage(field) String
            +isValid() boolean
        }
        class ContactValidator {
            +validate(Contact) ValidationResult
            +validateIdText(String) String
            +validateEmail(String) String
            +validateBirthDate(String) String
        }
        class UserValidator {
            +validate(Credentials) ValidationResult
            +validateUsername(String) String
            +validateLoginPassword(String) String
        }
        class ContactRepository {
            <<interface>>
            +existsById(int) boolean
            +save(Contact)
            +findAll() List
        }
        class UserRepository {
            <<interface>>
            +findByUsername(String) Optional
            +save(User)
        }
        class MongoConnection {
            +getDatabase() MongoDatabase
            +close()
        }
        class MongoContactRepository {
            +save(Contact)
            +findAll() List
        }
        class MongoUserRepository {
            +findByUsername(String) Optional
            +save(User)
        }
        class ContactDocumentMapper {
            +toDocument(Contact) Document
            +fromDocument(Document) Contact
        }
        class UserDocumentMapper {
            +toDocument(User) Document
            +fromDocument(Document) User
        }
        class DataAccessException {
            +DataAccessException(String)
        }
        class DuplicateContactException
    }

    namespace controller {
        class App {
            +main(String[]) void
        }
        class AppContext {
            +getInstance() AppContext
            +getLoginController() LoginController
            +getContactController() ContactController
            +initializeDatabase()
            +close()
        }
        class LoginController {
            +login(String, String, String) LoginResult
        }
        class ContactController {
            +validate(Contact) ValidationResult
            +save(Contact) ContactSaveResult
        }
        class LoginResult {
            +isSuccess() boolean
            +getMessage() String
            +getValidation() ValidationResult
        }
        class ContactSaveResult {
            +isSuccess() boolean
            +getMessage() String
            +getValidation() ValidationResult
        }
        class DatabaseBootstrap {
            +ensureReady()
        }
        class DatabaseSetup {
            +main(String[]) void
        }
    }

    namespace view {
        class ContactsBookSplashScreen
        class FrmLogin {
            +FrmLogin()
        }
        class FrmContacts {
            +FrmContacts()
        }
        class FieldHighlighter {
            +markInvalid(component, message)
            +markValid(component)
            +setHint(component, hint)
        }
        class FieldValidationGroup {
            +add(component, field, rule)
            +apply(ValidationResult)
        }
    }

    App ..> AppContext
    App ..> ContactsBookSplashScreen
    AppContext --> LoginController
    AppContext --> ContactController
    AppContext --> DatabaseBootstrap
    AppContext --> MongoConnection

    DatabaseSetup --> AppContext

    FrmLogin ..> FieldValidationGroup
    FrmLogin --> UserValidator
    FrmLogin ..> LoginController
    FrmLogin ..> LoginResult
    FrmLogin ..> FrmContacts

    FrmContacts ..> FieldValidationGroup
    FrmContacts --> ContactValidator
    FrmContacts ..> ContactController
    FrmContacts ..> ContactSaveResult

    FieldValidationGroup --> FieldHighlighter

    LoginController --> UserRepository
    LoginController --> PasswordEncryptor
    LoginController --> UserValidator
    LoginController --> DatabaseBootstrap
    LoginController ..> LoginResult

    ContactController --> ContactRepository
    ContactController --> ContactValidator
    ContactController --> DatabaseBootstrap
    ContactController ..> ContactSaveResult

    ContactValidator ..|> Validator
    UserValidator ..|> Validator
    ContactValidator ..> ValidationResult
    UserValidator ..> ValidationResult
    ContactValidator ..> DateUtils

    ContactRepository ..> Contact
    UserRepository ..> User
    User --> UserRole

    MongoContactRepository ..|> ContactRepository
    MongoUserRepository ..|> UserRepository
    MongoContactRepository --> MongoConnection
    MongoUserRepository --> MongoConnection
    MongoContactRepository ..> ContactDocumentMapper
    MongoUserRepository ..> UserDocumentMapper
    ContactDocumentMapper ..> Contact
    UserDocumentMapper ..> User

    Pbkdf2PasswordEncryptor ..|> PasswordEncryptor

    DatabaseBootstrap --> MongoConnection
    DatabaseBootstrap --> UserRepository
    DatabaseBootstrap --> PasswordEncryptor
    DatabaseBootstrap --> AppConfig

    DataAccessException <|-- DuplicateContactException
```
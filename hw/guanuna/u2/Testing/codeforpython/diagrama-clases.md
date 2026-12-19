classDiagram
    %% Paquetes
    package utils {
        AppConfig : +mongoUri : String
        AppConfig : +databaseName : String
        DateUtils : +parseBirthDate(text) : date|None
        DateUtils : +formatDate(value) : String
        Pbkdf2PasswordEncryptor : +encrypt(plain) : String
        Pbkdf2PasswordEncryptor : +matches(plain, encrypted) : boolean
    }

    package model {
        Contact : +id : int
        Contact : +fullName : String
        Contact : +email : String
        Contact : +cellPhoneNumber : String
        Contact : +instagram : String
        Contact : +facebook : String
        Contact : +isKnown : boolean
        Contact : +type : String
        Contact : +gender : String
        Contact : +hobbies : List~String~
        Contact : +birthDate : date|None
        Contact : +comments : String
        Contact : +toDisplayText() : String

        User : +username : String
        User : +passwordHash : String
        User : +role : UserRole
        User : +active : boolean
        User : +createdAt : datetime

        UserRole : +MANAGER : String
        UserRole : +FRIEND : String
        UserRole : +fromDisplayName(name) : UserRole|None

        ValidationResult : +addError(field, message)
        ValidationResult : +getMessage(field) : String
        ValidationResult : +isValid() : boolean
        ValidationResult : +getErrors() : Dict
        ValidationResult : +getSummary() : String

        ContactValidator : +validate(contact, birthDateText, idText) : ValidationResult
        ContactValidator : +validateIdText(text) : String|None
        ContactValidator : +validateFullName(name) : String|None
        ContactValidator : +validateEmail(email) : String|None
        ContactValidator : +validateCellPhone(phone) : String|None
        ContactValidator : +validateBirthDate(text) : String|None
        ContactValidator : +validateType(type) : String|None
        ContactValidator : +validateGender(gender) : String|None
        ContactValidator : +validateHobbies(hobbies) : String|None
        ContactValidator : +validateComments(comments) : String|None

        UserValidator : +validate(username, password, role) : ValidationResult
        UserValidator : +validateUsername(username) : String|None
        UserValidator : +validateLoginPassword(password) : String|None
        UserValidator : +validateRole(role) : String|None

        DataAccessException : +message : String
        DuplicateContactException : +message : String
    }

    package controller {
        AppContext : +getInstance() : AppContext
        AppContext : +initializeDatabase() : void
        AppContext : +close() : void

        AuthController : +login(username, password, role) : LoginResult
        ContactController : +validate(contact) : ValidationResult
        ContactController : +save(contact) : ContactSaveResult

        LoginResult : +success : boolean
        LoginResult : +user : User|None
        LoginResult : +message : String
        LoginResult : +validation : ValidationResult
        LoginResult : +authenticationFailure : boolean

        ContactSaveResult : +success : boolean
        ContactSaveResult : +message : String
        ContactSaveResult : +validation : ValidationResult
        ContactSaveResult : +contact : Contact|None

        DatabaseBootstrap : +ensureReady() : void
        DatabaseBootstrap : +_createIndexes() : void
        DatabaseBootstrap : +_seedInitialUsers() : void
    }

    package view {
        FrmLogin : +_username_var : StringVar
        FrmLogin : +_password_var : StringVar
        FrmLogin : +_role_var : StringVar
        FrmLogin : +_highlighter : FieldHighlighter
        FrmLogin : +_validation_group : FieldValidationGroup

        FrmContacts : +_id_var : StringVar
        FrmContacts : +_full_name_var : StringVar
        FrmContacts : +_email_var : StringVar
        FrmContacts : +_cell_phone_var : StringVar
        FrmContacts : +_birth_date_var : StringVar
        FrmContacts : +_is_known_var : BooleanVar
        FrmContacts : +_type_var : StringVar
        FrmContacts : +_gender_var : StringVar

        FieldHighlighter : +INVALID_BACKGROUND : String
        FieldHighlighter : +markInvalid(widget, message)
        FieldHighlighter : +markValid(widget)
        FieldHighlighter : +setHint(widget, hint)

        FieldValidationGroup : +add(widget, field, rule, getter, hint)
        FieldValidationGroup : +apply(result) : void
        FieldValidationGroup : +validateAll() : ValidationResult
        FieldValidationGroup : +clearAll() : void
    }

    %% Relaciones principales
    AppContext ..> AuthController : usa
    AppContext ..> ContactController : usa
    AppContext ..> DatabaseBootstrap : crea
    AppContext ..> MongoConnection : tiene

    AuthController ..> UserRepository : usa
    AuthController ..> PasswordEncryptor : usa
    AuthController ..> UserValidator : usa
    AuthController ..> LoginResult : devuelve

    ContactController ..> ContactRepository : usa
    ContactController ..> ContactValidator : usa
    ContactController ..> DatabaseBootstrap : usa
    ContactController ..> ContactSaveResult : devuelve

    FieldValidationGroup ..> FieldHighlighter : usa

    FrmLogin ..> FieldValidationGroup : usa
    FrmLogin ..> UserValidator : usa
    FrmLogin ..> FieldHighlighter : usa

    FrmContacts ..> FieldValidationGroup : usa
    FrmContacts ..> ContactValidator : usa
    FrmContacts ..> FieldHighlighter : usa

    ContactValidator ..|> Validator : implementa
    UserValidator ..|> Validator : implementa

    DataAccessException <|-- DuplicateContactException : hereda

    ValidationResult <|-- LoginResult : es tipo de
    ValidationResult <|-- ContactSaveResult : es tipo de

    UserRole :|> Enumerado : enumeración

    Contact --> UserRole : tiene rol
    Contact --> ValidationResult : validado por

    User --> UserRole : pertenece a
    User --> PasswordEncryptor : usa para hash

    DbBootstrap --> AppConfig : usa configuración
    DbBootstrap --> MongoConnection : usa conexión

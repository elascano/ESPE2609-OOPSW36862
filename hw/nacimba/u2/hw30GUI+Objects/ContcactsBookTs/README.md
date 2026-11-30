# Contacts Book - TypeScript version

Same structure as the Java project (`model`, `controller`, `view` + `utils`), same validations.

## Run it
- Quick: open `index.html` in the browser (the compiled `dist/bundle.js` is already included).
- After editing the code: `npm install` then `npm run build` (type check + bundle), then reload `index.html`.

## Tests
`npm test`  (validator, controller and a full simulated use of the screens)

## Structure
```
src/main/ts/main.ts
src/main/ts/ec/edu/espe/contactsbook/
    model/Contact.ts
    controller/ContactController.ts
    utils/Validator.ts      <- all the validation rules
    utils/dom.ts            <- small helpers (build elements, dialog)
    view/FrmMain.ts         <- menu bar + navigation (#home, #add, #list, #about)
    view/FrmContacts.ts     <- form with validation
    view/FrmContactList.ts  <- table of saved contacts
src/test/ts/                <- tests
```

## Validation rules
| Field | Rule |
|---|---|
| Id | required, whole number 1-9 digits, no leading zero, not repeated |
| Full Name | required, letters only (accents ok), at least name + surname, 3-60 chars |
| Email | required, valid format `name@domain.com` |
| Cell Phone | required, 10 digits starting with `09` (change `CELL_PHONE` in Validator.ts for other countries) |
| Instagram / Facebook | optional, only allowed characters (Facebook 5-50) |
| Birth Date | required, `dd/MM/yyyy`, real date, not in the future, max 120 years ago. The `/` is added automatically |
| Comments | optional, max 200 chars |

Wrong characters are blocked while typing; the full check happens again when pressing **Save**.

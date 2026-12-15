# Furniture Management TypeScript

Folders in the project root: `model`, `view`, `controller`, `persistence`.

## Run

1. Open this folder in VS Code.
2. Run `npm install`.
3. Run `Copy-Item .env.example .env` in PowerShell.
4. Edit `.env` and set your own MongoDB Atlas URI.
5. Run `npm run build`.
6. Run `npm start`.
7. Open `http://localhost:3000`.

MongoDB database: `FurnitureDB`. Collection: `furniture`.

The form calculates `totalPrice = unitPrice * quantity` before Create and Update. Delete requires confirmation and is blocked when there are five or more furniture records.

Never upload `.env` to GitHub.

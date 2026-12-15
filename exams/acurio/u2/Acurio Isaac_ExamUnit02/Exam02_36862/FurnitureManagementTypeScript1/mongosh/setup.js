const database = db.getSiblingDB("FurnitureDB");

if (!database.getCollectionNames().includes("furniture")) {
    database.createCollection("furniture");
}

database.furniture.createIndex({ id: 1 }, { unique: true });
print("FurnitureDB and furniture collection are ready.");

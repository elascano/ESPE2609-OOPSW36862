"""Model: data access object for the MongoDB Atlas database."""
import os
from typing import List, Optional

from pymongo import MongoClient

from ec.edu.espe.acmeproducts.model.keyboard import Keyboard

try:  # optional: read the connection string from a ".env" file
    from dotenv import load_dotenv
    load_dotenv()
except ImportError:  # pragma: no cover
    pass


class KeyboardDAO:
    """Talks to MongoDB Atlas. The connection is opened the first time it is needed."""

    def __init__(self, db_url: Optional[str] = None, collection=None):
        self._db_url = db_url or os.environ.get("MONGODB_URI", "")
        self._collection = collection          # a collection can be injected (tests)

    def _get_collection(self):
        if self._collection is None:
            if not self._db_url:
                raise ConnectionError("MONGODB_URI is not configured. Copy .env.example to .env")
            client = MongoClient(self._db_url, serverSelectionTimeoutMS=5000)
            database = client[os.environ.get("MONGODB_DATABASE", "acme")]
            self._collection = database[os.environ.get("MONGODB_KEYBOARD_COLLECTION", "keyboards")]
        return self._collection

    def find_all(self) -> List[Keyboard]:
        """READ ALL: every keyboard of the collection, ordered by id."""
        return [Keyboard.from_document(document)
                for document in self._get_collection().find().sort("_id", 1)]

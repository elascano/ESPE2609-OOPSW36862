import unittest

import mongomock

from ec.edu.espe.acmeproducts.controller.keyboard_controller import KeyboardController
from ec.edu.espe.acmeproducts.model.keyboard_dao import KeyboardDAO


class ReadAllKeyboardsTest(unittest.TestCase):
    def setUp(self):
        self.collection = mongomock.MongoClient().acme.keyboards
        self.controller = KeyboardController(KeyboardDAO(collection=self.collection))

    def test_reads_all_ordered_and_computes_values(self):
        self.collection.insert_many([
            {"_id": 2, "name": "Redragon Kumara", "unitPrice": 40, "quantity": 5},
            {"_id": 1, "name": "Logitech K120", "unitPrice": 12.5, "quantity": 10},
        ])
        keyboards = self.controller.read_all_keyboards()
        self.assertEqual([k.id for k in keyboards], [1, 2])
        self.assertEqual(keyboards[0].calculate_total_value(), 125.0)
        self.assertEqual(self.controller.calculate_inventory_value(keyboards), 325.0)

    def test_empty_collection(self):
        self.assertEqual(self.controller.read_all_keyboards(), [])
        self.assertEqual(self.controller.calculate_inventory_value([]), 0)

    def test_invalid_document_is_reported(self):
        self.collection.insert_one({"_id": 1, "name": "No price"})
        with self.assertRaises(ValueError):
            self.controller.read_all_keyboards()


if __name__ == "__main__":
    unittest.main()

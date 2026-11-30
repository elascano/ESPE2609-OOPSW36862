import os
import sys
import unittest
from datetime import date

sys.path.insert(0, os.path.join(os.path.dirname(__file__), "..", "..", "main", "python"))

from ec.edu.espe.contactsbook.controller.contact_controller import ContactController  # noqa: E402
from ec.edu.espe.contactsbook.model.contact import Contact  # noqa: E402


def make(i):
    return Contact(i, "Ana Lopez", "ana@x.com", "0991234567", "", "", True, "Friend", "F", ["Reading"], date(2000, 1, 1), "")


class ControllerTest(unittest.TestCase):
    def test_add_and_duplicate(self):
        c = ContactController()
        c.add(make(1))
        self.assertEqual(c.count(), 1)
        with self.assertRaises(ValueError):
            c.add(make(1))

    def test_remove(self):
        c = ContactController()
        c.add(make(1))
        self.assertTrue(c.remove_by_id(1))
        self.assertFalse(c.remove_by_id(1))
        self.assertEqual(c.count(), 0)

    def test_str_shows_typed_birth_date(self):
        self.assertIn("birthDate=01/01/2000", str(make(1)))


if __name__ == "__main__":
    unittest.main()

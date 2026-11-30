import os
import sys
import unittest
from datetime import date

sys.path.insert(0, os.path.join(os.path.dirname(__file__), "..", "..", "main", "python"))

from ec.edu.espe.contactsbook.utils import validator as v  # noqa: E402


class ValidatorTest(unittest.TestCase):
    def test_id(self):
        self.assertIsNone(v.validate_id("12"))
        for bad in ("", "0", "1a", "1234567890", "-5", "01"):
            self.assertIsNotNone(v.validate_id(bad), bad)

    def test_full_name(self):
        self.assertIsNone(v.validate_full_name("Mateo Nacimba"))
        self.assertIsNone(v.validate_full_name("José Núñez O'Brien-Peña"))
        for bad in ("", "Mateo", "Mateo 123", "Mateo  Nacimba", "Ma_teo Nacimba", "A"):
            self.assertIsNotNone(v.validate_full_name(bad), bad)

    def test_email(self):
        self.assertIsNone(v.validate_email("mateo.n@espe.edu.ec"))
        for bad in ("", "mateo.espe.edu", "a@b", "a..b@c.com", "a b@c.com", "@c.com", "a@c..com"):
            self.assertIsNotNone(v.validate_email(bad), bad)

    def test_cell_phone(self):
        self.assertIsNone(v.validate_cell_phone("0991234567"))
        for bad in ("", "099123", "0891234567", "09912345ab", "09912345678"):
            self.assertIsNotNone(v.validate_cell_phone(bad), bad)

    def test_social(self):
        self.assertIsNone(v.validate_instagram(""))
        self.assertIsNone(v.validate_instagram("@mateo_n.01"))
        self.assertIsNotNone(v.validate_instagram("ma teo!"))
        self.assertIsNone(v.validate_facebook(""))
        self.assertIsNone(v.validate_facebook("mateo.nacimba"))
        self.assertIsNotNone(v.validate_facebook("ab"))

    def test_birth_date(self):
        self.assertIsNone(v.validate_birth_date("25/12/2000"))
        self.assertIsNone(v.validate_birth_date("29/02/2000"))
        for bad in ("", "30/02/2000", "29/02/2001", "1/1/2000", "01/01/2999", "01/01/1800", "aa/bb/cccc", "2000-12-25"):
            self.assertIsNotNone(v.validate_birth_date(bad), bad)
        self.assertEqual(v.parse_birth_date("25/12/2000"), date(2000, 12, 25))

    def test_input_rules(self):
        self.assertTrue(v.InputRules.CELL_PHONE("09"))
        self.assertFalse(v.InputRules.CELL_PHONE("1"))
        self.assertFalse(v.InputRules.CELL_PHONE("09123456789"))
        self.assertFalse(v.InputRules.ID("0"))
        self.assertTrue(v.InputRules.ID(""))
        self.assertTrue(v.InputRules.FULL_NAME("Ana Núñez"))
        self.assertFalse(v.InputRules.FULL_NAME("Ana1"))
        self.assertFalse(v.InputRules.FULL_NAME(" Ana"))
        self.assertFalse(v.InputRules.FULL_NAME("Ana  Lopez"))
        self.assertTrue(v.InputRules.BIRTH_DATE("25/12/2000"))
        self.assertFalse(v.InputRules.BIRTH_DATE("25/12/20001"))
        self.assertFalse(v.InputRules.BIRTH_DATE("2a"))


if __name__ == "__main__":
    unittest.main()

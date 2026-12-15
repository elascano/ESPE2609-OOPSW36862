"""Tests of the logic layer (no screen needed):  python -m unittest discover -s tests -t ."""
import os
import tempfile
import unittest
from datetime import date

from contactsbook.controller.contact_controller import ContactController
from contactsbook.controller.user_controller import UserController
from contactsbook.model.contact import Contact
from contactsbook.utils import date_utils, pdf_exporter, report_service, user_guide, validator


class ValidatorTests(unittest.TestCase):
    def test_login(self):
        self.assertTrue(validator.is_valid_user_name("Mateo_1"))
        self.assertFalse(validator.is_valid_user_name("ab"))
        self.assertFalse(validator.is_valid_user_name("with space"))
        self.assertTrue(validator.is_valid_password("abcd"))
        self.assertFalse(validator.is_valid_password("ab c"))

    def test_contact_fields(self):
        self.assertTrue(validator.is_valid_id("15"))
        self.assertFalse(validator.is_valid_id("0"))
        self.assertFalse(validator.is_valid_id("1234567890"))
        self.assertTrue(validator.is_valid_full_name("María  José"))
        self.assertFalse(validator.is_valid_full_name("Maria"))
        self.assertFalse(validator.is_valid_full_name("Maria 2"))
        self.assertTrue(validator.is_valid_email("a.b@espe.edu.ec"))
        self.assertFalse(validator.is_valid_email("a@b"))
        self.assertTrue(validator.is_valid_cell_phone("0991234567"))
        self.assertFalse(validator.is_valid_cell_phone("1991234567"))
        self.assertTrue(validator.is_valid_instagram(""))
        self.assertFalse(validator.is_valid_instagram("bad name"))
        self.assertTrue(validator.is_valid_facebook(""))
        self.assertFalse(validator.is_valid_facebook("abc"))
        self.assertFalse(validator.is_valid_comments("x" * 201))

    def test_birth_date(self):
        self.assertTrue(validator.is_valid_birth_date("29/02/2024"))
        self.assertFalse(validator.is_valid_birth_date("30/02/2024"))
        self.assertFalse(validator.is_valid_birth_date("1/1/2000"))
        self.assertFalse(validator.is_valid_birth_date("01/01/2999"))
        self.assertFalse(validator.is_valid_birth_date("01/01/1800"))

    def test_search_text(self):
        self.assertTrue(validator.is_valid_search_text("ma.te_o@x"))
        self.assertFalse(validator.is_valid_search_text("a;b"))


class DateTests(unittest.TestCase):
    def test_age_and_next_birthday(self):
        self.assertEqual(date_utils.age(date(2000, 5, 10), date(2026, 5, 9)), 25)
        self.assertEqual(date_utils.age(date(2000, 5, 10), date(2026, 5, 10)), 26)
        self.assertEqual(date_utils.next_birthday(date(2000, 2, 29), date(2027, 1, 1)), date(2027, 2, 28))
        self.assertEqual(date_utils.next_birthday(date(2000, 1, 1), date(2026, 6, 1)), date(2027, 1, 1))


class ControllerTests(unittest.TestCase):
    def setUp(self):
        self.tmp = tempfile.TemporaryDirectory()
        self.contacts = ContactController(self.tmp.name)

    def tearDown(self):
        self.tmp.cleanup()

    def test_users(self):
        users = UserController(self.tmp.name)
        self.assertIsNotNone(users.authenticate("Mateo", "Nacimba", "Manager"))
        self.assertIsNone(users.authenticate("Mateo", "wrong", "Manager"))
        self.assertIsNone(users.authenticate("Mateo", "Nacimba", "Friend"))
        self.assertFalse(users.authenticate("Matias", "Paucar", "Friend").is_manager)

    def test_crud_and_persistence(self):
        self.assertEqual(len(self.contacts.find_all()), 6)
        new = Contact(10, "Ana Lopez", "ana@x.com", "0911111111", "", "", True, "Job", "F",
                      ["Reading"], date(2000, 1, 1), "line1\nline2 | pipe \\ slash")
        self.contacts.add(new)
        reloaded = ContactController(self.tmp.name)
        self.assertEqual(len(reloaded.find_all()), 7)
        self.assertEqual(reloaded.find_by_id(10).comments, new.comments)
        self.assertTrue(reloaded.exists_email("ANA@x.com"))
        self.assertFalse(reloaded.exists_email("ana@x.com", ignore_id=10))
        self.assertTrue(reloaded.delete(10))
        self.assertFalse(reloaded.delete(10))

    def test_search(self):
        self.assertEqual(len(self.contacts.search("All fields", "mat")), 2)
        self.assertEqual(len(self.contacts.search("ID", "3")), 1)
        self.assertEqual(len(self.contacts.search(gender="F")), 2)
        self.assertEqual(len(self.contacts.search(contact_type="Gym")), 1)
        self.assertEqual(len(self.contacts.upcoming_birthdays(3)), 3)

    def test_reports_and_pdf(self):
        for index in range(len(report_service.REPORT_NAMES)):
            data = report_service.build(index, self.contacts)
            self.assertTrue(data.rows)
            path = os.path.join(self.tmp.name, f"r{index}.pdf")
            pdf_exporter.export(path, data.title, data.columns, data.rows)
            with open(path, "rb") as handle:
                raw = handle.read()
            self.assertTrue(raw.startswith(b"%PDF-1.4"))
            self.assertTrue(raw.rstrip().endswith(b"%%EOF"))
        self.assertIn("<table>", report_service.to_html(report_service.build(0, self.contacts)))
        self.assertIn("Login", user_guide.as_text())


if __name__ == "__main__":
    unittest.main()

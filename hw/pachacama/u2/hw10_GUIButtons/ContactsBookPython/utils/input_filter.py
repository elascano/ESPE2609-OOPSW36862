# Filtro de entrada para tk.Entry: bloquea, mientras el usuario escribe o pega
# texto, los caracteres no permitidos y el texto que supera la longitud máxima.
# Equivale al DocumentFilter de la versión Java.
# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk


class InputFilter:

    def __init__(self, is_allowed_character, max_length: int):
        self._is_allowed_character = is_allowed_character
        self._max_length = max_length

    @staticmethod
    def letters_and_spaces(max_length: int) -> "InputFilter":
        return InputFilter(lambda character: character.isalpha() or character == " ", max_length)

    @staticmethod
    def digits_only(max_length: int) -> "InputFilter":
        return InputFilter(lambda character: character in "0123456789", max_length)

    def accepts(self, new_value: str) -> bool:
        return (len(new_value) <= self._max_length
                and all(self._is_allowed_character(character) for character in new_value))

    def apply_to(self, entry: tk.Entry) -> None:
        def validate(new_value: str) -> bool:
            if self.accepts(new_value):
                return True
            entry.bell()
            return False

        command = entry.register(validate)
        entry.configure(validate="key", validatecommand=(command, "%P"))

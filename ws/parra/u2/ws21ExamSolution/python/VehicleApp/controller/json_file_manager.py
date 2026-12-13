# @author Carlos Parra, ByteWorks, @ESPE
import json
import os

from model.vehicle import Vehicle


class JsonFileManager:
    def __init__(self, file_path: str):
        self._file_path = file_path

    def save(self, vehicles: list[Vehicle]) -> None:
        os.makedirs(os.path.dirname(self._file_path) or ".", exist_ok=True)
        with open(self._file_path, "w", encoding="utf-8") as file:
            json.dump([vehicle.to_dict() for vehicle in vehicles], file, indent=2)

    def load(self) -> list[Vehicle]:
        if not os.path.exists(self._file_path):
            return []
        try:
            with open(self._file_path, "r", encoding="utf-8") as file:
                text = file.read().strip()
            return [Vehicle.from_dict(data) for data in json.loads(text)] if text else []
        except (json.JSONDecodeError, KeyError) as error:
            print(f"Error reading the file --> {error}")
            return []

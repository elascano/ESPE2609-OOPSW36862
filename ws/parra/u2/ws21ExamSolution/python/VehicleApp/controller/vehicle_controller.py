# @author Carlos Parra, ByteWorks, @ESPE
from typing import Optional

from model.vehicle import Vehicle


class VehicleController:
    def __init__(self):
        self._vehicles: list[Vehicle] = []

    def add(self, vehicle: Vehicle) -> bool:
        if self.find_by_id(vehicle.id) is not None:
            return False
        self._vehicles.append(vehicle)
        return True

    def find_by_id(self, id: int) -> Optional[Vehicle]:
        for vehicle in self._vehicles:
            if vehicle.id == id:
                return vehicle
        return None

    def update(self, id: int, brand: str, model: str, year: int) -> bool:
        vehicle = self.find_by_id(id)
        if vehicle is None:
            return False
        vehicle.brand = brand
        vehicle.model = model
        vehicle.year = year
        return True

    def delete(self, id: int) -> bool:
        vehicle = self.find_by_id(id)
        if vehicle is None:
            return False
        self._vehicles.remove(vehicle)
        return True

    def get_all(self) -> list[Vehicle]:
        return list(self._vehicles)

    def set_all(self, vehicles: list[Vehicle]) -> None:
        self._vehicles = []
        for vehicle in vehicles:
            self.add(vehicle)

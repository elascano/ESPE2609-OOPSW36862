class EnergyDrink:
    def __init__(self, id: int, name: str, base_price: float, final_price: float = 0.0):
        self.__id = id
        self.__name = name
        self.__base_price = base_price
        self.__final_price = final_price

    def get_id(self) -> int:
        return self.__id

    def set_id(self, id: int) -> None:
        self.__id = id

    def get_name(self) -> str:
        return self.__name

    def set_name(self, name: str) -> None:
        self.__name = name

    def get_base_price(self) -> float:
        return self.__base_price

    def set_base_price(self, base_price: float) -> None:
        self.__base_price = base_price

    def get_final_price(self) -> float:
        return self.__final_price

    def set_final_price(self, final_price: float) -> None:
        self.__final_price = final_price
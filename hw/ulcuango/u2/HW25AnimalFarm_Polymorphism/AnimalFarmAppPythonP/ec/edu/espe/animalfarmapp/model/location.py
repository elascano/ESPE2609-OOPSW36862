class Location:
    def __init__(self, description: str):
        self.__description = description

    def get_description(self) -> str:
        return self.__description

    def set_description(self, description: str):
        self.__description = description

    def __str__(self) -> str:
        return f"Location{{description={self.__description}}}"
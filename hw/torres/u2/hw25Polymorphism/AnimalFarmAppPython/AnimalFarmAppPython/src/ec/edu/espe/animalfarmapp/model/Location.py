class Location:
    """
    @author Ostin Torres, CodeLex,@ESPE
    """

    def __init__(self, description: str):
        self._description = description

    def __str__(self) -> str:
        return "Location{" + "description=" + self._description + "}"

    @property
    def description(self) -> str:
        """the description"""
        return self._description

    @description.setter
    def description(self, description: str) -> None:
        self._description = description

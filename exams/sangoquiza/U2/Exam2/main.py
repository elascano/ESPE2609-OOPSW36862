from controllers.doll_controller import DollController
from views.console_view import ConsoleView


def main() -> None:
    view = ConsoleView()
    controller = DollController(view)
    controller.run()


if __name__ == "__main__":
    main()
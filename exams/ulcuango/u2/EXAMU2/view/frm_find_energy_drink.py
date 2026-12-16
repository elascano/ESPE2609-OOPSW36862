import tkinter as tk
from tkinter import messagebox
from controller.energy_drink_controller import EnergyDrinkController
from model.energy_drink import EnergyDrink


class FrmFindEnergyDrink:
    def __init__(self, controller: EnergyDrinkController):
        self.__controller = controller
        self.__root = tk.Tk()
        self.__root.title("ACME Company - Find Energy Drink by ID")
        self.__root.geometry("420x280")
        self.__root.resizable(False, False)
        self.__build_widgets()

    def __build_widgets(self) -> None:
        lbl_title = tk.Label(self.__root, text="Find Energy Drink by ID", font=("Arial", 14, "bold"))
        lbl_title.pack(pady=12)

        search_frame = tk.Frame(self.__root)
        search_frame.pack(pady=5)

        lbl_id = tk.Label(search_frame, text="Product ID:", font=("Arial", 10))
        lbl_id.grid(row=0, column=0, padx=5)

        self.__txt_id = tk.Entry(search_frame, width=15, font=("Arial", 10))
        self.__txt_id.grid(row=0, column=1, padx=5)

        self.__btn_search = tk.Button(search_frame, text="Search", command=self.on_search_click, width=10)
        self.__btn_search.grid(row=0, column=2, padx=5)

        result_frame = tk.Frame(self.__root)
        result_frame.pack(pady=15, padx=20, fill="x")

        tk.Label(result_frame, text="Name:", font=("Arial", 10, "bold")).grid(row=0, column=0, sticky="w", pady=5)
        self.__lbl_name_value = tk.Label(result_frame, text="-", font=("Arial", 10))
        self.__lbl_name_value.grid(row=0, column=1, sticky="w", padx=10, pady=5)

        tk.Label(result_frame, text="Base Price (DB):", font=("Arial", 10, "bold")).grid(row=1, column=0, sticky="w", pady=5)
        self.__lbl_base_price_value = tk.Label(result_frame, text="-", font=("Arial", 10))
        self.__lbl_base_price_value.grid(row=1, column=1, sticky="w", padx=10, pady=5)

        tk.Label(result_frame, text="Final Price (+15% Tax):", font=("Arial", 10, "bold")).grid(row=2, column=0, sticky="w", pady=5)
        self.__lbl_final_price_value = tk.Label(result_frame, text="-", font=("Arial", 10))
        self.__lbl_final_price_value.grid(row=2, column=1, sticky="w", padx=10, pady=5)

    def on_search_click(self) -> None:
        raw_id = self.__txt_id.get().strip()
        if not raw_id.isdigit():
            messagebox.showwarning("Invalid Input", "Please enter a valid numeric ID.")
            self.clear_fields()
            return

        drink = self.__controller.find_energy_drink_by_id(int(raw_id))
        if drink is None:
            messagebox.showinfo("Not Found", f"No energy drink found with ID {raw_id}.")
            self.clear_fields()
        else:
            self.display_drink(drink)

    def display_drink(self, drink: EnergyDrink) -> None:
        self.__lbl_name_value.config(text=drink.get_name())
        self.__lbl_base_price_value.config(text=f"${drink.get_base_price():.2f}")
        self.__lbl_final_price_value.config(text=f"${drink.get_final_price():.2f}")

    def clear_fields(self) -> None:
        self.__lbl_name_value.config(text="-")
        self.__lbl_base_price_value.config(text="-")
        self.__lbl_final_price_value.config(text="-")

    def run(self) -> None:
        self.__root.mainloop()
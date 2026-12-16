import tkinter as tk
from tkinter import ttk, messagebox

class BedView(tk.Tk):
    def __init__(self, controller):
        super().__init__()
        self.controller = controller
        self.title("ACME Company - Beds Management System (MVC)")
        self.geometry("780x540")
        self.resizable(False, False)

        self.create_widgets()

    def create_widgets(self):
        title_label = tk.Label(self, text="ACME BEDS INVENTORY MANAGEMENT", font=("Arial", 16, "bold"))
        title_label.pack(pady=10)

        form_frame = tk.LabelFrame(self, text="Bed Information", padx=15, pady=10)
        form_frame.pack(fill="x", padx=20, pady=5)

        tk.Label(form_frame, text="Bed ID:").grid(row=0, column=0, sticky="w", pady=5)
        self.entry_id = tk.Entry(form_frame, width=25)
        self.entry_id.grid(row=0, column=1, padx=10, pady=5)

        tk.Label(form_frame, text="Description / Model:").grid(row=0, column=2, sticky="w", pady=5)
        self.entry_desc = tk.Entry(form_frame, width=30)
        self.entry_desc.grid(row=0, column=3, padx=10, pady=5)

        tk.Label(form_frame, text="Unit Price ($):").grid(row=1, column=0, sticky="w", pady=5)
        self.entry_price = tk.Entry(form_frame, width=25)
        self.entry_price.grid(row=1, column=1, padx=10, pady=5)

        tk.Label(form_frame, text="Stock Quantity:").grid(row=1, column=2, sticky="w", pady=5)
        self.entry_stock = tk.Entry(form_frame, width=30)
        self.entry_stock.grid(row=1, column=3, padx=10, pady=5)

        btn_frame = tk.Frame(self)
        btn_frame.pack(pady=10)

        self.btn_create = tk.Button(btn_frame, text="Create", width=13, bg="#4CAF50", fg="white", command=self.controller.handle_create)
        self.btn_create.grid(row=0, column=0, padx=5)

        self.btn_find = tk.Button(btn_frame, text="Find by ID", width=13, bg="#2196F3", fg="white", command=self.controller.handle_find)
        self.btn_find.grid(row=0, column=1, padx=5)

        self.btn_update = tk.Button(btn_frame, text="Update", width=13, bg="#FF9800", fg="white", command=self.controller.handle_update)
        self.btn_update.grid(row=0, column=2, padx=5)

        self.btn_delete = tk.Button(btn_frame, text="Delete", width=13, bg="#F44336", fg="white", command=self.controller.handle_delete)
        self.btn_delete.grid(row=0, column=3, padx=5)

        self.btn_list = tk.Button(btn_frame, text="List All", width=13, bg="#607D8B", fg="white", command=self.controller.handle_list_all)
        self.btn_list.grid(row=0, column=4, padx=5)

        self.btn_clear = tk.Button(btn_frame, text="Clear Fields", width=13, command=self.clear_fields)
        self.btn_clear.grid(row=0, column=5, padx=5)

        table_frame = tk.LabelFrame(self, text="Beds List (Computed Business Logic Values)", padx=10, pady=10)
        table_frame.pack(fill="both", expand=True, padx=20, pady=10)

        columns = ("id", "description", "price", "stock", "inventory_val", "taxed_val")
        self.tree = ttk.Treeview(table_frame, columns=columns, show="headings", height=11)

        self.tree.heading("id", text="Bed ID")
        self.tree.heading("description", text="Description")
        self.tree.heading("price", text="Unit Price ($)")
        self.tree.heading("stock", text="Stock Qty")
        self.tree.heading("inventory_val", text="Stored Value ($)")
        self.tree.heading("taxed_val", text="Value + 15% Tax ($)")

        self.tree.column("id", width=80, anchor="center")
        self.tree.column("description", width=200, anchor="w")
        self.tree.column("price", width=100, anchor="e")
        self.tree.column("stock", width=80, anchor="center")
        self.tree.column("inventory_val", width=120, anchor="e")
        self.tree.column("taxed_val", width=130, anchor="e")

        self.tree.pack(fill="both", expand=True)
        self.tree.bind("<<TreeviewSelect>>", self.on_row_select)

    def get_inputs(self):
        return (
            self.entry_id.get().strip(),
            self.entry_desc.get().strip(),
            self.entry_price.get().strip(),
            self.entry_stock.get().strip()
        )

    def set_inputs(self, bed):
        self.clear_fields()
        self.entry_id.insert(0, bed.bed_id)
        self.entry_desc.insert(0, bed.description)
        self.entry_price.insert(0, str(bed.unit_price))
        self.entry_stock.insert(0, str(bed.stock_quantity))

    def clear_fields(self):
        self.entry_id.delete(0, tk.END)
        self.entry_desc.delete(0, tk.END)
        self.entry_price.delete(0, tk.END)
        self.entry_stock.delete(0, tk.END)

    def update_table(self, beds):
        for row in self.tree.get_children():
            self.tree.delete(row)
        for bed in beds:
            self.tree.insert(
                "",
                tk.END,
                values=(
                    bed.bed_id,
                    bed.description,
                    f"{bed.unit_price:.2f}",
                    bed.stock_quantity,
                    f"{bed.total_value:.2f}",
                    f"{bed.calculate_taxed_value():.2f}"
                )
            )

    def on_row_select(self, event):
        selected = self.tree.focus()
        if selected:
            values = self.tree.item(selected, "values")
            self.clear_fields()
            self.entry_id.insert(0, values[0])
            self.entry_desc.insert(0, values[1])
            self.entry_price.insert(0, values[2])
            self.entry_stock.insert(0, values[3])

    def show_info(self, title, message):
        messagebox.showinfo(title, message)

    def show_error(self, title, message):
        messagebox.showerror(title, message)
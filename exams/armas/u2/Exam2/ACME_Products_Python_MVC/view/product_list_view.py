import tkinter as tk
from tkinter import ttk, messagebox


class ProductListView(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("ACME Company - Product Management 2: List All)")
        self.geometry("760x500")
        self.resizable(False, False)
        self.create_widgets()

    def create_widgets(self):
        main_frame = tk.Frame(self, padx=15, pady=15)
        main_frame.pack(fill=tk.BOTH, expand=True)

        lbl_title = tk.Label(main_frame, text="ACME Company | Product List (List All)", font=("Arial", 15, "bold"))
        lbl_title.pack(anchor="w")

        lbl_sub = tk.Label(main_frame, text="Showing all products from database", font=("Arial", 10))
        lbl_sub.pack(anchor="w", pady=(0, 10))

        form_frame = tk.LabelFrame(main_frame, text="Add Product (Insert to DB)", padx=10, pady=8)
        form_frame.pack(fill=tk.X, pady=(0, 10))

        tk.Label(form_frame, text="ID:").grid(row=0, column=0, sticky="w")
        self.txt_id = tk.Entry(form_frame, width=10)
        self.txt_id.grid(row=1, column=0, padx=(0, 8))

        tk.Label(form_frame, text="Product Name:").grid(row=0, column=1, sticky="w")
        self.txt_name = tk.Entry(form_frame, width=25)
        self.txt_name.grid(row=1, column=1, padx=(0, 8))

        tk.Label(form_frame, text="Unit Price:").grid(row=0, column=2, sticky="w")
        self.txt_price = tk.Entry(form_frame, width=12)
        self.txt_price.grid(row=1, column=2, padx=(0, 8))

        tk.Label(form_frame, text="Stock Qty:").grid(row=0, column=3, sticky="w")
        self.txt_stock = tk.Entry(form_frame, width=12)
        self.txt_stock.grid(row=1, column=3, padx=(0, 12))

        self.btn_save = tk.Button(form_frame, text="Save Product", width=14)
        self.btn_save.grid(row=1, column=4)

        top_bar = tk.Frame(main_frame)
        top_bar.pack(fill=tk.X, pady=(0, 8))

        self.btn_refresh = tk.Button(top_bar, text="Refresh List", width=15)
        self.btn_refresh.pack(side=tk.LEFT)

        self.lbl_count = tk.Label(top_bar, text="Total Products: 0", font=("Arial", 10, "bold"))
        self.lbl_count.pack(side=tk.RIGHT)

        columns = ("id", "name", "price", "stock", "total")
        self.product_table = ttk.Treeview(main_frame, columns=columns, show="headings", height=11)

        self.product_table.heading("id", text="ID")
        self.product_table.heading("name", text="Product Name")
        self.product_table.heading("price", text="Unit Price")
        self.product_table.heading("stock", text="Stock Qty")
        self.product_table.heading("total", text="Computed Total Value")

        self.product_table.column("id", width=90, anchor="center")
        self.product_table.column("name", width=250, anchor="w")
        self.product_table.column("price", width=110, anchor="e")
        self.product_table.column("stock", width=100, anchor="center")
        self.product_table.column("total", width=160, anchor="e")

        self.product_table.pack(fill=tk.BOTH, expand=True)

        bottom_bar = tk.Frame(main_frame)
        bottom_bar.pack(fill=tk.X, pady=(10, 0))

        self.lbl_total_sum = tk.Label(bottom_bar, text="Total Inventory Value: $0.00", font=("Arial", 12, "bold"))
        self.lbl_total_sum.pack(side=tk.RIGHT)

    def show_products(self, products):
        for row in self.product_table.get_children():
            self.product_table.delete(row)

        for p in products:
            self.product_table.insert("", tk.END, values=(
                p.id,
                p.name,
                f"${p.price:.2f}",
                p.stock,
                f"${p.total_value:.2f}"
            ))
        self.lbl_count.config(text=f"Total Products: {len(products)}")

    def show_total_sum(self, total):
        self.lbl_total_sum.config(text=f"Total Inventory Value: ${total:.2f}")

    def clear_inputs(self):
        self.txt_id.delete(0, tk.END)
        self.txt_name.delete(0, tk.END)
        self.txt_price.delete(0, tk.END)
        self.txt_stock.delete(0, tk.END)

    def show_message(self, title, text, is_error=False):
        if is_error:
            messagebox.showerror(title, text)
        else:
            messagebox.showinfo(title, text)

import tkinter as tk
from tkinter import messagebox
from controller.apartment_logic import ApartmentLogic


class FrmDeleteApartment:
    def __init__(self, root: tk.Tk):
        self.controller = ApartmentLogic()
        self.root = root
        self.root.title("ACME-Company")

        tk.Label(root, text="ACME-Company").grid(row=0, column=0, columnspan=3, pady=10)

        tk.Label(root, text="Apartment ID:").grid(row=1, column=0)
        self.searchIdEntry = tk.Entry(root)
        self.searchIdEntry.grid(row=1, column=1)
        tk.Button(root, text="Search", command=self.searchApartment).grid(row=1, column=2)

        tk.Label(root, text="Name:").grid(row=2, column=0)
        self.nameEntry = tk.Entry(root)
        self.nameEntry.grid(row=2, column=1)

        tk.Label(root, text="ID:").grid(row=3, column=0)
        self.saveIdEntry = tk.Entry(root)
        self.saveIdEntry.grid(row=3, column=1)

        tk.Label(root, text="Monthly Rent:").grid(row=4, column=0)
        self.rentEntry = tk.Entry(root)
        self.rentEntry.grid(row=4, column=1)

        tk.Label(root, text="Total Cost:").grid(row=5, column=0)
        self.totalEntry = tk.Entry(root)
        self.totalEntry.grid(row=5, column=1)

        tk.Button(root, text="Save", command=self.saveApartment).grid(row=6, column=0, pady=10)
        tk.Button(root, text="Delete", command=self.deleteApartment).grid(row=6, column=1, pady=10)

    def saveApartment(self):
        try:
            apartmentId = int(self.saveIdEntry.get())
            name = self.nameEntry.get()
            rent = float(self.rentEntry.get())
            if self.controller.create(apartmentId, name, rent):
                total = self.controller.computeTotal(rent)
                self.totalEntry.delete(0, tk.END)
                self.totalEntry.insert(0, str(total))
                messagebox.showinfo("ACME-Company", "Saved.")
            else:
                messagebox.showerror("ACME-Company", "ID already exists.")
        except ValueError:
            messagebox.showerror("ACME-Company", "Invalid data.")

    def searchApartment(self):
        try:
            apartmentId = int(self.searchIdEntry.get())
            apartment = self.controller.findById(apartmentId)
            if apartment is None:
                messagebox.showinfo("ACME-Company", "Not found.")
                return
            self.nameEntry.delete(0, tk.END)
            self.nameEntry.insert(0, apartment.getName())
            self.saveIdEntry.delete(0, tk.END)
            self.saveIdEntry.insert(0, str(apartment.getId()))
            self.rentEntry.delete(0, tk.END)
            self.rentEntry.insert(0, str(apartment.getRent()))
            self.totalEntry.delete(0, tk.END)
            self.totalEntry.insert(0, str(apartment.getTotalCost()))
        except ValueError:
            messagebox.showerror("ACME-Company", "Invalid ID.")

    def deleteApartment(self):
        try:
            apartmentId = int(self.searchIdEntry.get())
            deleted, message = self.controller.delete(apartmentId)
            messagebox.showinfo("ACME-Company", message)
            if deleted:
                self.searchIdEntry.delete(0, tk.END)
                self.nameEntry.delete(0, tk.END)
                self.saveIdEntry.delete(0, tk.END)
                self.rentEntry.delete(0, tk.END)
                self.totalEntry.delete(0, tk.END)
        except ValueError:
            messagebox.showerror("ACME-Company", "Invalid ID.")


if __name__ == "__main__":
    root = tk.Tk()
    app = FrmDeleteApartment(root)
    root.mainloop()

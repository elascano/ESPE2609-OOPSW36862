# @author Andrés Pachacama, ByteWorks, @ESPE
import tkinter as tk

from view.frm_contacts import FrmContacts


def main():
    root = tk.Tk()
    FrmContacts(root)
    root.mainloop()


if __name__ == "__main__":
    main()

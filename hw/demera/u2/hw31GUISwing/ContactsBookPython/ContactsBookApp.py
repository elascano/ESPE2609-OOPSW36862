import tkinter as tk
from tkinter import ttk, messagebox
from model.ContactRepository import ContactRepository
from controller.ContactsController import ContactsController

HOBBIES=['Play the Guitar','Watch movies','Play Soccer','Play Basketball','Cooking','Reading','Running','Swimming']
CONTACT_TYPES=['Friend','Family','Job Mate','Team Mate','High School','Gym']
class ContactsBookApp:
    def __init__(self):
        self.controller=ContactsController(ContactRepository())
        self.root=tk.Tk(); self.root.title("Francisco's Contact Book"); self.root.geometry('600x420')
        self.show_splash()
    def clear(self):
        for widget in self.root.winfo_children(): widget.destroy()
    def show_splash(self):
        self.clear(); frame=ttk.Frame(self.root,padding=35); frame.pack(expand=True)
        ttk.Label(frame,text="Francisco's Contact Book",font=('Arial',24,'bold')).pack(pady=12)
        ttk.Label(frame,text='OOP Java Developers\\n(C) 2026  |  Version 0.9.0',font=('Arial',12)).pack(pady=12)
        ttk.Button(frame,text='Continue',command=self.show_login).pack(pady=20)
    def show_login(self):
        self.clear(); frame=ttk.Frame(self.root,padding=30); frame.pack(expand=True)
        ttk.Label(frame,text='LOGIN TO CONTACTS',font=('Arial',18,'bold')).grid(row=0,column=0,columnspan=2,pady=12)
        ttk.Label(frame,text='User:').grid(row=1,column=0,padx=8,pady=8,sticky='e')
        user=tk.StringVar(); ttk.Entry(frame,textvariable=user,width=28).grid(row=1,column=1,pady=8)
        ttk.Label(frame,text='Password:').grid(row=2,column=0,padx=8,pady=8,sticky='e')
        password=tk.StringVar(); ttk.Entry(frame,textvariable=password,show='*',width=28).grid(row=2,column=1,pady=8)
        ttk.Label(frame,text='Type:').grid(row=3,column=0,padx=8,pady=8,sticky='e')
        user_type=tk.StringVar(value='Manager'); ttk.Combobox(frame,textvariable=user_type,values=['Manager','Friend'],state='readonly').grid(row=3,column=1,pady=8,sticky='w')
        def login():
            if user.get()=='Francisco' and password.get()=='Demera':
                self.show_main()
            else: messagebox.showerror('Login','Invalid username or password.')
        ttk.Button(frame,text='Login',command=login).grid(row=4,column=1,pady=12,sticky='w')
        ttk.Button(frame,text='Cancel',command=self.show_splash).grid(row=4,column=1,pady=12,sticky='e')
    def show_main(self):
        self.clear(); menu=tk.Menu(self.root)
        contact_menu=tk.Menu(menu,tearoff=0); contact_menu.add_command(label='Add',command=self.show_contact_form); contact_menu.add_command(label='Search',command=self.search_contacts); contact_menu.add_command(label='Exit',command=self.root.destroy)
        menu.add_cascade(label='Contact',menu=contact_menu); self.root.config(menu=menu)
        ttk.Label(self.root,text='Contacts Book',font=('Arial',22,'bold')).pack(pady=20)
        self.listbox=tk.Listbox(self.root,width=80,height=14); self.listbox.pack(padx=12,pady=8)
        ttk.Button(self.root,text='Add Contact',command=self.show_contact_form).pack(pady=5)
        self.refresh_contacts()
    def refresh_contacts(self):
        if hasattr(self,'listbox'):
            self.listbox.delete(0,tk.END)
            for c in self.controller.all_contacts(): self.listbox.insert(tk.END,f"{c['contact_id']} | {c['full_name']} | {c.get('email','')}")
    def search_contacts(self):
        term=tk.simpledialog.askstring('Search','Name to search:') if False else None
        from tkinter.simpledialog import askstring
        term=askstring('Search','Name to search:')
        if term is not None:
            matches=self.controller.search(term); messagebox.showinfo('Search', '\\n'.join(f"{c['contact_id']} - {c['full_name']}" for c in matches) or 'No matches.')
    def show_contact_form(self):
        win=tk.Toplevel(self.root); win.title('ADD CONTACT'); win.geometry('580x650')
        fields={}; rows=[('ID','contact_id'),('Full Name','full_name'),('E-mail','email'),('Cell Phone Number','cell_phone_number'),('Instagram','instagram'),('Facebook','facebook'),('Birth Date (dd/mm/yyyy)','birth_date')]
        for i,(label,key) in enumerate(rows):
            ttk.Label(win,text=label).grid(row=i,column=0,padx=8,pady=5,sticky='e')
            value=tk.StringVar(); fields[key]=value; ttk.Entry(win,textvariable=value,width=35).grid(row=i,column=1,padx=5,pady=5)
        fields['contact_id'].set('Auto')
        row=len(rows); known=tk.BooleanVar()
        ttk.Label(win,text='Known:').grid(row=row,column=0,sticky='e'); ttk.Checkbutton(win,text='Yes',variable=known).grid(row=row,column=1,sticky='w')
        row+=1; type_var=tk.StringVar(value=CONTACT_TYPES[0]); ttk.Label(win,text='Type:').grid(row=row,column=0,sticky='e'); ttk.Combobox(win,textvariable=type_var,values=CONTACT_TYPES,state='readonly').grid(row=row,column=1,sticky='w')
        row+=1; gender=tk.StringVar(value='M'); ttk.Label(win,text='Gender:').grid(row=row,column=0,sticky='e'); ttk.Combobox(win,textvariable=gender,values=['M','F'],state='readonly').grid(row=row,column=1,sticky='w')
        row+=1; ttk.Label(win,text='Hobbies:').grid(row=row,column=0,sticky='e'); hobbies=tk.Listbox(win,selectmode=tk.MULTIPLE,height=5); hobbies.grid(row=row,column=1,sticky='w'); [hobbies.insert(tk.END,h) for h in HOBBIES]
        row+=1; ttk.Label(win,text='Comments:').grid(row=row,column=0,sticky='e'); comments=tk.Text(win,width=34,height=4); comments.grid(row=row,column=1,pady=5)
        def save():
            data={k:v.get().strip() for k,v in fields.items() if k!='contact_id'}
            data.update(is_known=known.get(),contact_type=type_var.get(),gender=gender.get(),hobbies=[HOBBIES[i] for i in hobbies.curselection()],comments=comments.get('1.0',tk.END).strip())
            if not data['full_name']: messagebox.showwarning('Validation','Full Name is required.'); return
            self.controller.add_contact(data); self.refresh_contacts(); win.destroy(); messagebox.showinfo('Saved','Contact saved.')
        row+=1; ttk.Button(win,text='Save',command=save).grid(row=row,column=1,pady=8,sticky='w'); ttk.Button(win,text='Cancel',command=win.destroy).grid(row=row,column=1,pady=8,sticky='e')
    def run(self): self.root.mainloop()
if __name__=='__main__': ContactsBookApp().run()

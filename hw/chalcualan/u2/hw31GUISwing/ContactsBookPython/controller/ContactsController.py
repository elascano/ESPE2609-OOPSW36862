from model.Contact import Contact
class ContactsController:
    def __init__(self, repository):
        self.repository=repository; self.contacts=repository.load()
    def add_contact(self, data):
        data['contact_id']=max([c.get('contact_id',0) for c in self.contacts],default=0)+1
        contact=Contact(**data); self.contacts.append(contact.to_dict()); self.repository.save(self.contacts)
    def remove_contact(self, contact_id):
        self.contacts=[c for c in self.contacts if c.get('contact_id')!=contact_id]; self.repository.save(self.contacts)
    def search(self, term):
        return [c for c in self.contacts if term.lower() in c.get('full_name','').lower()]
    def all_contacts(self): return list(self.contacts)

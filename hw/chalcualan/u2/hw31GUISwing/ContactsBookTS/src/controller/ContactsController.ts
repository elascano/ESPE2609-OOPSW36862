import { Contact } from '../model/Contact.js';
import { ContactRepository } from '../model/ContactRepository.js';

export class ContactsController {
  private contacts: Contact[];

  constructor(private repository: ContactRepository) {
    this.contacts = repository.load();
  }

  all(): Contact[] {
    return [...this.contacts];
  }

  search(term: string): Contact[] {
    return this.contacts.filter(c =>
      c.fullName.toLowerCase().includes(term.toLowerCase())
    );
  }

  add(data: Omit<Contact, 'contactId'>): Contact {
    const contact = {
      ...data,
      contactId: Math.max(0, ...this.contacts.map(c => c.contactId)) + 1,
    };
    this.contacts.push(contact);
    this.repository.save(this.contacts);
    return contact;
  }

  remove(id: number): void {
    this.contacts = this.contacts.filter(c => c.contactId !== id);
    this.repository.save(this.contacts);
  }
}
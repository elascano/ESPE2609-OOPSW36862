/** Keeps the contacts in memory and shares them between the views.
 *  Author: Nacimba Mateo, Group5, @ESPE */
import { Contact } from "../model/Contact";

export class ContactController {
  private contacts: Contact[] = [];

  existsId(id: number): boolean {
    return this.contacts.some((c) => c.id === id);
  }

  add(contact: Contact): void {
    if (this.existsId(contact.id)) {
      throw new Error(`A contact with id ${contact.id} already exists.`);
    }
    this.contacts.push(contact);
  }

  removeById(id: number): boolean {
    const before = this.contacts.length;
    this.contacts = this.contacts.filter((c) => c.id !== id);
    return this.contacts.length < before;
  }

  getAll(): Contact[] {
    return [...this.contacts];
  }

  count(): number {
    return this.contacts.length;
  }
}

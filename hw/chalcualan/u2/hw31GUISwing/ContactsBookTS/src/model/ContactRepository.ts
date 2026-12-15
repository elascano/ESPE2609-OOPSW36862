import { Contact } from './Contact';
export class ContactRepository {
  load():Contact[] { try { return JSON.parse(localStorage.getItem('contacts')||'[]') as Contact[]; } catch { return []; } }
  save(contacts:Contact[]):void { localStorage.setItem('contacts',JSON.stringify(contacts)); }
}

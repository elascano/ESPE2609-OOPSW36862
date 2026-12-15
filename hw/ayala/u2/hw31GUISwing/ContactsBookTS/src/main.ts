import { ContactRepository } from './model/ContactRepository';
import { ContactsController } from './controller/ContactsController';
import { ContactsView } from './view/ContactsView';
new ContactsView(new ContactsController(new ContactRepository())).render();

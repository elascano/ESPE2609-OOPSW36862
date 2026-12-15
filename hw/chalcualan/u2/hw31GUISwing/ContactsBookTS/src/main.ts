import { ContactRepository } from './model/ContactRepository.js';
import { ContactsController } from './controller/ContactsController.js';
import { ContactsView } from './view/ContactsView.js';

new ContactsView(new ContactsController(new ContactRepository())).render();
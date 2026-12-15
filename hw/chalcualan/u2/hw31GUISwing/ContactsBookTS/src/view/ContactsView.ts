import { ContactsController } from '../controller/ContactsController.js';

const HOBBIES = [
  'Play the Guitar',
  'Watch movies',
  'Play Soccer',
  'Play Basketball',
  'Cooking',
  'Reading',
  'Running',
  'Swimming',
];
const TYPES = [
  'Friend',
  'Family',
  'Job Mate',
  'Team Mate',
  'High School',
  'Gym',
];

export class ContactsView {
  constructor(private controller: ContactsController) {}

  render(): void {
    this.splash();
  }

  private splash(): void {
    document.body.innerHTML = `
      <main class="panel splash">
        <h1>Dennis's Contact Book</h1>
        <p>OOP Java Developers</p>
        <p>(C) 2026 · Version 0.9.0</p>
        <button id="continue">Continue</button>
      </main>`;

    document.getElementById('continue')!.onclick = () => this.login();
  }

  private login(): void {
    document.body.innerHTML = `
      <main class="panel">
        <h2>LOGIN TO CONTACTS</h2>
        <label>User <input id="user"></label>
        <label>Password <input id="password" type="password"></label>
        <label>Type
          <select id="type">
            <option>Manager</option>
            <option>Friend</option>
          </select>
        </label>
        <button id="login">Login</button>
        <button id="cancel">Cancel</button>
      </main>`;

    document.getElementById('login')!.onclick = () => {
      const user = (document.getElementById('user') as HTMLInputElement).value;
      const password = (document.getElementById('password') as HTMLInputElement).value;
      if (user === 'dennis' && password === '1234') {
        this.main();
      } else {
        alert('Invalid username or password.');
      }
    };

    document.getElementById('cancel')!.onclick = () => this.splash();
  }

  private main(): void {
    document.body.innerHTML = `
      <header>
        <h1>Dennis's Contact Book</h1>
        <nav>
          <button id="add">Add</button>
          <button id="search">Search</button>
          <button id="exit">Exit</button>
        </nav>
      </header>
      <section class="panel">
        <input id="term" placeholder="Search contacts">
        <button id="find">Find</button>
        <button id="show">Show all</button>
        <table>
          <thead>
            <tr><th>ID</th><th>Name</th><th>Email</th><th>Phone</th><th></th></tr>
          </thead>
          <tbody id="rows"></tbody>
        </table>
      </section>`;

    document.getElementById('add')!.onclick = () => this.form();
    document.getElementById('search')!.onclick = () => {
      document.getElementById('term')!.focus();
    };
    document.getElementById('find')!.onclick = () =>
      this.refresh(
        this.controller.search(
          (document.getElementById('term') as HTMLInputElement).value
        )
      );
    document.getElementById('show')!.onclick = () =>
      this.refresh(this.controller.all());
    document.getElementById('exit')!.onclick = () => this.splash();
    this.refresh(this.controller.all());
  }

  private refresh(contacts = this.controller.all()): void {
    const rows = document.getElementById('rows');
    if (!rows) return;
    rows.innerHTML = contacts
      .map(
        (c) => `
      <tr>
        <td>${c.contactId}</td>
        <td>${this.escape(c.fullName)}</td>
        <td>${this.escape(c.email)}</td>
        <td>${this.escape(c.cellPhoneNumber)}</td>
        <td><button data-id="${c.contactId}">Remove</button></td>
      </tr>`
      )
      .join('');

    rows.querySelectorAll('button').forEach((b) =>
      b.addEventListener('click', () => {
        this.controller.remove(Number((b as HTMLButtonElement).dataset.id));
        this.refresh();
      })
    );
  }

  private form(): void {
    const dialog = document.createElement('dialog');
    dialog.innerHTML = `
      <h2>ADD CONTACT</h2>
      <form method="dialog">
        <div class="grid">
          ${[
            ['Full Name', 'fullName'],
            ['E-mail', 'email'],
            ['Cell Phone Number', 'cellPhoneNumber'],
            ['Instagram', 'instagram'],
            ['Facebook', 'facebook'],
            ['Birth Date (dd/mm/yyyy)', 'birthDate'],
          ]
            .map(
              ([label, id]) =>
                `<label>${label}<input id="${id}"></label>`
            )
            .join('')}
          <label>Known<input id="known" type="checkbox"></label>
          <label>Type<select id="contactType">${TYPES.map(
            (t) => `<option>${t}</option>`
          ).join('')}</select></label>
          <label>Gender<select id="gender"><option>M</option><option>F</option></select></label>
          <label>Hobbies<select id="hobbies" multiple>${HOBBIES.map(
            (h) => `<option>${h}</option>`
          ).join('')}</select></label>
          <label>Comments<textarea id="comments"></textarea></label>
        </div>
        <button id="save" type="button">Save</button>
        <button type="submit">Cancel</button>
      </form>`;

    document.body.append(dialog);
    dialog.showModal();

    dialog.querySelector('#save')!.addEventListener('click', () => {
      const val = (id: string) =>
        (dialog.querySelector('#' + id) as HTMLInputElement).value.trim();
      const hobbies = [
        ...(dialog.querySelector('#hobbies') as HTMLSelectElement).selectedOptions,
      ].map((o) => o.value);

      if (!val('fullName')) {
        alert('Full Name is required.');
        return;
      }

      this.controller.add({
        fullName: val('fullName'),
        email: val('email'),
        cellPhoneNumber: val('cellPhoneNumber'),
        instagram: val('instagram'),
        facebook: val('facebook'),
        birthDate: val('birthDate'),
        isKnown: (dialog.querySelector('#known') as HTMLInputElement).checked,
        contactType: val('contactType'),
        gender: val('gender'),
        hobbies,
        comments: val('comments'),
      });

      dialog.close();
      dialog.remove();
      this.refresh();
    });

    dialog.addEventListener('close', () => dialog.remove());
  }

  private escape(value: string): string {
    return value.replace(/[&<>"']/g, (c) =>
      ({
        '&': '&amp;',
        '<': '&lt;',
        '>': '&gt;',
        '"': '&quot;',
        "'": '&#39;',
      }[c]!)
    );
  }
}
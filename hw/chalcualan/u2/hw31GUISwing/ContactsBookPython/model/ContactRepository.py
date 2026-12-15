import json, os
class ContactRepository:
    def __init__(self, file_name='contacts.json'):
        self.file_name=file_name
    def load(self):
        if not os.path.exists(self.file_name): return []
        try:
            with open(self.file_name,encoding='utf-8') as file: return json.load(file)
        except (json.JSONDecodeError,OSError): return []
    def save(self, contacts):
        with open(self.file_name,'w',encoding='utf-8') as file:
            json.dump(contacts,file,indent=2,ensure_ascii=False)

// Tarek Stroebele Mn:23796565, Paul Lang Mn:2382364//
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class AuDOpenHashTable extends AuDHashTable {

    // Sichtbarkeit "package-private" (kein Modifier) laut UML
    LinkedList<Contact>[] table;

    public AuDOpenHashTable(int capacity) {
        super(capacity); // Setzt die Kapazitaet in der Oberklasse

        // Initialisierung des Arrays
        // Warnung bei generischen Arrays ist erwartet und wird ignoriert
        this.table = new LinkedList[capacity];

        // Initialisierung jedes Eintrags mit einer leeren Liste
        for (int i = 0; i < capacity; i++) {
            this.table[i] = new LinkedList<>();
        }
    }

    @Override
    public void insert(Contact c) {
        // Berechne Hash-Position basierend auf Email
        int index = hash(c.getEmail());

        // Kontakt hinten an die Liste anhaengen
        table[index].add(c);
    }

    @Override
    public void remove(Contact c) {
        int index = hash(c.getEmail());
        LinkedList<Contact> list = table[index];

        // Kontakt in der Liste suchen und entfernen
        // Da Contact keine equals-Methode hat, suchen wir ueber die Email (Key)
        // oder entfernen direkt das Objekt, wenn es exakt dieselbe Instanz ist.
        // Aufgabenstellung impliziert, dass die Email der Schluessel ist.
        boolean found = false;

        // Wir iterieren, um den Kontakt anhand der Email zu finden
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getEmail().equals(c.getEmail())) {
                list.remove(i);
                found = true;
                break;
            }
        }

        if (!found) {
            throw new NoSuchElementException("Contact not found.");
        }
    }

    @Override
    public Contact getContact(String email) {
        int index = hash(email);
        LinkedList<Contact> list = table[index];

        // Kontakt in der Liste suchen
        for (Contact c : list) {
            if (c.getEmail().equals(email)) {
                return c;
            }
        }

        // Nicht gefunden
        throw new NoSuchElementException("Contact with email " + email + " not found.");
    }
}
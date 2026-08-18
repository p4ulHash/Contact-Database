
import java.util.NoSuchElementException;

public class AuDClosedHashTable extends AuDHashTable {

    // Attribute gemaess UML und Text
    private Contact[] table;
    boolean[] deleted; // package-private
    int counter;       // package-private

    public AuDClosedHashTable(int capacity) {
        super(capacity);
        this.table = new Contact[capacity];
        this.deleted = new boolean[capacity];
        this.counter = 0;
        // deleted[] ist standardmaessig false in Java
    }

    public boolean isFull() {
        // Laufzeit O(1)
        return counter == capacity;
    }

    // Die ueberladene Hash-Methode fuer Sondierung
    protected int hash(String s, int i) {
        int primaryHash = hash(s);
        int result;

        // Formel aus Gleichung (2)
        if (i % 2 == 0) { // i ist geradzahlig
            // (hash(s) - floor(i/2) - 1) mod k
            // Math.floorMod = korrekte Modulo-Berechnung bei negativen Zahlen
            result = Math.floorMod(primaryHash - (i / 2) - 1, capacity);
        } else { // i ist ungeradzahlig
            // (hash(s) + floor(i/2)) mod k
            result = Math.floorMod(primaryHash + (i / 2), capacity);
        }
        return result;
    }

    @Override
    public void insert(Contact c) {
        // 1. Pruefen ob voll
        if (isFull()) {
            throw new UnsupportedOperationException("Hash table is full.");
        }

        int i = 0;
        while (true) {
            // Berechne Position fuer i-ten Versuch
            int idx = hash(c.getEmail(), i);

            // Freier Platz gefunden? (null oder als geloescht markiert)
            // Beim Einfuegen koennen wir 'deleted' Plaetze ueberschreiben
            if (table[idx] == null || deleted[idx]) {
                table[idx] = c;
                deleted[idx] = false; // "Resurrect" spot if it was deleted
                counter++;
                return;
            }

            // Kollision -> Sondieren fortsetzen
            i++;

            // Theoretischer Sicherheitsstopp (sollte dank isFull() nicht erreicht werden,
            // verhindert aber Endlosschleifen bei Logikfehlern)
            if (i > capacity * 2) throw new UnsupportedOperationException("Unable to insert.");
        }
    }

    // Hilfsmethode zum Finden des Index
    private int getIndexOf(String email) {
        int i = 0;

        // Abbruchkriterium: Wir sondieren maximal so oft, wie die Tabelle gross ist
        // (oder bis wir sicher sind, dass es nicht existiert)
        while (i < capacity) {
            int idx = hash(email, i);

            // Fall 1: Eintrag gefunden
            if (table[idx] != null && table[idx].getEmail().equals(email)) {
                // Wir muessen sicherstellen, dass er nicht geloescht wurde
                if (!deleted[idx]) {
                    return idx;
                }
            }

            // Fall 2: Eintrag ist leer (null) und war noch nie belegt (nicht deleted)
            // Dann kann der Kontakt hier und auch danach nicht sein
            if (table[idx] == null && !deleted[idx]) {
                throw new NoSuchElementException("Contact not found.");
            }

            // Fall 3: Eintrag belegt (Kollision) ODER deleted=true -> weitersuchen
            i++;
        }

        throw new NoSuchElementException("Contact not found after full probe.");
    }

    @Override
    public void remove(Contact c) {
        // Index finden
        // getIndexOf wirft NoSuchElementException, wenn nicht gefunden
        int idx = getIndexOf(c.getEmail());

        // Loeschen: auf null setzen, deleted markieren, counter verringern
        table[idx] = null;
        deleted[idx] = true;
        counter--;
    }

    @Override
    public Contact getContact(String email) {
        // Index finden und Kontakt zurueckgeben
        int idx = getIndexOf(email);
        return table[idx];
    }
}
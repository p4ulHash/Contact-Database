// Tarek Stroebele Mn:23796565, Paul Lang Mn:2382364//
public abstract class AuDHashTable {

    protected int capacity;

    public AuDHashTable(int capacity) {
        this.capacity = capacity;
    }

    abstract public void insert(Contact c);

    abstract public void remove(Contact c);

    abstract public Contact getContact(String email);

    // Implementierung der Hashfunktion
    protected int hash(String s) {
        int h = 0;
        // Horner-Schema zur Vermeidung von unnoetig grossen Zwischenergebnissen
        for (int i = 0; i < s.length(); i++) {
            // Berechnung: h * 31 + s[i]
            // nutzen Math.floorMod damit Ergebnis positiv bleibt
            h = Math.floorMod(h * 31 + s.charAt(i), capacity);
        }
        return h;
    }
}
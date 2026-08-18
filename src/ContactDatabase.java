// Tarek Stroebele Mn:23796565, Paul Lang Mn:2382364//
public class ContactDatabase {
    public static void main(String[] args) {
        System.out.println("=== Teste AuDOpenHashTable ===");
        testOpenHashing();

        System.out.println("\n=== Teste AuDClosedHashTable ===");
        testClosedHashing();
    }

    private static void testOpenHashing() {
        AuDOpenHashTable openTable = new AuDOpenHashTable(10);

        Contact c1 = new Contact("alice@example.com"); c1.setName("Alice");
        Contact c2 = new Contact("bob@example.com"); c2.setName("Bob");
        Contact c3 = new Contact("charlie@example.com"); c3.setName("Charlie");

        // Insert
        openTable.insert(c1);
        openTable.insert(c2);
        openTable.insert(c3);
        System.out.println("Eingefuegt: Alice, Bob, Charlie");

        // Get
        try {
            System.out.println("Gefunden: " + openTable.getContact("bob@example.com").toString());
        } catch (Exception e) {
            System.out.println("Fehler bei Suche: " + e.getMessage());
        }

        // Remove
        openTable.remove(c2);
        System.out.println("Bob entfernt.");

        // Check Remove
        try {
            openTable.getContact("bob@example.com");
            System.out.println("Fehler: Bob sollte geloescht sein!");
        } catch (java.util.NoSuchElementException e) {
            System.out.println("Korrekt: Bob nicht mehr gefunden.");
        }
    }

    private static void testClosedHashing() {
        // Kleine Kapazitaet, um Kollisionen zu provozieren
        AuDClosedHashTable closedTable = new AuDClosedHashTable(5);

        Contact c1 = new Contact("dave@fau.de");
        Contact c2 = new Contact("eve@fau.de");
        Contact c3 = new Contact("frank@fau.de");
        Contact c4 = new Contact("grace@fau.de");
        Contact c5 = new Contact("heidi@fau.de");
        Contact c6 = new Contact("ivan@fau.de"); // Sollte Ueberlauf verursachen

        try {
            closedTable.insert(c1);
            closedTable.insert(c2);
            closedTable.insert(c3);
            closedTable.insert(c4);
            closedTable.insert(c5);
            System.out.println("5 Kontakte eingefuegt. Tabelle voll: " + closedTable.isFull());

            // Test ueberlauf
            try {
                closedTable.insert(c6);
            } catch (UnsupportedOperationException e) {
                System.out.println("Korrekt: Einfuegen in volle Tabelle abgefangen.");
            }

            // Test Suche
            Contact found = closedTable.getContact("frank@fau.de");
            System.out.println("Gefunden: " + found.getEmail());

            // Test Loeschen und Wiedereinfuegen (Testet deleted-Flag Logik)
            closedTable.remove(c3); // Frank loeschen
            System.out.println("Frank geloescht.");

            try {
                closedTable.getContact("frank@fau.de");
            } catch (java.util.NoSuchElementException e) {
                System.out.println("Korrekt: Frank nicht gefunden.");
            }

            // Neuen Kontakt einfuegen (sollte geloeschten Platz nutzen koennen)
            closedTable.insert(c6);
            System.out.println("Ivan eingefuegt (auf Platz von Frank).");
            System.out.println("Ivan gefunden: " + closedTable.getContact("ivan@fau.de").getEmail());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
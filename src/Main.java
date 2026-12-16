import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Einfacher Test: genau zwei Objekte + eine Beziehung aus dem Diagramm.
 * Alle Klassen aus dem PNG liegen in src/ bereit.
 */
public class Main {

    public static void main(String[] args) {

        // Genau zwei Objekte für den Test
        Gegenstand schluessel = new Gegenstand(
                1, "Schlüsselbund", "Schlüssel", "silber", "keine", "gut"
        );

        Fundmeldung meldung = new Fundmeldung(
                100,
                "Drei Schlüssel an einem Ring",
                "S-Bahn Pasing",
                LocalDateTime.of(2026, 11, 17, 14, 30),
                schluessel
        );

        // Beziehung: Fundmeldung "beschreibt" Gegenstand
        System.out.println("--- Test mit 2 Objekten ---");
        System.out.println("Gegenstand: " + schluessel.getBeschreibung());
        System.out.println("Fundmeldung-ID: " + meldung.getFundmeldungId()
                + ", Status: " + meldung.getStatus());
        System.out.println("Beziehung: Meldung beschreibt -> "
                + meldung.getGegenstand().getBezeichnung());

        // Zwei Methodenaufrufe
        schluessel.kennzeichnen("Anhänger 'M.K.'");
        System.out.println("Nach kennzeichnen(): " + schluessel.getBeschreibung());

        boolean ok = meldung.veroeffentlichen();
        System.out.println("Nach veroeffentlichen(): " + ok
                + ", Status: " + meldung.getStatus());

        // Weitere Fundmeldungen mit je einem eigenen Gegenstand
        Gegenstand laptop = new Gegenstand(
                2, "Laptop", "Elektronik", "schwarz", "Aufkleber mit Stern", "gut"
        );
        Fundmeldung laptopMeldung = new Fundmeldung(
                102,
                "Schwarzer Laptop in einer grauen Hülle",
                "Hauptbahnhof, Gleis 7",
                LocalDateTime.of(2026, 12, 8, 9, 15),
                laptop
        );

        Gegenstand geldbeutel = new Gegenstand(
                3, "Geldbeutel", "Accessoire", "braun", "Gravur 'A.B.'", "gebraucht"
        );
        Fundmeldung geldbeutelMeldung = new Fundmeldung(
                103,
                "Brauner Geldbeutel mit Ausweisfach",
                "Stadtpark, Cafe am See",
                LocalDateTime.of(2026, 12, 8, 17, 40),
                geldbeutel
        );

        Gegenstand tasche = new Gegenstand(
                4, "Reisetasche", "Reisegepäck", "blau", "Rotes Gepäckband", "gut"
        );
        Fundmeldung tascheMeldung = new Fundmeldung(
                104,
                "Blaue Reisetasche mit roten Gepäckband",
                "Flughafenbus, Haltestelle Zentrum",
                LocalDateTime.of(2026, 12, 9, 8, 5),
                tasche
        );

        System.out.println("--- Weitere Fundmeldungen ---");
        System.out.println(laptopMeldung.getFundmeldungId() + ": "
                + laptopMeldung.getGegenstand().getBezeichnung()
                + " - " + laptopMeldung.getFundort());
        System.out.println(geldbeutelMeldung.getFundmeldungId() + ": "
                + geldbeutelMeldung.getGegenstand().getBezeichnung()
                + " - " + geldbeutelMeldung.getFundort());
        System.out.println(tascheMeldung.getFundmeldungId() + ": "
                + tascheMeldung.getGegenstand().getBezeichnung()
                + " - " + tascheMeldung.getFundort());

        List<Fundmeldung> alleFundmeldungen = new ArrayList<>();
        alleFundmeldungen.add(meldung);
        alleFundmeldungen.add(laptopMeldung);
        alleFundmeldungen.add(geldbeutelMeldung);
        alleFundmeldungen.add(tascheMeldung);

        System.out.println("--- Alle Fundmeldungen ---");
        for (Fundmeldung fundmeldung : alleFundmeldungen) {
            System.out.println(
                    "ID " + fundmeldung.getFundmeldungId()
                    + " | " + fundmeldung.getGegenstand().getBezeichnung()
                    + " | " + fundmeldung.getBeschreibung()
                    + " | Fundort: " + fundmeldung.getFundort()
                    + " | Status: " + fundmeldung.getStatus()
            );
        }

        // Randfall: derselbe Gegenstand darf nicht nochmal gemeldet werden
        System.out.println("--- Randfall ---");
        try {
            new Fundmeldung(101, "Doppelte Meldung", "Hauptbahnhof",
                    LocalDateTime.now(), schluessel);
        } catch (IllegalArgumentException e) {
            System.out.println("Erwarteter Fehler: " + e.getMessage());
        }
    }
}

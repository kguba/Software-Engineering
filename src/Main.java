import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Demo und Tests für den Anwendungsfall "Fundgegenstand reservieren und abholen"
 * (Übung 6, Aufgabe 2).
 * Main übernimmt die Rolle der Mobile App UI und nutzt nur die Schnittstelle IFundmeldung.
 * Alle Daten sind Demo-Daten im Speicher.
 */
public class Main {

    private static int bestanden = 0;
    private static int fehlgeschlagen = 0;

    public static void main(String[] args) {
        demoFundmeldungenAuflisten();
        testHauptablaufAbholungErfolgreich();
        testFehlerfallEigentumNichtNachgewiesen();
        testAlternativfallBereitsReserviert();

        System.out.println();
        System.out.println("=== Ergebnis: " + bestanden + " bestanden, "
                + fehlgeschlagen + " fehlgeschlagen ===");
        if (fehlgeschlagen > 0) {
            System.exit(1);
        }
    }

    /**
     * Demo aus dem Team-Stand (Commit "Update component diagram and demo output"):
     * mehrere Fundmeldungen mit je einem eigenen Gegenstand anlegen und auflisten.
     * Reine Ausgabe, keine Prüfung.
     */
    private static void demoFundmeldungenAuflisten() {
        System.out.println("--- Demo: Fundmeldungen auflisten ---");
        Gegenstand schluessel = new Gegenstand(
                1, "Schlüsselbund", "Schlüssel", "silber", "Anhänger 'M.K.'", "gut"
        );
        Fundmeldung meldung = new Fundmeldung(
                100,
                "Drei Schlüssel an einem Ring",
                "S-Bahn Pasing",
                LocalDateTime.of(2026, 11, 17, 14, 30),
                schluessel
        );
        meldung.veroeffentlichen();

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

        List<Fundmeldung> alleFundmeldungen = new ArrayList<>();
        alleFundmeldungen.add(meldung);
        alleFundmeldungen.add(laptopMeldung);
        alleFundmeldungen.add(geldbeutelMeldung);
        alleFundmeldungen.add(tascheMeldung);

        for (Fundmeldung fundmeldung : alleFundmeldungen) {
            System.out.println(
                    "ID " + fundmeldung.getFundmeldungId()
                    + " | " + fundmeldung.getGegenstand().getBezeichnung()
                    + " | " + fundmeldung.getBeschreibung()
                    + " | Fundort: " + fundmeldung.getFundort()
                    + " | Status: " + fundmeldung.getStatus()
            );
        }
        System.out.println();
    }

    /**
     * Test 1 – Hauptablauf.
     * Ausgangslage: Schlüsselbund ist veröffentlicht und in der Polizeistation Pasing eingelagert.
     * Eingabe: Steffen reserviert, legt Ausweis vor und nennt den Anhänger "M.K.".
     * Soll: Reservierung ok, Ergebnis ABGEHOLT, Status ARCHIVIERT,
     *       Gegenstand nicht mehr in der Station, 1 Benachrichtigung.
     */
    private static void testHauptablaufAbholungErfolgreich() {
        System.out.println("--- Test 1: Hauptablauf - Abholung erfolgreich ---");
        KonsolenBenachrichtigung dienst = new KonsolenBenachrichtigung();
        IFundmeldung meldewesen = new Fundverwaltung(dienst);

        Fundstation pasing = new Fundstation(1, "Polizeistation Pasing", "Polizeidienststelle",
                "Landsberger Str. 1", "Asservatenkammer", "Mo-Fr 8-18 Uhr");
        Operator franz = new Operator(1, "Franz", "Hauptkommissar", pasing);
        Sucher steffen = new Sucher(1, "Steffen", "Muster", "0151 111111",
                "steffen@example.org", true);

        Gegenstand schluessel = new Gegenstand(1, "Schlüsselbund", "Schlüssel",
                "silber", "Anhänger M.K.", "gut");
        Fundmeldung meldung = franz.fundmeldungErfassen("Drei Schlüssel an einem Ring",
                "S3 Richtung Pasing", LocalDateTime.of(2026, 11, 17, 7, 45), schluessel);
        franz.fundgegenstandAnnehmen(schluessel, meldung);
        meldung.veroeffentlichen();
        meldewesen.fundmeldungAufnehmen(meldung);

        boolean reserviert = meldewesen.fundReservieren(meldung, steffen);
        pruefe("Reservierung gelingt", true, reserviert);
        pruefe("Status nach Reservierung", MeldungStatus.RESERVIERT, meldung.getStatus());

        AbholErgebnis ergebnis = meldewesen.gegenstandAbholen(meldung, steffen, franz,
                "L01X00T47", "Silberner Ring mit Anhänger M.K.");
        pruefe("Abholergebnis", AbholErgebnis.ABGEHOLT, ergebnis);
        pruefe("Status nach Abholung", MeldungStatus.ARCHIVIERT, meldung.getStatus());
        pruefe("Gegenstand nicht mehr in Station", false, pasing.verwahrt(schluessel));
        pruefe("Gegenstand ohne Fundstation", null, schluessel.getFundstation());
        pruefe("Anzahl Benachrichtigungen", 1, dienst.getGesendeteNachrichten().size());
    }

    /**
     * Test 2 – Fehlerfall.
     * Ausgangslage: Geldbeutel ist veröffentlicht, eingelagert und von Peter reserviert.
     * Eingabe: Peter legt Ausweis vor, macht aber keine Eigentumsangaben (leer).
     * Soll: Ergebnis ABGELEHNT_NACHWEIS_FEHLT, Status wieder VEROEFFENTLICHT,
     *       keine Reservierung mehr, Gegenstand bleibt in der Station.
     */
    private static void testFehlerfallEigentumNichtNachgewiesen() {
        System.out.println("--- Test 2: Fehlerfall - Eigentum nicht nachgewiesen ---");
        KonsolenBenachrichtigung dienst = new KonsolenBenachrichtigung();
        IFundmeldung meldewesen = new Fundverwaltung(dienst);

        Fundstation pasing = new Fundstation(1, "Polizeistation Pasing", "Polizeidienststelle",
                "Landsberger Str. 1", "Asservatenkammer", "Mo-Fr 8-18 Uhr");
        Operator franz = new Operator(1, "Franz", "Hauptkommissar", pasing);
        Sucher peter = new Sucher(2, "Peter", "Beispiel", "0151 222222",
                "peter@example.org", true);

        Gegenstand geldbeutel = new Gegenstand(2, "Geldbeutel", "Portemonnaie",
                "braun", "keine", "gebraucht");
        Fundmeldung meldung = franz.fundmeldungErfassen("Brauner Lederbeutel",
                "Stachus", LocalDateTime.of(2026, 11, 18, 12, 0), geldbeutel);
        franz.fundgegenstandAnnehmen(geldbeutel, meldung);
        meldung.veroeffentlichen();
        meldewesen.fundmeldungAufnehmen(meldung);
        meldewesen.fundReservieren(meldung, peter);

        AbholErgebnis ergebnis = meldewesen.gegenstandAbholen(meldung, peter, franz,
                "L02Y00T11", "");
        pruefe("Abholergebnis", AbholErgebnis.ABGELEHNT_NACHWEIS_FEHLT, ergebnis);
        pruefe("Status nach Ablehnung", MeldungStatus.VEROEFFENTLICHT, meldung.getStatus());
        pruefe("Keine Reservierung mehr", null, meldung.getReserviertVon());
        pruefe("Gegenstand bleibt in Station", true, pasing.verwahrt(geldbeutel));
        pruefe("Peter hat keine Reservierung mehr", 0, peter.getReservierteFundmeldungen().size());
    }

    /**
     * Test 3 – Alternativfall.
     * Ausgangslage: Handy ist veröffentlicht und bereits von Steffen reserviert.
     * Eingabe: Peter versucht zu reservieren und danach abzuholen.
     * Soll: Reservierung abgelehnt, Abholung ABGELEHNT_NICHT_RESERVIERT,
     *       Reservierung von Steffen bleibt bestehen.
     */
    private static void testAlternativfallBereitsReserviert() {
        System.out.println("--- Test 3: Alternativfall - bereits reserviert ---");
        KonsolenBenachrichtigung dienst = new KonsolenBenachrichtigung();
        IFundmeldung meldewesen = new Fundverwaltung(dienst);

        Fundstation laim = new Fundstation(2, "Bürgerbüro Laim", "öffentlicher Sachbearbeiter",
                "Fürstenrieder Str. 2", "Lager", "Mo-Do 8-16 Uhr");
        Operator sibille = new Operator(2, "Sibille", "Sachbearbeiterin", laim);
        Sucher steffen = new Sucher(1, "Steffen", "Muster", "0151 111111",
                "steffen@example.org", true);
        Sucher peter = new Sucher(2, "Peter", "Beispiel", "0151 222222",
                "peter@example.org", true);

        Gegenstand handy = new Gegenstand(3, "Smartphone", "Elektronik",
                "schwarz", "Sprung im Display", "beschädigt");
        Fundmeldung meldung = sibille.fundmeldungErfassen("Schwarzes Smartphone",
                "Laimer Platz", LocalDateTime.of(2026, 11, 19, 18, 30), handy);
        sibille.fundgegenstandAnnehmen(handy, meldung);
        meldung.veroeffentlichen();
        meldewesen.fundmeldungAufnehmen(meldung);
        meldewesen.fundReservieren(meldung, steffen);

        boolean zweiteReservierung = meldewesen.fundReservieren(meldung, peter);
        pruefe("Zweite Reservierung abgelehnt", false, zweiteReservierung);

        AbholErgebnis ergebnis = meldewesen.gegenstandAbholen(meldung, peter, sibille,
                "L03Z00T22", "Sprung im Display");
        pruefe("Abholergebnis", AbholErgebnis.ABGELEHNT_NICHT_RESERVIERT, ergebnis);
        pruefe("Reservierung bleibt bei Steffen", steffen, meldung.getReserviertVon());
        pruefe("Status bleibt RESERVIERT", MeldungStatus.RESERVIERT, meldung.getStatus());
    }

    private static void pruefe(String beschreibung, Object erwartet, Object tatsaechlich) {
        boolean ok = (erwartet == null) ? tatsaechlich == null : erwartet.equals(tatsaechlich);
        if (ok) {
            bestanden++;
        } else {
            fehlgeschlagen++;
        }
        System.out.println((ok ? "  [OK]     " : "  [FEHLER] ") + beschreibung
                + " - erwartet: " + erwartet + ", ist: " + tatsaechlich);
    }
}

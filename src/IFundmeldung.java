/**
 * Komponentenschnittstelle "IFundmeldung" aus dem Komponentendiagramm (Übung 5).
 * Bereitgestellt von: Meldewesen (Fundverwaltung).
 * Benötigt von: Mobile App UI (hier: Main).
 * Umfang auf den Ausschnitt "Fundgegenstand reservieren und abholen" beschränkt.
 */
public interface IFundmeldung {

    void fundmeldungAufnehmen(Fundmeldung fundmeldung);

    boolean fundReservieren(Fundmeldung fundmeldung, Sucher sucher);

    AbholErgebnis gegenstandAbholen(Fundmeldung fundmeldung, Sucher sucher, Operator operator,
                                    String ausweisnummer, String eigentumsangaben);
}

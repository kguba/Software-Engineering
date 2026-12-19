/**
 * Ergebnis des Anwendungsfalls "Gegenstand abholen".
 */
public enum AbholErgebnis {
    /** Identität und Eigentum nachgewiesen, Gegenstand übergeben, Vorgang archiviert. */
    ABGEHOLT,
    /** Identität oder Eigentum nicht nachgewiesen, Reservierung aufgehoben. */
    ABGELEHNT_NACHWEIS_FEHLT,
    /** Die Fundmeldung ist nicht für diesen Sucher reserviert. */
    ABGELEHNT_NICHT_RESERVIERT
}

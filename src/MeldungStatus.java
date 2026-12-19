/**
 * Zulässige Status einer Meldung.
 * Technische Verbesserung: ersetzt die bisherigen freien Status-Texte (String),
 * damit Tippfehler wie "RESERVIRT" vom Compiler erkannt werden.
 * Die Werte entsprechen den bisher im Code verwendeten Texten,
 * ergänzt um ABGEHOLT für den Anwendungsfall "Gegenstand abholen".
 */
public enum MeldungStatus {
    ERSTELLT,
    VEROEFFENTLICHT,
    ABGEGEBEN,
    RESERVIERT,
    ABGEHOLT,
    ABGEGLICHEN,
    ARCHIVIERT,
    GELOESCHT
}

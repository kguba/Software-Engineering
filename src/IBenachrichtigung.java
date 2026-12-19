/**
 * Komponentenschnittstelle "IBenachrichtigung" aus dem Komponentendiagramm (Übung 5).
 * Bereitgestellt von: Benachrichtigungsdienst «external».
 * Benötigt von: Meldewesen.
 */
public interface IBenachrichtigung {

    void nachrichtSenden(String empfaenger, String text);
}

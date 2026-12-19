/**
 * Abstrakte Superklasse aus dem Klassendiagramm (Übung 5)
 * für die App-Nutzer Finder und Sucher. Operator erbt bewusst nicht.
 * Komponente: Benutzerverwaltung.
 */
public abstract class Benutzer {

    private final int benutzerId;
    private String telefonnummer;

    protected Benutzer(int benutzerId, String telefonnummer) {
        this.benutzerId = benutzerId;
        this.telefonnummer = telefonnummer;
    }

    // SIMULATION: kein Verifizierungscode, Registrierung gilt mit Telefonnummer als erfolgreich
    public boolean registrieren() {
        return telefonnummer != null && !telefonnummer.isBlank();
    }

    protected void setTelefonnummer(String telefonnummer) {
        this.telefonnummer = telefonnummer;
    }

    public int getBenutzerId() {
        return benutzerId;
    }

    public String getTelefonnummer() {
        return telefonnummer;
    }
}

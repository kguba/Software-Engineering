import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Sucher (Verlierer) aus dem Klassendiagramm.
 * Vererbung: Sucher ist ein Benutzer; realisiert Authentifizierbar.
 * Beziehungen: "erstellt" Verlustmeldung, "reserviert" Fundmeldung.
 * Komponente: Benutzerverwaltung.
 */
public class Sucher extends Benutzer implements Authentifizierbar {

    private String vorname;
    private String nachname;
    private String email;
    private boolean ausweisVerifiziert;

    private final List<Verlustmeldung> verlustmeldungen = new ArrayList<>();
    private final List<Fundmeldung> reservierteFundmeldungen = new ArrayList<>();

    public Sucher(int sucherId, String vorname, String nachname,
                  String telefonnummer, String email, boolean ausweisVerifiziert) {
        super(sucherId, telefonnummer);
        this.vorname = vorname;
        this.nachname = nachname;
        this.email = email;
        this.ausweisVerifiziert = ausweisVerifiziert;
    }

    // SIMULATION: Anmeldung gilt als erfolgreich, wenn die E-Mail übereinstimmt
    @Override
    public boolean anmelden(String kennung, String geheimnis) {
        return email != null && email.equals(kennung);
    }

    public Verlustmeldung verlustmeldungErstellen(String gegenstandsart, String beschreibung,
                                                  String verlustort, LocalDateTime verlustzeit) {
        Verlustmeldung meldung = new Verlustmeldung(
                verlustmeldungen.size() + 1,
                gegenstandsart,
                beschreibung,
                verlustort,
                verlustzeit,
                this
        );
        verlustmeldungen.add(meldung);
        return meldung;
    }

    // OFFEN: Suche läuft in diesem Ausschnitt nicht über den Sucher (siehe Protokoll)
    public List<Fundmeldung> fundmeldungenDurchsuchen(String suchbegriff, String ort) {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    public boolean fundReservieren(Fundmeldung fundmeldung) {
        if (fundmeldung == null) {
            return false;
        }
        boolean ok = fundmeldung.reservieren(this);
        if (ok) {
            reservierteFundmeldungen.add(fundmeldung);
        }
        return ok;
    }

    // Wird von Fundmeldung aufgerufen, wenn eine Reservierung aufgehoben wird
    void reservierungEntfernen(Fundmeldung fundmeldung) {
        reservierteFundmeldungen.remove(fundmeldung);
    }

    // Demo: Kontakt funktioniert nur bei freigegebenem Kontakt
    public boolean finderKontaktieren(Fundmeldung fundmeldung, String nachricht) {
        return fundmeldung.isKontaktfreigabe();
    }

    public int getSucherId() {
        return getBenutzerId();
    }

    public String getVorname() {
        return vorname;
    }

    public String getNachname() {
        return nachname;
    }

    public String getName() {
        return vorname + " " + nachname;
    }

    public String getEmail() {
        return email;
    }

    public boolean isAusweisVerifiziert() {
        return ausweisVerifiziert;
    }

    public List<Verlustmeldung> getVerlustmeldungen() {
        return Collections.unmodifiableList(verlustmeldungen);
    }

    public List<Fundmeldung> getReservierteFundmeldungen() {
        return Collections.unmodifiableList(reservierteFundmeldungen);
    }

    @Override
    public String toString() {
        return "Sucher " + getName();
    }
}

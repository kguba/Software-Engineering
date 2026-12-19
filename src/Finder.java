import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Finder aus dem Klassendiagramm.
 * Vererbung: Finder ist ein Benutzer; realisiert Authentifizierbar.
 * Beziehung: Finder "erstellt" 0..* Fundmeldung.
 * Komponente: Benutzerverwaltung.
 */
public class Finder extends Benutzer implements Authentifizierbar {

    private final boolean anonym;

    // Assoziation "erstellt"
    private final List<Fundmeldung> fundmeldungen = new ArrayList<>();

    public Finder(int finderId, String telefonnummer, boolean anonym) {
        super(finderId, telefonnummer);
        this.anonym = anonym;
    }

    // SIMULATION: Anmeldung gilt als erfolgreich, wenn die Telefonnummer übereinstimmt
    @Override
    public boolean anmelden(String kennung, String geheimnis) {
        return getTelefonnummer() != null && getTelefonnummer().equals(kennung);
    }

    public Fundmeldung fundmeldungErstellen(String beschreibung, String fundort,
                                            LocalDateTime fundzeit, Gegenstand gegenstand) {
        Fundmeldung meldung = new Fundmeldung(
                fundmeldungen.size() + 1,
                beschreibung,
                fundort,
                fundzeit,
                gegenstand
        );
        meldung.setFinder(this);
        fundmeldungen.add(meldung);
        return meldung;
    }

    // OFFEN: Suche nach Abgabeorten (F030) ist nicht Teil dieses Ausschnitts
    public List<Fundstation> abgabeorteAnzeigen(String standort) {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    // Demo: Gegenstand wird in der Station eingelagert
    public void fundmeldungAbgeben(Fundmeldung fundmeldung, IStation station) {
        station.gegenstandEinlagern(fundmeldung.getGegenstand());
    }

    public int getFinderId() {
        return getBenutzerId();
    }

    public boolean isAnonym() {
        return anonym;
    }

    public List<Fundmeldung> getFundmeldungen() {
        return Collections.unmodifiableList(fundmeldungen);
    }
}

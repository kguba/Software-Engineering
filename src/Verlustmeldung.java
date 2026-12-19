import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Verlustmeldung aus dem Klassendiagramm.
 * Vererbung: Verlustmeldung ist eine Meldung; realisiert Archivierbar.
 * Beziehungen: gehört zu 1 Sucher, "passt zu" 0..* Fundmeldung.
 * Komponente: Meldewesen.
 */
public class Verlustmeldung extends Meldung implements Archivierbar {

    private String gegenstandsart;
    private String verlustort;
    private LocalDateTime verlustzeit;

    private final Sucher sucher;
    private final List<Fundmeldung> passendeFundmeldungen = new ArrayList<>();

    public Verlustmeldung(int verlustmeldungId, String gegenstandsart, String beschreibung,
                          String verlustort, LocalDateTime verlustzeit, Sucher sucher) {
        super(verlustmeldungId, beschreibung);
        if (sucher == null) {
            throw new IllegalArgumentException("Eine Verlustmeldung braucht genau einen Sucher.");
        }
        this.gegenstandsart = gegenstandsart;
        this.verlustort = verlustort;
        this.verlustzeit = verlustzeit;
        this.sucher = sucher;
    }

    // Klassendiagramm Übung 5: bearbeiten(beschreibung, verlustort); Beschreibung bleibt hier unveränderlich
    public void bearbeiten(String verlustort, LocalDateTime verlustzeit) {
        this.verlustort = verlustort;
        this.verlustzeit = verlustzeit;
    }

    // OFFEN: Treffersuche über alle Fundmeldungen ist nicht Teil dieses Ausschnitts
    public List<Fundmeldung> trefferSuchen() {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    // Demo: speichert die Zuordnung "passt zu" (Assoziationsklasse Abgleich zurückgestellt)
    public boolean mitFundAbgleichen(Fundmeldung fundmeldung) {
        if (fundmeldung == null) {
            return false;
        }
        if (!passendeFundmeldungen.contains(fundmeldung)) {
            passendeFundmeldungen.add(fundmeldung);
            fundmeldung.passendeVerlustmeldungHinzufuegen(this);
        }
        statusAendern(MeldungStatus.ABGEGLICHEN);
        return true;
    }

    @Override
    public void archivieren() {
        statusAendern(MeldungStatus.ARCHIVIERT);
    }

    @Override
    public void loeschen() {
        statusAendern(MeldungStatus.GELOESCHT);
    }

    public int getVerlustmeldungId() {
        return getMeldungId();
    }

    public String getGegenstandsart() {
        return gegenstandsart;
    }

    public String getVerlustort() {
        return verlustort;
    }

    public LocalDateTime getVerlustzeit() {
        return verlustzeit;
    }

    public Sucher getSucher() {
        return sucher;
    }

    public List<Fundmeldung> getPassendeFundmeldungen() {
        return Collections.unmodifiableList(passendeFundmeldungen);
    }
}

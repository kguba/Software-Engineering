import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Fundmeldung aus dem Klassendiagramm.
 * Vererbung: Fundmeldung ist eine Meldung; realisiert Archivierbar.
 * Komposition: "beschreibt" genau 1 Gegenstand.
 * Komponente: Meldewesen.
 */
public final class Fundmeldung extends Meldung implements Archivierbar {

    private final String fundort;
    private final LocalDateTime fundzeit;
    private boolean kontaktfreigabe;
    private final LocalDateTime erstelltAm;

    // Assoziationen aus dem Diagramm
    private final Gegenstand gegenstand;           // beschreibt (1, Komposition)
    private Finder finder;                         // erstellt von (0..1)
    private Operator operator;                     // erfasst / bearbeitet von (0..1)
    private Sucher reserviertVon;                  // reserviert (0..1)
    private final List<Verlustmeldung> passendeVerlustmeldungen = new ArrayList<>(); // passt zu (0..*)

    public Fundmeldung(int fundmeldungId, String beschreibung, String fundort,
                       LocalDateTime fundzeit, Gegenstand gegenstand) {
        super(fundmeldungId, beschreibung);
        if (gegenstand == null) {
            throw new IllegalArgumentException("Eine Fundmeldung braucht genau einen Gegenstand.");
        }
        if (gegenstand.getFundmeldung() != null) {
            throw new IllegalArgumentException("Der Gegenstand ist bereits einer Fundmeldung zugeordnet.");
        }
        this.fundort = fundort;
        this.fundzeit = fundzeit;
        this.kontaktfreigabe = false;
        this.erstelltAm = LocalDateTime.now();
        this.gegenstand = gegenstand;
        gegenstand.setFundmeldung(this);
    }

    // Demo: setzt nur den Status
    public boolean veroeffentlichen() {
        statusAendern(MeldungStatus.VEROEFFENTLICHT);
        return true;
    }

    public void setKontaktfreigabe(boolean freigabe) {
        this.kontaktfreigabe = freigabe;
    }

    /**
     * Reservierung durch einen Sucher.
     * Regel (bisher): nur, wenn noch niemand reserviert hat.
     * Regel (neu, aus dem Zustandsdiagramm Übung 3 abgeleitet, vom Team zu bestätigen):
     * nur veröffentlichte Fundmeldungen können reserviert werden.
     */
    public boolean reservieren(Sucher sucher) {
        if (sucher == null || reserviertVon != null) {
            return false;
        }
        if (getStatus() != MeldungStatus.VEROEFFENTLICHT) {
            return false;
        }
        this.reserviertVon = sucher;
        statusAendern(MeldungStatus.RESERVIERT);
        return true;
    }

    /**
     * Fehlerfall der Abholung: Reservierung wird aufgehoben,
     * die Fundmeldung ist wieder veröffentlicht.
     */
    void reservierungAufheben() {
        if (reserviertVon != null) {
            reserviertVon.reservierungEntfernen(this);
            reserviertVon = null;
        }
        statusAendern(MeldungStatus.VEROEFFENTLICHT);
    }

    void abgabeRegistrieren() {
        statusAendern(MeldungStatus.ABGEGEBEN);
    }

    void alsAbgeholtMarkieren() {
        statusAendern(MeldungStatus.ABGEHOLT);
    }

    @Override
    public void archivieren() {
        statusAendern(MeldungStatus.ARCHIVIERT);
    }

    @Override
    public void loeschen() {
        statusAendern(MeldungStatus.GELOESCHT);
    }

    // OFFEN: Ablauffrist ist im Modell nicht festgelegt
    public boolean istAbgelaufen() {
        throw new UnsupportedOperationException("Noch nicht umgesetzt");
    }

    public boolean istReserviertVon(Sucher sucher) {
        return reserviertVon != null && reserviertVon == sucher;
    }

    void setFinder(Finder finder) {
        this.finder = finder;
    }

    void setOperator(Operator operator) {
        this.operator = operator;
    }

    void passendeVerlustmeldungHinzufuegen(Verlustmeldung verlustmeldung) {
        if (!passendeVerlustmeldungen.contains(verlustmeldung)) {
            passendeVerlustmeldungen.add(verlustmeldung);
        }
    }

    public int getFundmeldungId() {
        return getMeldungId();
    }

    public String getFundort() {
        return fundort;
    }

    public LocalDateTime getFundzeit() {
        return fundzeit;
    }

    public boolean isKontaktfreigabe() {
        return kontaktfreigabe;
    }

    public LocalDateTime getErstelltAm() {
        return erstelltAm;
    }

    public Gegenstand getGegenstand() {
        return gegenstand;
    }

    public Finder getFinder() {
        return finder;
    }

    public Operator getOperator() {
        return operator;
    }

    public Sucher getReserviertVon() {
        return reserviertVon;
    }

    public List<Verlustmeldung> getPassendeVerlustmeldungen() {
        return Collections.unmodifiableList(passendeVerlustmeldungen);
    }
}

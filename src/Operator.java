import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Operator aus dem Klassendiagramm.
 * Realisiert Authentifizierbar, erbt bewusst nicht von Benutzer (Review R1, Übung 5).
 * Beziehungen: "erfasst / bearbeitet" Fundmeldung, "arbeitet in" 1 Fundstation.
 * Komponente: Benutzerverwaltung.
 */
public class Operator implements Authentifizierbar {

    private final int operatorId;
    private final String name;
    private final String dienstgrad;

    private final Fundstation fundstation;
    private final List<Fundmeldung> bearbeiteteFundmeldungen = new ArrayList<>();

    public Operator(int operatorId, String name, String dienstgrad, Fundstation fundstation) {
        if (fundstation == null) {
            throw new IllegalArgumentException("Ein Operator arbeitet in genau einer Fundstation.");
        }
        this.operatorId = operatorId;
        this.name = name;
        this.dienstgrad = dienstgrad;
        this.fundstation = fundstation;
    }

    // SIMULATION: Anmeldung gilt als erfolgreich, wenn der Name übereinstimmt
    @Override
    public boolean anmelden(String kennung, String geheimnis) {
        return name != null && name.equals(kennung);
    }

    public Fundmeldung fundmeldungErfassen(String beschreibung, String fundort,
                                           LocalDateTime fundzeit, Gegenstand gegenstand) {
        Fundmeldung meldung = new Fundmeldung(
                bearbeiteteFundmeldungen.size() + 1,
                beschreibung,
                fundort,
                fundzeit,
                gegenstand
        );
        meldung.setOperator(this);
        bearbeiteteFundmeldungen.add(meldung);
        return meldung;
    }

    // Demo: Gegenstand wird an der eigenen Station eingelagert
    public void fundgegenstandAnnehmen(Gegenstand gegenstand, Fundmeldung fundmeldung) {
        fundstation.gegenstandEinlagern(gegenstand);
        fundmeldung.abgabeRegistrieren();
    }

    // SIMULATION (Regel unverändert aus Übung 4): Ausweisnummer muss angegeben sein
    public boolean identitaetPruefen(Sucher sucher, String ausweisnummer) {
        return sucher != null && ausweisnummer != null && !ausweisnummer.isBlank();
    }

    // SIMULATION (Regel unverändert aus Übung 4): Eigentumsangaben dürfen nicht leer sein
    public boolean eigentumPruefen(Fundmeldung fundmeldung, String angaben) {
        return fundmeldung != null && angaben != null && !angaben.isBlank();
    }

    /**
     * Übergabe an den Sucher: Gegenstand wird aus der Station ausgelagert,
     * die Fundmeldung wird als abgeholt markiert.
     * Änderung: archiviert nicht mehr selbst, das übernimmt vorgangArchivieren().
     */
    public void gegenstandAusgeben(Fundmeldung fundmeldung, Sucher sucher) {
        Gegenstand gegenstand = fundmeldung.getGegenstand();
        if (!fundstation.verwahrt(gegenstand)) {
            throw new IllegalStateException("Gegenstand liegt nicht in der Station des Operators.");
        }
        fundstation.gegenstandAuslagern(gegenstand);
        fundmeldung.alsAbgeholtMarkieren();
    }

    public void vorgangArchivieren(Fundmeldung fundmeldung) {
        fundmeldung.archivieren();
    }

    public int getOperatorId() {
        return operatorId;
    }

    public String getName() {
        return name;
    }

    public String getDienstgrad() {
        return dienstgrad;
    }

    public Fundstation getFundstation() {
        return fundstation;
    }

    public List<Fundmeldung> getBearbeiteteFundmeldungen() {
        return Collections.unmodifiableList(bearbeiteteFundmeldungen);
    }
}

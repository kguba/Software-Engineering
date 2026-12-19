import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Teilkomponente "Fundverwaltung" der Komponente Meldewesen.
 * Stellt IFundmeldung bereit und benötigt IBenachrichtigung.
 * Steuert den Anwendungsfall "Fundgegenstand reservieren und abholen"
 * (inkl. "Eigentum und Identität nachweisen").
 * Daten liegen nur im Speicher (keine Persistenz-Komponente).
 */
public class Fundverwaltung implements IFundmeldung {

    private final List<Fundmeldung> fundmeldungen = new ArrayList<>();
    private final IBenachrichtigung benachrichtigung;

    public Fundverwaltung(IBenachrichtigung benachrichtigung) {
        if (benachrichtigung == null) {
            throw new IllegalArgumentException("Benachrichtigungsdienst fehlt.");
        }
        this.benachrichtigung = benachrichtigung;
    }

    @Override
    public void fundmeldungAufnehmen(Fundmeldung fundmeldung) {
        if (fundmeldung != null && !fundmeldungen.contains(fundmeldung)) {
            fundmeldungen.add(fundmeldung);
        }
    }

    @Override
    public boolean fundReservieren(Fundmeldung fundmeldung, Sucher sucher) {
        if (fundmeldung == null || sucher == null || !fundmeldungen.contains(fundmeldung)) {
            return false;
        }
        boolean ok = sucher.fundReservieren(fundmeldung);
        if (ok) {
            Fundstation station = fundmeldung.getGegenstand().getFundstation();
            String ort = station != null ? station.getName() : "noch keiner Fundstation";
            benachrichtigung.nachrichtSenden(sucher.getName(),
                    "Reservierung bestätigt: " + fundmeldung.getGegenstand().getBezeichnung()
                            + " liegt bei " + ort + ". Bitte Ausweis mitbringen.");
        }
        return ok;
    }

    @Override
    public AbholErgebnis gegenstandAbholen(Fundmeldung fundmeldung, Sucher sucher, Operator operator,
                                           String ausweisnummer, String eigentumsangaben) {
        if (fundmeldung == null || operator == null || !fundmeldung.istReserviertVon(sucher)) {
            return AbholErgebnis.ABGELEHNT_NICHT_RESERVIERT;
        }

        boolean identitaetOk = operator.identitaetPruefen(sucher, ausweisnummer);
        boolean eigentumOk = operator.eigentumPruefen(fundmeldung, eigentumsangaben);

        if (!identitaetOk || !eigentumOk) {
            // Fehlerfall: Reservierung aufheben, Gegenstand bleibt in der Station
            fundmeldung.reservierungAufheben();
            benachrichtigung.nachrichtSenden(sucher.getName(),
                    "Abholung abgelehnt: Identität oder Eigentum nicht nachgewiesen.");
            return AbholErgebnis.ABGELEHNT_NACHWEIS_FEHLT;
        }

        // Hauptablauf: übergeben und Vorgang abschließen
        operator.gegenstandAusgeben(fundmeldung, sucher);
        operator.vorgangArchivieren(fundmeldung);
        sucher.reservierungEntfernen(fundmeldung);
        return AbholErgebnis.ABGEHOLT;
    }

    public List<Fundmeldung> getFundmeldungen() {
        return Collections.unmodifiableList(fundmeldungen);
    }
}

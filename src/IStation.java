/**
 * Komponentenschnittstelle "IStation" aus dem Komponentendiagramm (Übung 5).
 * Bereitgestellt von: Stationsverwaltung (Fundstation).
 * Benötigt von: Meldewesen (Einlagerung / Ausgabe).
 */
public interface IStation {

    void gegenstandEinlagern(Gegenstand gegenstand);

    void gegenstandAuslagern(Gegenstand gegenstand);

    boolean verwahrt(Gegenstand gegenstand);

    String getName();
}

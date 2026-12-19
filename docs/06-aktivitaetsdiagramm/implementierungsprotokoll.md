# Implementierungsprotokoll – Übung 6, Aufgabe 2

**Stand:** 19.12.2026
**Anwendungsfall:** Gegenstand abholen (mit «include» Eigentum und Identität nachweisen)
**Ausschnitt:** Fundgegenstand reservieren → Identität und Eigentum prüfen → übergeben und archivieren
**Grundlage:** `src/` aus Übung 4, `docs/01-anforderungen/` (UC #03, F010/F025/F050), `docs/05-komponentenmodell/klassendiagramm.puml`, `komponenten.puml`, `klassen-zu-komponenten.md`

Modelle und Anforderungen wurden **nicht** verändert.

## 1. Komponentenstruktur im Code

Alle Klassen liegen ohne `package`-Zeile in `src/`, damit Start über IntelliJ (`SWE1 Main`) und `javac src/*.java` unverändert funktionieren. Die Komponenten sind durch zusammengehörige Klassen mit einer Schnittstelle abgebildet.

| Komponente (Übung 5) | Klassen im Code | bereitgestellt | benötigt |
|---|---|---|---|
| Mobile App UI «presentation» | `Main` (nur Test-/Demoaufrufe) | – | `IFundmeldung` |
| Meldewesen / Fundverwaltung | `Fundverwaltung`, `Meldung`, `Fundmeldung`, `Verlustmeldung`, `Gegenstand`, `MeldungStatus`, `AbholErgebnis`, `Archivierbar` | `IFundmeldung` | `IBenachrichtigung` (Station wird über die Fundstation des Operators genutzt) |
| Benutzerverwaltung | `Benutzer`, `Finder`, `Sucher`, `Operator`, `Authentifizierbar` | – (siehe Abweichung 5) | – |
| Stationsverwaltung | `Fundstation` | `IStation` | – |
| Benachrichtigungsdienst «external» | `KonsolenBenachrichtigung` (**SIMULATION**) | `IBenachrichtigung` | – |
| Persistenz «persistence» | – (Daten nur im Speicher) | – | – |

## 2. Wo liegt die Fachlogik?

- **Ablaufsteuerung** des Anwendungsfalls: `Fundverwaltung.fundReservieren(...)` und `Fundverwaltung.gegenstandAbholen(...)`.
- **Zustandsregeln** der Fundmeldung: `Fundmeldung.reservieren(...)`, `reservierungAufheben()`, `alsAbgeholtMarkieren()`, `archivieren()`.
- **Prüfungen** an der Dienststelle: `Operator.identitaetPruefen(...)`, `Operator.eigentumPruefen(...)`, `Operator.gegenstandAusgeben(...)`.
- **Ein-/Auslagerung**: `Fundstation` über `IStation`.

## 3. OO-Konzepte aus Übung 5 im Code

| Konzept | Umsetzung |
|---|---|
| Vererbung (abstrakt) | `Benutzer` ← `Finder`, `Sucher`; `Meldung` ← `Fundmeldung`, `Verlustmeldung` |
| Schnittstellen (Klassenebene) | `Authentifizierbar` (Finder, Sucher, Operator), `Archivierbar` (Fundmeldung, Verlustmeldung) |
| Komponentenschnittstellen | `IFundmeldung`, `IStation`, `IBenachrichtigung` |
| Komposition | `Fundmeldung` 1 ◆— 1 `Gegenstand` (Gegenstand wird im Konstruktor fest gebunden, `final`) |
| Aggregation | `Fundstation` 0..1 ◇— 0..* `Gegenstand` |
| Assoziationen | Sucher „reserviert“ Fundmeldung (0..1 : 0..*), Operator „arbeitet in“ 1 Fundstation, Operator „erfasst“ Fundmeldung |
| Kapselung | `final`-Attribute, nur lesende Listen nach außen (`unmodifiableList`), Statuswechsel nur über fachliche Methoden (`statusAendern` ist `protected`) |

## 4. Änderungen

| Datei | Änderung | Grund |
|---|---|---|
| `Authentifizierbar`, `Archivierbar` | neu | Schnittstellen aus Klassendiagramm Übung 5 |
| `Benutzer`, `Meldung` | neu, abstrakt | Generalisierung aus Klassendiagramm Übung 5 |
| `Finder`, `Sucher` | erben von `Benutzer`, realisieren `Authentifizierbar`; doppelte Attribute (ID, Telefonnummer) entfernt | Modelltreue, keine Redundanz |
| `Sucher` | `reservierungEntfernen(...)`, `getName()`, `toString()` ergänzt; `registrieren(...)` mit 4 Parametern entfernt, stattdessen `Benutzer.registrieren()` | Fehlerfall braucht Aufheben der Reservierung; Diagramm Übung 5 |
| `Operator` | realisiert `Authentifizierbar`; `gegenstandAusgeben` setzt Status ABGEHOLT statt direkt zu archivieren und prüft, ob der Gegenstand in seiner Station liegt; Konstruktor verlangt Fundstation (Multiplizität 1) | Trennung Übergabe / Archivierung, robuster |
| `Fundmeldung`, `Verlustmeldung` | erben von `Meldung`, realisieren `Archivierbar`; Status als Enum | Modelltreue, Tippfehler bei Status ausgeschlossen |
| `Fundmeldung` | `reservierungAufheben()`, `alsAbgeholtMarkieren()`, `abgabeRegistrieren()`, `istReserviertVon(...)` ergänzt; Klasse `final` | Ablauf Reservierung/Abholung; `final` verhindert unvollständige Unterklassen-Objekte im Konstruktor |
| `Fundstation` | realisiert `IStation`; `verwahrt(...)`; Auslagern eines nicht verwahrten Gegenstands wirft Fehler | Komponentenschnittstelle, robuster |
| `MeldungStatus`, `AbholErgebnis` | neu (Enums) | technische Verbesserung, lesbare Ergebnisse |
| `IFundmeldung`, `Fundverwaltung` | neu | Komponente Meldewesen mit bereitgestellter Schnittstelle |
| `IStation`, `IBenachrichtigung`, `KonsolenBenachrichtigung` | neu | Komponentenschnittstellen; Benachrichtigung **simuliert** |
| `Main` | drei Tests mit Soll/Ist-Vergleich, Exit-Code 1 bei Fehler; Demo-Ausgabe aus dem Team-Commit `6c3599b` als Methode `demoFundmeldungenAuflisten()` übernommen (Merge) | Auftrag Aufgabe 2; Arbeit des Teams erhalten |
| `*.class` in `src/` | nicht mehr nötig (werden durch `.gitignore` ignoriert) | Kompilate gehören nach `out/` |

## 5. Fachliche Regeln – bitte im Team bestätigen

| Nr. | Regel | Herkunft | Status |
|---|---|---|---|
| R-A | Nur **veröffentlichte** Fundmeldungen können reserviert werden. | abgeleitet aus Zustandsdiagramm (Veröffentlicht → Reserviert) | neu umgesetzt, **zur Abstimmung** |
| R-B | Scheitert der Nachweis von Identität oder Eigentum, wird die Reservierung aufgehoben und die Fundmeldung ist wieder veröffentlicht. Der Gegenstand bleibt in der Station. | Zustandsdiagramm („nicht abgeholt“ → „Veröffentlicht“), UC #03 Ausnahme | neu umgesetzt, **zur Abstimmung** |
| R-C | Nach erfolgreicher Übergabe wird der Vorgang archiviert. | UC „Fundmeldungen archivieren/Vorgang beenden“ | umgesetzt |
| R-D | Identitätsprüfung: Ausweisnummer angegeben. Eigentumsprüfung: Angaben nicht leer. | unverändert aus Übung 4 | **SIMULATION**, keine echte Prüfung |

## 6. Modellabweichungen

1. **Status als Enum** statt `String` (Klassendiagramm: `status: String`). Technische Verbesserung.
2. **`statusAendern` ist `protected`** statt `+` public. Kapselung: Status ändert sich nur über fachliche Methoden. Im Default-Package bleibt `protected` innerhalb von `src/` sichtbar; echte Kapselung bräuchte Packages (zurückgestellt, siehe 7).
3. **`Fundverwaltung`, `MeldungStatus`, `AbholErgebnis`, `KonsolenBenachrichtigung`** sind zusätzliche technische Klassen, nicht im Klassendiagramm.
4. **`fundmeldungErstellen` / `fundmeldungErfassen`** behalten den Parameter `Gegenstand` (Diagramm: ohne Gegenstand bzw. mit `formularFoto`). Wegen der Komposition braucht die Fundmeldung ihren Gegenstand bei der Erzeugung.
5. **Benutzerverwaltung stellt `IAuthentifizierung` nicht als eigene Komponentenschnittstelle bereit.** Die Identitätsprüfung erfolgt im Ausschnitt durch den Operator an der Dienststelle; `Authentifizierbar` ist auf Klassenebene umgesetzt.
6. **Assoziationsklasse `Abgleich`** ist nicht umgesetzt; „passt zu“ bleibt eine einfache Liste (nicht Teil des Ausschnitts).
7. **`Verlustmeldung.bearbeiten`** ändert Verlustort und -zeit (Diagramm: Beschreibung und Verlustort), weil die Beschreibung in `Meldung` unveränderlich ist.
8. **`Persistenz`** fehlt bewusst: Daten nur im Speicher (Vorgabe des Übungsblatts).

## 7. Vorschläge (auch zurückgestellte)

| Vorschlag | Entscheidung |
|---|---|
| Komponenten als Java-Packages (`meldewesen`, `benutzer`, `station`) | **zurückgestellt**: Kursanleitung und Run-Konfiguration erwarten Klassen ohne `package`; bitte im Team entscheiden |
| Eindeutige Meldungs-IDs systemweit (statt `size() + 1` pro Finder/Operator) | **zurückgestellt**, betrifft nicht den Ausschnitt |
| Echte Eigentumsprüfung (z. B. Angaben mit `Gegenstand.kennzeichnung` vergleichen) | **zurückgestellt**: fachliche Regel, Team entscheidet |
| Gebühr bei Ausgabe (UC #03) | **zurückgestellt**: Höhe und Regel nicht festgelegt |
| Dankeschön an den Finder nach Abschluss (F060, optional) | **zurückgestellt** |
| Suche/Treffer (`fundmeldungenDurchsuchen`, `trefferSuchen`) | **offen**, außerhalb des Ausschnitts, wirft `UnsupportedOperationException` |
| Benachrichtigung des Finders bei Reservierung (F050, nur mit Kontaktfreigabe) | **zurückgestellt**: Regel zur Kontaktfreigabe abstimmen |

## 8. Tatsächlich ausgeführte Tests

Ausgeführt am 19.12.2026 mit JDK 21 (`javac --release 11`, also Java-11-kompatibel), ohne IDE:

```bash
javac --release 11 -Xlint:all -encoding UTF-8 -d out src/*.java
java -cp out Main
```

Kompilierung ohne Warnungen. Ergebnis: **16 bestanden, 0 fehlgeschlagen**, Exit-Code 0.

| Test | Ausgangslage | Eingabe | Soll | Ist |
|---|---|---|---|---|
| 1 Hauptablauf | Schlüsselbund veröffentlicht, in Polizeistation Pasing eingelagert | Steffen reserviert; Ausweis `L01X00T47`, Angaben „Silberner Ring mit Anhänger M.K.“ | Reservierung ok, Status RESERVIERT → Ergebnis ABGEHOLT, Status ARCHIVIERT, Gegenstand nicht mehr in Station, 1 Benachrichtigung | wie Soll (7/7 OK) |
| 2 Fehlerfall | Geldbeutel veröffentlicht, eingelagert, von Peter reserviert | Ausweis `L02Y00T11`, Angaben leer | ABGELEHNT_NACHWEIS_FEHLT, Status VEROEFFENTLICHT, keine Reservierung, Gegenstand bleibt in Station | wie Soll (5/5 OK) |
| 3 Alternativfall | Smartphone veröffentlicht, von Steffen reserviert | Peter reserviert und versucht abzuholen | zweite Reservierung abgelehnt, ABGELEHNT_NICHT_RESERVIERT, Reservierung bleibt bei Steffen, Status RESERVIERT | wie Soll (4/4 OK) |

**Noch offen (Team):** Start in IntelliJ über `SWE1 Main` und eigener Vergleich der Ausgaben mit den Erwartungen.

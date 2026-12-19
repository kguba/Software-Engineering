# Prototyp-Reflexion – Klick-Prototyp R1

**Datei:** `prototype/index.html` (per Doppelklick im Browser öffnen)
**Release:** R1 „Schlüssel zurück“ aus `release-plan.md`

## Auswahl: Ansichten, Interaktionen, Stories

| Schritt | Rolle | Ansicht / Interaktion | Items | Stories / Anforderungen |
|---|---|---|---|---|
| 1 | Finder | „Ich habe etwas gefunden“ → Formular mit Pflichtfeldern und 1–3 simulierten Fotos → veröffentlichen | PB-05, PB-07 | S1, F010, F020, N010, N040 |
| 2 | Operator | Abgabe an der Polizeistation Pasing registrieren und einlagern | PB-08 | S1, S3, F040 |
| 3 | Sucher | Stichwortsuche, nur veröffentlichte Meldungen, Hinweis bei keinem Treffer | PB-01 | S2, UC #01 |
| 4 | Sucher | Detail ansehen → reservieren | PB-02 | S2, UC #03 |
| 5 | Operator | Reservierung prüfen → Zusage erteilen oder ablehnen | PB-03 | S2, UC #03 |
| 6 | Sucher | „Meine Reservierungen“ zeigt Abholdaten erst nach Zusage | PB-03 | S2 |
| 7 | Operator | Abholung prüfen (Ausweis, Beschreibung) → übergeben oder „nicht nachgewiesen“ | PB-04 | S2, S3, UC #03 |

Akzeptanzkriterien: aus `sprint-backlog.md` (PB-01 bis PB-03) und den Item-Beschreibungen im Product Backlog.
Bewusst nicht enthalten (spätere Releases): Registrierung mit Code (PB-12), Kontaktfreigabe (PB-10), Filter (PB-09), Abgabeort-Vorschlag (PB-11), Gebühr (PB-15), Gutschein (PB-16).

**Simuliert:** Fotos, Telefonnummer ohne Verifizierung, Benachrichtigungen (Seitenleiste), Nachweisprüfung („beide Felder ausgefüllt“). Alle Daten liegen nur im Browser und sind nach „Szenario zurücksetzen“ wieder im Ausgangszustand.

## Beobachtungen beim Erstellen (vom Team zu prüfen)

1. **Status nach der Abgabe:** Im Java-Code setzt `Operator.fundgegenstandAnnehmen()` den Status ABGEGEBEN. Laut Regel R-A sind aber nur veröffentlichte Meldungen reservierbar. Ein Fund, der erst veröffentlicht und dann abgegeben wird, wäre im Code danach nicht mehr reservierbar. Der Prototyp zeigt die Abgabe deshalb nur als Verwahrort und lässt den Status auf „Veröffentlicht“. → Im Team klären und im Code oder in der Regel angleichen.
2. **Mindestens ein Foto:** Der Prototyp verlangt mindestens ein Foto (PB-07 „1–3 Fotos“, N010 „Fundmeldung mit Foto“). F020 ist aber nur eine Soll-Anforderung. → Entscheiden, ob das Foto Pflicht ist.
3. **Wer reserviert:** S2 beschreibt, dass Steffen „das zentrale Fundbüro kontaktiert“. Im Prototyp heißt die Aktion „reservieren“. → Mit Testnutzern prüfen, ob der Begriff verständlich ist.

## Erkenntnisse aus dem Durchspielen (Team)

- …

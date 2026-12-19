# Soll-Ist-Vergleich – Übung 6, Aufgabe 3

**Soll:** eigenes Aktivitätsdiagramm „Fundgegenstand reservieren und abholen“ (Aufgabe 1, Lucid)
**Ist:** `aktivitaet-ist.puml` / `aktivitaet-ist.png`, aus `Fundverwaltung.fundReservieren()` und `Fundverwaltung.gegenstandAbholen()` abgeleitet
**Hinweis zur Entstehung:** Soll-Diagramm, Code und Ist-Diagramm sind mit KI-Unterstützung entstanden. Der Vergleich ist deshalb nur begrenzt aussagekräftig. Die Bewertungen muss das Team prüfen und bei Bedarf anpassen.

## Überblick

| Bereich | Soll | Ist | Bewertung |
|---|---|---|---|
| Kernpfad reservieren → prüfen → übergeben → archivieren | vorhanden | vorhanden | stimmt überein |
| Statusfolge Reserviert → Abgeholt → Archiviert | vorhanden | vorhanden (Enum `MeldungStatus`) | stimmt überein |
| Suche mit Schleife „erneut suchen“, Verlustmeldung hinterlegen | vorhanden | fehlt | bewusste Vereinfachung (Ausschnitt) |
| Parallelität (Fork/Join) | 2 × | keine, rein sequenziell | teils sinnvoll, teils Lücke |
| Reservierung prüfen / Zusage erteilen durch Operator | vorhanden | fehlt | möglicher fachlicher Fehler |
| Fehlerpfade zusammengeführt (Merge) | 2 Fehlerfälle → Merge | 1 Prüfpunkt, kein Merge nötig | Vereinfachung |
| Swimlanes | Akteure und Systeme | Klassen | anderer Abstraktionsgrad |

## Beobachtungen und Bewertung

### B1 – Die Zusage des Operators fehlt; Abholdaten gehen zu früh raus
**Soll:** Nach der Reservierung prüft der Operator die Angaben (Entscheidung „Angaben passen / passen nicht“). Erst nach seiner Zusage werden Abholdaten vermittelt und an den Verlierer gesendet.
**Ist:** `fundReservieren()` setzt sofort RESERVIERT und schickt dem Sucher direkt „Reservierung bestätigt … liegt bei …“ mit dem Abholort. Eine Prüfung oder Zusage durch den Operator gibt es nicht; geprüft wird erst bei der Abholung vor Ort.
**Bewertung: möglicher Fehler.** Der Sucher bekommt den Abholort, bevor jemand die Angaben geprüft hat. Das widerspricht dem Soll und dem Zustand „Zur Abholung bereit“ aus unserem Zustandsdiagramm. Entweder im Code einen Schritt `zusageErteilen()` ergänzen oder das Soll bewusst vereinfachen.

### B2 – Keine Parallelität und keine Benachrichtigung des Finders
**Soll:** Fork 1: „Finder über Reservierung benachrichtigen“ parallel zu „Reservierung prüfen“. Fork 2: „Vorgang archivieren“ parallel zu „Dankeschön-Gutschein senden“.
**Ist:** alles sequenziell. Der Finder wird nie benachrichtigt, einen Gutschein gibt es nicht.
**Bewertung: teils sinnvolle Vereinfachung, teils Lücke.** Dass eine Konsolenanwendung sequenziell arbeitet, ist unkritisch, weil die parallelen Schritte voneinander unabhängig sind. Die fehlende Finder-Benachrichtigung ist aber eine echte Lücke: Laut F050 hängt sie von der Kontaktfreigabe ab, und diese Regel ist noch nicht festgelegt (Protokoll, Abschnitt 7). Der Gutschein (F060, optional) ist bewusst zurückgestellt.

### B3 – Suche und Schleife fehlen
**Soll:** Start mit „Fundmeldungen durchsuchen“, Entscheidung Treffer / kein Treffer, Schleife „erneut suchen“, Alternativende „Verlustmeldung hinterlegen“.
**Ist:** Der Ablauf beginnt erst bei der Reservierung. `fundmeldungenDurchsuchen()` und `trefferSuchen()` werfen `UnsupportedOperationException`; die Legende nennt sie als offen.
**Bewertung: sinnvolle Vereinfachung.** Aufgabe 2 verlangt nur einen kleinen Ausschnitt. Die einzige Schleife des Soll-Modells ist dadurch nicht implementiert. Das sollte für eine spätere Erweiterung festgehalten werden.

### B4 – Nur ein Prüfpunkt statt zwei, deshalb kein Merge
**Soll:** Zwei getrennte Fehlerfälle („Angaben passen nicht“ bei der Reservierungsprüfung, „Identität nicht nachgewiesen“ bei der Abholung) laufen in einem Merge zusammen und führen zu „Reservierung aufheben (Status: Veröffentlicht)“ und „Verlierer über Ablehnung informieren“.
**Ist:** Es gibt nur die Prüfung bei der Abholung. Bei Fehlschlag folgen dieselben Schritte wie im Soll: `reservierungAufheben()`, Status VEROEFFENTLICHT, Benachrichtigung an den Sucher.
**Bewertung: stimmt im Ergebnis überein.** Das Verhalten nach einem Fehlschlag entspricht dem Soll. Der Merge entfällt nur, weil der erste Prüfpunkt fehlt (siehe B1). Die Prüfungen selbst sind **simuliert** („nicht leer“), eine echte Eigentumsprüfung ist offen.

### B5 – Zusätzliche technische Prüfungen im Ist
**Ist:** Entscheidungen, die im Soll fehlen: fehlende Eingaben, Fundmeldung nicht aufgenommen, „bereits reserviert“, „Status nicht veröffentlicht“, „nicht für diesen Sucher reserviert“. Dadurch hat das Ist fünf Endknoten statt drei.
**Bewertung: sinnvoll.** Diese Prüfungen machen den Code robust. „Bereits reserviert“ ist auch fachlich relevant (Test 3) und könnte ins Soll-Modell übernommen werden.

### B6 – Swimlanes zeigen Klassen statt Akteure
**Soll:** Verlierer, Fundbüro-App, Benachrichtigungsdienst, Operator, Finder.
**Ist:** Fundverwaltung, Sucher, Fundmeldung, KonsolenBenachrichtigung, Operator, Fundstation. Menschliche Handlungen wie „Zur Fundstation gehen, Ausweis vorzeigen“ erscheinen nur als Parameter (`ausweisnummer`, `eigentumsangaben`).
**Bewertung: erwartbarer Unterschied durch Reverse Engineering.** Ein aus Code abgeleitetes Diagramm zeigt Objekte und Methodenaufrufe, keine Personen. Für die Abstimmung mit Fachleuten ist das Soll lesbarer, für die Prüfung der Implementierung das Ist.

## Fazit

Der Kernablauf stimmt überein. Wichtigster Befund ist **B1**: Die Operator-Zusage vor der Abholung fehlt, und der Sucher erhält den Abholort zu früh. Das sollte im Team entschieden und im Code oder im Modell nachgezogen werden. Die übrigen Abweichungen sind bewusste Vereinfachungen des Ausschnitts (B3, B4) oder erwartbare Unterschiede durch Reverse Engineering (B5, B6). Die Finder-Benachrichtigung (B2) bleibt offen, bis die Regel zur Kontaktfreigabe feststeht.

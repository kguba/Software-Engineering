# Klassen-zu-Komponenten-Zuordnung (Übung 5)

Fachlicher Bezug: Fundbüro-App *Found* (Anwendungsfälle Fundmeldung / Verlustmeldung / Abgabe).

| Komponente | Stereotype | Zugeordnete Klassen / Schnittstellen | Bemerkung |
|---|---|---|---|
| Benutzerverwaltung | – | `Benutzer` (abstrakt), `Finder`, `Sucher`, `Operator`, `«interface» Authentifizierbar` | Finder/Sucher erben von `Benutzer`; Operator nur über Interface |
| Meldewesen | – | `Meldung` (abstrakt), `Fundmeldung`, `Verlustmeldung`, `Gegenstand`, `Abgleich`, `«interface» Archivierbar` | Kern der Fallstudie |
| Stationsverwaltung | – | `Fundstation` | Ein-/Auslagerung, Öffnungszeiten |
| Mobile App UI | `«presentation»` | – (keine Fachklasse) | Darstellung und Eingabe; orchestriert Aufrufe |
| Benachrichtigungsdienst | `«external»` | – | z. B. SMS/E-Mail bei Kontaktfreigabe |
| Persistenz / Datenbank | `«persistence»` | – | Speicherung aller Fachobjekte |

## Schnittstellen der Komponenten (Aufgabe 3)

| Schnittstelle | bereitgestellt von | benötigt von | typische Operationen |
|---|---|---|---|
| `IAuthentifizierung` | Benutzerverwaltung | UI, Meldewesen | `anmelden`, `registrieren` |
| `IFundmeldung` | Meldewesen | UI | `erstellen`, `veroeffentlichen`, `reservieren`, `archivieren` |
| `IVerlustmeldung` | Meldewesen | UI | `erstellen`, `suchen`, `abgleichen` |
| `IStation` | Stationsverwaltung | UI, Meldewesen | `einlagern`, `auslagern`, `istGeoeffnet` |
| `IBenachrichtigung` | Benachrichtigungsdienst | Meldewesen | `nachrichtSenden` |
| `IPersistenz` | Persistenz | Benutzerverwaltung, Meldewesen, Stationsverwaltung | `speichern`, `laden` |

## Modellentscheidungen (kurz)

1. **Generalisierung:** `Finder`/`Sucher` → abstrakte Superklasse `Benutzer`; `Operator` erbt nicht (nur `Authentifizierbar`). `Fundmeldung`/`Verlustmeldung` → abstrakte Superklasse `Meldung`.
2. **Schnittstellen (Klassenebene):** `Authentifizierbar`, `Archivierbar`.
3. **Spezielle Assoziationen:** Komposition Fundmeldung–Gegenstand; Aggregation Fundstation–Gegenstand; Assoziationsklasse `Abgleich` für „passt zu“.
4. **Komponenten:** Fachlogik (Identität, Einlagerung) über bereitgestellte/benötigte Schnittstellen; UI orchestriert nur.

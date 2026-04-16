# Tic-Tac-Toe – Implementation TODO (Java)

## Projektstruktur
- [x] Maven/Gradle Projekt aufsetzen
- [x] Package-Struktur anlegen (`de.tictactoe`)

## Kernkomponenten
- [x] `Board` – 3x3 Spielfeld (Datenmodell, Zug setzen, Feld-Validierung)
- [x] `Game` – Spiellogik (Zugwechsel, Gewinnprüfung, Unentschieden)
- [x] `Player` – Enum für X und O
- [x] `GameState` – Enum für Spielstatus (RUNNING, WIN_X, WIN_O, DRAW)

## UI (FXGL)
- [x] FXGL 3x3 TicTacToe grid wired to Game logic
- [ ] Status display: Turn indicator
- [x] Click handler: Symbol set, block occupied fields
- [x] Win/Draw message display
- [x] Restart button

## Spielregeln & Validierung
- [x] Gewinnbedingung prüfen (horizontal, vertikal, diagonal)
- [x] Unentschieden erkennen (alle 9 Felder belegt, kein Gewinner)
- [x] Eingaben nach Spielende ignorieren

## Bonus (optional)
- [ ] Gewinnende Dreierreihe farblich hervorheben
- [ ] Scoreboard: Rundenzähler für X und O

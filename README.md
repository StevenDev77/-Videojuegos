# -Videojuegos

Proyectos de Tres en Raya migrados de C# Windows Forms a Android Studio.

## Estructura

1. `1. Tic-Tac-Toe (UnbeatableAI) - Java-Android Studio (Mobile)`
2. `2. Tic-Tac-Toe (MediumAI) - Java-Android Studio (Mobile)`
3. `3. Tic-Tac-Toe (UnbeatableAI) - Kotlin-Android Studio (Mobile)`
4. `4. Tic-Tac-Toe (MediumAI) - Kotlin-Android Studio (Mobile)`
5. `5. Tic-Tac-Toe (UnbeatableAI-MinMax) - Java-Android Studio (Mobile)`
6. `6. Tic-Tac-Toe (UnbeatableAI-MinMax) - Kotlin-Android Studio (Mobile)`

Las carpetas 1 y 3 usan la heurística avanzada `UnbeatableAI` (prioriza ganar,
bloquear y controlar el tablero, pero no garantiza evitar derrotas). Las carpetas
5 y 6 usan Minimax, que garantiza al menos un empate frente a juego óptimo. Las
carpetas 2 y 4 usan la heurística `MediumAI`, con prioridad de ataque, bloqueo y
selección aleatoria.

## Identificadores Android

Cada aplicación tiene un `applicationId` distinto para poder instalar las seis
sin que una reemplace a otra:

| Proyecto | `applicationId` |
|---|---|
| 1 | `com.example.winapptictactoe` |
| 2 | `com.example.tictactoe.medium` |
| 3 | `com.example.tictactoekotlin` |
| 4 | `com.example.tictactoekotlin.medium` |
| 5 | `com.example.tictactoe.minmax` |
| 6 | `com.example.tictactoekotlin.minmax` |

## Presentación

Las seis aplicaciones usan iconos, nombres y paletas de color diferenciados.
Cada pantalla muestra el título, la variante, una animación ampliada de Pocoyó
y botones de acción con espacio para la barra de navegación del teléfono. Cada
proyecto utiliza un GIF distinto de la carpeta `gifs` (resoluciones de 270 a
480 píxeles); no se generaron animaciones nuevas:

| Proyecto | GIF |
|---|---|
| 1 | `Rock And Roll Dance GIF by Pocoyo.gif` |
| 2 | `Peace Ok GIF by Pocoyo.gif` |
| 3 | `No Way Wow Sticker by Pocoyo.gif` |
| 4 | `I See You Hello Sticker by Pocoyo.gif` |
| 5 | `Happy Fun GIF by Pocoyo.gif` |
| 6 | `Good Morning Smile Sticker by Pocoyo.gif` |

Para consultar GIFs oficiales de Pocoyó en línea:

- [Pocoyó: Rock and Roll](https://giphy.com/gifs/Pocoyo-Official-rock-roll-and-YhBEEHctY8M7xTyFtJ)
- [Pocoyó y amigos bailando](https://giphy.com/gifs/Pocoyo-Official-dance-music-move-Ig4bmONbwMwClVX25A)
- [Pocoyó bailando](https://giphy.com/gifs/Pocoyo-Official-dance-pocoyo-f9ZHAeqNbCcfNbT4MK)
- [Pocoyó y amigos saltando](https://giphy.com/gifs/Pocoyo-Official-amigos-saltar-pocoyo-pJn0oCq5clXtMJzrPu)
- [Pocoyó riéndose](https://giphy.com/gifs/Pocoyo-Official-laugh-risas-pocoyo-Jo7IjAYl4Ug6sVP6a0)
- [Pocoyó tocando la guitarra](https://giphy.com/gifs/Pocoyo-Official-music-guitar-pocoyo-SY8fOCXHknT6UUifoS)

Estos GIFs están publicados en GIPHY por la cuenta Pocoyo Official. Para
consultar el contenido original, abre los enlaces. Los GIFs locales elegidos
se incluyen en sus respectivos APKs con autorización del usuario.

## Requisitos

- Android Studio, JDK 17
- Android SDK 35
- API 21 o superior en el proyecto 1; API 23 o superior en los proyectos 2–6

## Uso

1. Abre la carpeta del proyecto en Android Studio
2. Espera sincronización de Gradle
3. Ejecuta en emulador o dispositivo Android

## Notas

- Los APKs no están versionados (están en `.gitignore`). Se generan con `./gradlew assembleDebug` dentro de cada proyecto.
- El informe actualizado está en [PDF](../Informe_v2.pdf) y su fuente en [LaTeX](../Informe_v2.tex).

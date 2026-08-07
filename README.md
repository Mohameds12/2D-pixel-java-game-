2D Pixel Java Game
A lightweight 2D pixel-style adventure game built from scratch in Java. No game engine, no external libraries — just Swing and Graphics2D handling the window, rendering, and game loop directly.

What it does

* Player movement — real-time, keyboard-driven movement in all four directions, including diagonals
* Custom rendering — a hand-built rendering pipeline using Graphics2D, no engine abstraction
* Fixed game loop — runs on its own thread at a locked 60 FPS
* Tile-based scale — 16px base tiles scaled 3x for a chunky pixel-art look
* Boundary collision — keeps the player contained within the play area

How it works

1. GameCode.java creates the game window (JFrame) and starts the game loop.
2. GamePanel.java runs on its own thread, updating player position and repainting the screen every frame at a fixed 60 FPS.
3. keyHandler.java listens for W A S D key presses/releases and reports which directions are currently held.
4. On each frame, GamePanel checks which keys are held, updates the player's position accordingly, clamps it within the screen bounds, and redraws.

Setup

\```
git clone https://github.com/Mohameds12/2D-pixel-java-game-.git
cd 2D-pixel-java-game-
javac *.java
java GameCode
\```

Requires a JDK (17+) installed.

Status
In active development. Player movement and the core rendering/game loop are working. Planned next: tile based collision with the environment, sprite rendering, and level design.

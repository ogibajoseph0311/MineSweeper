#MineSweeper

A JavaFX rendition of the classic Minesweeper game, done as a Final Project for a second semestrer Java based CS course - built with Maven.

The game starts on the first click; the mines are filled, a portion of the board revealed centered on the click, and the timer starts. Reveal all tiles without mines, and flag all the mines, ad you win! Hit a mine, and it is game over.

Upon completion, you can either escape to exit, or r to restart.

##Requirements

- JDK 27 (Project uses JavaFX 27)
- Maven 3.10 or newer

##Run

```bash
cd ~/Projects/CSC-190/MineSweeper
mvn clean javafx:run
```

The program begins in a new window, no terminal interfacing required. 

##Controls

| Key | Action |
| --- | --- |
| `ESC` | Exit the application |
| `R` | Restart and begin a new session |

##Results

Each completed game shows a banner with 2 variations - 

A win will show:

```text
Game Over. You Won!
```

on an opaque green background. A loss will show:

```text
Game Over. You Lost!
```

on an opaque red background.

##How it works

The general structure of the application is centered on the game controller, found in GameController.java. The game controller creates a new instance of GameBoard.java, which creates an array of Tile.java instances. the game board is what houses the logic of the game. The game controller creates its own array of TileView.java, to then display the logic in a human interpretable way.

##Project Layout


```text
.
├── pom.xml
├── README.md
├── src
│   └── main
│       ├── java
│       │   ├── FinalProject
│       │   │   ├── GameBoard.java
│       │   │   ├── GameController.java
│       │   │   ├── MineSweeper.java
│       │   │   ├── Tile.java
│       │   │   └── TileView.java
│       │   └── module-info.java
│       └── resources
│           └── images
│               └── flag.svg
└── target
    ├── classes
    │   ├── FinalProject
    │   │   ├── GameBoard.class
    │   │   ├── GameController$1.class
    │   │   ├── GameController.class
    │   │   ├── MineSweeper.class
    │   │   ├── Tile.class
    │   │   └── TileView.class
    │   ├── images
    │   │   └── flag.svg
    │   └── module-info.class
    ├── generated-sources
    │   └── annotations
    └── maven-status
        └── maven-compiler-plugin
            └── compile
                └── default-compile
                    ├── createdFiles.lst
                    └── inputFiles.lst

17 directories, 19 files
```

#!/usr/bin/bash -ex

javac -cp bin -d bin src/Sizes.java
javac -cp bin -d bin -p $JAVAFX_HOME/lib --add-modules javafx.controls src/Player.java
javac -cp bin -d bin -p $JAVAFX_HOME/lib --add-modules javafx.controls src/Tile.java
javac -cp bin -d bin -p $JAVAFX_HOME/lib --add-modules javafx.controls src/Runner.java
java -cp bin -Dprism.order=sw -p $JAVAFX_HOME/lib --add-modules javafx.controls Runner

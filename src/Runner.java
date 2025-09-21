import javafx.application.Application;
import javafx.stage.Stage;
import javafx.scene.layout.GridPane;
import javafx.scene.Scene;
import javafx.geometry.Insets;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundFill;
import javafx.scene.control.Label;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.shape.Polygon;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Button;
import javafx.geometry.Pos;
import javafx.scene.text.TextAlignment;
import javafx.scene.image.ImageView;
import javafx.application.Platform;
import java.util.ArrayList;

public class Runner extends Application {

    private final int ROWS = 15;
    private final int COLS = 9;
    private Tile[][] tiles = new Tile[ROWS][COLS];
    private GridPane grid;
    private Player currentPlayer;
    private Player knight;
    private Player wizard;
    private Player soldier;
    private Color g = Color.GRAY, v = Color.GREEN, b = Color.BLUE; // tile colors
    private int roll; // current remaining roll value displayed in rollLabel;
    private Button rollButton; // generates a new roll
    private Label rollLabel; // displays roll
    private Label mainLabel; // displays whose turn it is above board
    private int starsCollected = 0; // number of stars collected by the rebels
    private Button endTurnButton; // allows player to end turn early
    // only available after player has moved a space
    private Label wizardLabel; // displays lives remaining for wizard
    private Label soldierLabel; // displays lives remaining for soldier
    private ArrayList<int[]> stars = new ArrayList<int[]>(); // coordinates for stars
    private VBox knightWins;
    private VBox rebelsWin;
    private StackPane mainStack;

    private Color[][] colors = { // a map of the colors corresponding to each tile on the board

        {g,g,g,g,g,g,g,g,g},
        {g,g,v,v,g,g,g,g,g},
        {v,v,v,g,g,g,v,g,g},
        {g,g,g,g,g,g,v,v,v},
        {v,g,g,b,g,g,g,g,g},
        {g,g,g,g,g,b,g,g,g},
        {g,b,g,g,g,b,g,g,g},
        {g,b,b,b,b,b,g,v,g},
        {g,g,g,g,b,g,g,v,g},
        {g,v,g,g,b,g,g,v,g},
        {g,v,g,g,b,g,g,v,v},
        {g,g,g,g,b,g,g,g,g},
        {g,g,g,g,b,g,v,v,g},
        {v,v,g,g,b,g,g,g,g},
        {g,v,g,g,g,g,g,g,g}

    };

    public static void main(String[] args) {

        launch(args);

    }

    public void start(Stage stage) {

        Sizes.setSizes(0.9); // scale everything on the grid by parameter
        currentPlayer = new Player('K');
        knight = currentPlayer;
        currentPlayer.nextPlayer = new Player('W');
        wizard = currentPlayer.nextPlayer;
        currentPlayer.nextPlayer.nextPlayer = new Player('S');
        soldier = currentPlayer.nextPlayer.nextPlayer;
        currentPlayer.nextPlayer.nextPlayer.nextPlayer = currentPlayer;
        // creates the linked list knight -> wizard -> soldier -> knight

        populateTiles();

        grid = new GridPane();
        grid.setPadding(new Insets(0, 5, 5, 5));
        grid.setGridLinesVisible(true);
        populateGrid();

        mainStack = new StackPane();
        mainStack.getChildren().add(grid);

        ImageView knightImage = new ImageView(knight.image);
        knightImage.setFitWidth(Sizes.knightSize * 3);   // Set the width to the StackPane's size
        knightImage.setFitHeight(Sizes.knightSize * 3);  // Set the height to the StackPane's size
        knightImage.setPreserveRatio(true); // Maintain the aspect ratio of the image

        ImageView wizardImage = new ImageView(wizard.image);
        wizardImage.setFitWidth(Sizes.wizardSize * 3);   // Set the width to the StackPane's size
        wizardImage.setFitHeight(Sizes.wizardSize * 3);  // Set the height to the StackPane's size
        wizardImage.setPreserveRatio(true); // Maintain the aspect ratio of the image

        ImageView soldierImage = new ImageView(soldier.image);
        soldierImage.setFitWidth(Sizes.soldierSize * 3);   // Set the width to the StackPane's size
        soldierImage.setFitHeight(Sizes.soldierSize * 3);  // Set the height to the StackPane's size
        soldierImage.setPreserveRatio(true); // Maintain the aspect ratio of the image

        Label winLabel3 = new Label("KNIGHT");
        winLabel3.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.winSize));
        winLabel3.setTextFill(Color.RED);
        winLabel3.setAlignment(Pos.CENTER);

        Label winLabel4 = new Label("WINS");
        winLabel4.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.winSize));
        winLabel4.setTextFill(Color.RED);
        winLabel4.setAlignment(Pos.CENTER);

        knightWins = new VBox();
        knightWins.setAlignment(Pos.CENTER);
        knightWins.getChildren().add(winLabel3);
        knightWins.getChildren().add(winLabel4);
        knightWins.getChildren().add(knightImage);

        Label winLabel1 = new Label("REBELS");
        winLabel1.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.winSize));
        winLabel1.setTextFill(Color.BLUE);
        winLabel1.setAlignment(Pos.CENTER);

        Label winLabel2 = new Label("WIN");
        winLabel2.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.winSize));
        winLabel2.setTextFill(Color.BLUE);
        winLabel2.setAlignment(Pos.CENTER);

        HBox rebelIcons = new HBox();
        rebelIcons.setAlignment(Pos.CENTER);
        rebelIcons.getChildren().add(wizardImage);
        rebelIcons.getChildren().add(soldierImage);

        rebelsWin = new VBox();
        rebelsWin.setAlignment(Pos.CENTER);
        rebelsWin.getChildren().add(winLabel1);
        rebelsWin.getChildren().add(winLabel2);
        rebelsWin.getChildren().add(rebelIcons);

        Label label = new Label("K");
        label.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.letterSize));
        label.setTextFill(Color.RED);
        label.setMouseTransparent(true);
        tiles[currentPlayer.x][currentPlayer.y].getChildren().add(label);
        tiles[currentPlayer.x][currentPlayer.y].getChildren().add(currentPlayer.avatar);
        currentPlayer = currentPlayer.nextPlayer;
        label = new Label("R");
        label.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.letterSize));
        label.setTextFill(Color.BLUE);
        label.setMouseTransparent(true);
        tiles[currentPlayer.x][currentPlayer.y].getChildren().add(label);
        tiles[currentPlayer.x][currentPlayer.y].getChildren().add(currentPlayer.avatar);
        currentPlayer = currentPlayer.nextPlayer;
        label = new Label("R");
        label.setFont(Font.font("Arial", FontWeight.BOLD, Sizes.letterSize));
        label.setTextFill(Color.BLUE);
        label.setMouseTransparent(true);
        tiles[currentPlayer.x][currentPlayer.y].getChildren().add(label);
        tiles[currentPlayer.x][currentPlayer.y].getChildren().add(currentPlayer.avatar);
        currentPlayer = currentPlayer.nextPlayer;

        stars.add(new int[] {14,0});
        stars.add(new int[] {8,0});
        stars.add(new int[] {3,0});
        stars.add(new int[] {0,2});
        stars.add(new int[] {2,7});
        stars.add(new int[] {6,4});
        stars.add(new int[] {9,8});
        addStars();

        mainLabel = new Label("Knight's Turn");
        mainLabel.setFont(Font.font("Arial", FontWeight.BOLD, 30));

        wizardLabel = new Label("W\n" + currentPlayer.nextPlayer.lives);

        soldierLabel = new Label("S\n" + currentPlayer.nextPlayer.nextPlayer.lives);

        rollButton = new Button("ROLL");

        rollLabel = new Label("0");
        rollLabel.setPadding(new Insets(2,5,2,5));
        rollLabel.setStyle(
            "-fx-border-width: 1px; " +
            "-fx-border-color: black; " +
            "-fx-border-style: solid; " +
            "-fx-border-radius: 2px; "
        );

        rollButton.setOnAction(event -> {

            roll = (int) (6 * Math.random() + 1);
            rollButton.setDisable(true);
            rollLabel.setText("" + roll);
            activateButtons(true);

        });

        endTurnButton = new Button("End Turn");
        endTurnButton.setDisable(true);
        endTurnButton.setOnAction(event -> {

            roll = 0;
            activateButtons(false);
            rollLabel.setText("0");

            endOfTurn();

        });

        HBox hbox = new HBox();
        hbox.setAlignment(Pos.CENTER);
        hbox.setSpacing(5);

        hbox.getChildren().add(wizardLabel);
        hbox.getChildren().add(rollButton);
        hbox.getChildren().add(rollLabel);
        hbox.getChildren().add(soldierLabel);

        VBox vbox = new VBox();
        vbox.setAlignment(Pos.CENTER);
        vbox.setPadding(new Insets(0,0,5,0));
        vbox.setSpacing(5);

        vbox.getChildren().add(mainLabel);
        vbox.getChildren().add(mainStack);
        vbox.getChildren().add(hbox);
        vbox.getChildren().add(endTurnButton);

        Scene scene = new Scene(vbox);
        stage.setScene(scene);
        stage.setTitle("Royal Subversion");
        stage.show();

    }

    public void populateTiles() {

        for (int i = 0; i < ROWS; i++) {

            for (int j = 0; j < COLS; j++) {

                Background bg = new Background(new BackgroundFill(colors[i][j], null, null));

                tiles[i][j] = new Tile();
                tiles[i][j].button.setBackground(bg);

                final int m = i;
                final int n = j;

                tiles[i][j].button.setOnAction(event -> {

                    boolean win = false;

                    // remove star
                    if (currentPlayer == wizard || currentPlayer == soldier) {

                        if (tiles[m][n].getTop() instanceof Polygon) {

                            tiles[m][n].removeTop();
                            starsCollected++;

                        }

                        if (starsCollected >= 6 && m == 0 && n == 4) {

                            win = true;

                        }

                    }

                    roll--;
                    activateButtons(false);
                    tiles[currentPlayer.x][currentPlayer.y].getChildren().remove(currentPlayer.avatar);
                    currentPlayer.x = m;
                    currentPlayer.y = n;
                    tiles[m][n].getChildren().add(currentPlayer.avatar);

                    if (win) {

                        mainStack.getChildren().add(rebelsWin);
                        killButtons();
                        return;

                    }

                    if (roll == 0) {

                        endOfTurn();

                    } else {

                        activateButtons(true);
                        endTurnButton.setDisable(false);

                    }

                    rollLabel.setText("" + roll);

                });

            }

        }

    }

    public void populateGrid() {

        for (int i = 0; i < ROWS; i++) {

            for (int j = 0; j < COLS; j++) {

                grid.add(tiles[i][j], j, i);

            }

        }

    }

    public void activateButtons(boolean bool) {

        int[][] directions = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

        for (int[] d : directions) {

            int r = currentPlayer.x + d[0];
            int c = currentPlayer.y + d[1];

            if (isInBounds(r, c)) {

                if (bool) {

                    if (currentPlayer.nextPlayer.x != r || currentPlayer.nextPlayer.y != c) {

                        if (currentPlayer.nextPlayer.nextPlayer.x != r || currentPlayer.nextPlayer.nextPlayer.y != c) {

                            if ((currentPlayer == knight && colors[r][c] == g) || currentPlayer != knight) {

                                tiles[r][c].button.setDisable(false);

                            }

                        }

                    }

                } else {

                    tiles[r][c].button.setDisable(true);

                }

            }

        }

    }

    public boolean hasPlaceToMove() {

        int[][] directions = { {1, 0}, {-1, 0}, {0, 1}, {0, -1} };

        for (int[] d : directions) {

            int r = currentPlayer.x + d[0];
            int c = currentPlayer.y + d[1];

            if (isInBounds(r, c)) {

                if (currentPlayer.nextPlayer.x != r || currentPlayer.nextPlayer.y != c) {

                    if (currentPlayer.nextPlayer.nextPlayer.x != r || currentPlayer.nextPlayer.nextPlayer.y != c) {

                        if ((currentPlayer == knight && colors[r][c] == g) || currentPlayer != knight) {

                            return true;

                        }

                    }

                }

            }

        }

        return false;

    }

    public boolean isInBounds(int x, int y) {

        if (x >= 0 && x < ROWS && y >= 0 && y < COLS) {

            return true;

        }

        return false;

    }

    public void addStars() {

        for (int i = 0; i < stars.size(); i++) {

            Polygon star = new Polygon();
            star.setMouseTransparent(true);
            star.setFill(Color.YELLOW);
            star.setStroke(Color.BLACK);
            double scaleFactor = 0.45;

            for (double d : Sizes.starSize) {

                star.getPoints().add(d);

            }

            tiles[stars.get(i)[0]][stars.get(i)[1]].getChildren().add(star);

        }

    }

    public boolean loseLife() {

        if (currentPlayer == knight) {

            if (wizard.aliveStatus == true) {

                if (Math.abs(knight.x - wizard.x) <= 1 && Math.abs(knight.y - wizard.y) <= 1) {

                    wizard.lives--;
                    wizardLabel.setText("W\n" + wizard.lives);

                    if (wizard.lives == 0) {

                        tiles[wizard.x][wizard.y].getChildren().remove(wizard.avatar);
                        wizard.aliveStatus = false;

                        if (soldier.aliveStatus == true) {

                            currentPlayer.nextPlayer = currentPlayer.nextPlayer.nextPlayer;

                        } else {

                            mainStack.getChildren().add(knightWins);
                            return true;

                        }

                    }

                }

            }

            if (soldier.aliveStatus == true) {

                if (Math.abs(knight.x - soldier.x) <= 1 && Math.abs(knight.y - soldier.y) <= 1) {

                    soldier.lives--;
                    soldierLabel.setText("S\n" + soldier.lives);

                    if (soldier.lives == 0) {

                        tiles[soldier.x][soldier.y].getChildren().remove(soldier.avatar);
                        soldier.aliveStatus = false;

                        if (wizard.aliveStatus == true) {

                            currentPlayer.nextPlayer.nextPlayer = currentPlayer;

                        } else {

                            mainStack.getChildren().add(knightWins);
                            killButtons();
                            return true;

                        }

                    }

                }

            }

        }

        return false;

    }

    public void endOfTurn() {

        if (loseLife()) {

            return;

        }

        currentPlayer = currentPlayer.nextPlayer;
        rollButton.setDisable(false);
        endTurnButton.setDisable(true);

        if (currentPlayer == knight && !hasPlaceToMove()) {

            if (loseLife()) {

                return;

            }

            currentPlayer = currentPlayer.nextPlayer;

        }

        switch (currentPlayer.type) {

        case 'K':

            mainLabel.setText("Knight's Turn");
            break;

        case 'W':

            mainLabel.setText("Wizard's Turn");
            break;

        case 'S':

            mainLabel.setText("Soldier's Turn");
            break;

        }

    }

    public void killButtons() {

        rollButton.setDisable(true);
        endTurnButton.setDisable(true);

    }

}

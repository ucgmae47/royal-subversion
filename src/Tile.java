import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import javafx.scene.Node;

public class Tile extends StackPane {

    Button button;

    public Tile() {

        button = new Button();
        button.setDisable(true);
        button.setPrefSize(Sizes.tileSize, Sizes.tileSize);
        getChildren().add(button);

    }

    public Node getTop() {

        return this.getChildren().get(this.getChildren().size() - 1);

    }

    public void removeTop() {

        this.getChildren().remove(this.getChildren().size() - 1);

    }

}

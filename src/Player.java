import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Player {

    char type;
    int x;
    int y;
    int lives;
    Player nextPlayer;
    Image image;
    ImageView avatar;
    boolean aliveStatus;

    public Player(char s) {

        lives = 3;
        type = s;
        aliveStatus = true;

        if (type == 'K') {

            x = 0; // 0
            y = 4; // 4
            String url = "https://www.iconpacks.net/icons/2/free-knight-helmet-icon-2751-thumb.png";
            image = new Image(url);
            avatar = new ImageView(image);
            avatar.setFitWidth(Sizes.knightSize);   // Set the width to the StackPane's size
            avatar.setFitHeight(Sizes.knightSize);  // Set the height to the StackPane's size
            avatar.setPreserveRatio(true); // Maintain the aspect ratio of the image

        } else if (type == 'W') {

            x = 14; // 14
            y = 2; // 2
            String url = "https://images.vexels.com/media/users/3/250608/isolated/preview/" +
                "b98ce648c18d0cd0251095ef8079fb02-purple-wizards-hat-color-stroke.png";
            image = new Image(url);
            avatar = new ImageView(image);
            avatar.setFitWidth(Sizes.wizardSize);   // Set the width to the StackPane's size
            avatar.setFitHeight(Sizes.wizardSize);  // Set the height to the StackPane's size
            avatar.setPreserveRatio(true); // Maintain the aspect ratio of the image

        } else if (type == 'S') {

            x = 14; // 14
            y = 6; // 6
            String url = "https://em-content.zobj.net/source/facebook/92/"
                + "crossed-swords_2694-fe0f.png";
            image = new Image(url);
            avatar = new ImageView(image);
            avatar.setFitWidth(Sizes.soldierSize);   // Set the width to the StackPane's size
            avatar.setFitHeight(Sizes.soldierSize);  // Set the height to the StackPane's size
            avatar.setPreserveRatio(true); // Maintain the aspect ratio of the image

        }

    }

}

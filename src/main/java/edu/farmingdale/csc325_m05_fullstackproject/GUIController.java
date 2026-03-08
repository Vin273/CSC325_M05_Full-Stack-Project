package edu.farmingdale.csc325_m05_fullstackproject;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.MenuBar;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;

public class GUIController {

    @FXML
    private Button addButton;

    @FXML
    private Button clearButton;

    @FXML
    private Button deleteButton;

    @FXML
    private TableColumn<?, ?> departmentTableColumn;

    @FXML
    private TextField departmentTextField;

    @FXML
    private Button editButton;

    @FXML
    private TableColumn<?, ?> emailTableColumn;

    @FXML
    private TextField emailTextField;

    @FXML
    private TableColumn<?, ?> firstnameTableColumn;

    @FXML
    private BorderPane guiPane;

    @FXML
    private TableColumn<?, ?> idTableColumn;

    @FXML
    private TextField idTextField;

    @FXML
    private TextField imageURLTextField;

    @FXML
    private TableColumn<?, ?> lastnameTableColumn;

    @FXML
    private TextField lastnameTextField;

    @FXML
    private TableColumn<?, ?> majorTableColumn;

    @FXML
    private TextField majorTextField;

    @FXML
    private MenuBar menuBar;

    @FXML
    private ImageView profilePicImageView;

    @FXML
    private TableView<?> tableView;

    @FXML
    private VBox vboxLeft;

    @FXML
    private VBox vboxRight1;

    @FXML
    private VBox vboxRight2;

    @FXML
    public void initialize() {
        setDefaultPic();
    }

    private void setDefaultPic() {
        Image image = new Image("/placeholder-dummy-pic.png");
        profilePicImageView.setImage(image);
    }

}

module ec.edu.espoch.listacircularfx {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.listacircularfx to javafx.fxml;
    opens ec.edu.espoch.listacircularfx.controller to javafx.fxml;
    exports ec.edu.espoch.listacircularfx.controller;
    exports ec.edu.espoch.listacircularfx.model;
    exports ec.edu.espoch.listacircularfx.view;
    exports ec.edu.espoch.listacircularfx;
}

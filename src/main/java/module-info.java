module lk.ijse.gdse71.coursework.tictactoe {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.assignment.tictactoe.controller to javafx.fxml;
    exports com.assignment.tictactoe;

}
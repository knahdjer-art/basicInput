module com.practiceapp.basicinput {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens com.practiceapp.basicinput to javafx.fxml;
    exports com.practiceapp.basicinput;
}
module cl.welli.torneogo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.welli.torneogo to javafx.fxml;
    exports cl.welli.torneogo;
}
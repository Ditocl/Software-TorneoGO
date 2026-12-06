module cl.welli.torneogo {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.welli.torneogo to javafx.fxml;
    exports cl.welli.torneogo;
    exports cl.welli.torneogo.repository;
    opens cl.welli.torneogo.repository to javafx.fxml;
}
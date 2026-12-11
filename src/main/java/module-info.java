module cl.duoc.ecocamping {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens cl.duoc.ecocamping to javafx.fxml;
    exports cl.duoc.ecocamping;
}
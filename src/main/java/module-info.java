module cl.fatstoregym.fatstoregym {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.fatstoregym.fatstoregym.controller to javafx.fxml;
    opens cl.fatstoregym.fatstoregym to javafx.fxml;
    exports cl.fatstoregym.fatstoregym;
}
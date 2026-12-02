module cl.trancesick.trancesick {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.trancesick.trancesick to javafx.fxml;
    opens cl.trancesick.trancesick.controller to javafx.fxml;

    exports cl.trancesick.trancesick;
}
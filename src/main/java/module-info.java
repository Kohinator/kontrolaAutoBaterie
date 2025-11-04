module cz.kohinator.kontrolaautobaterie {
    requires javafx.controls;
    requires javafx.fxml;


    opens cz.kohinator.kontrolaautobaterie to javafx.fxml;
    exports cz.kohinator.kontrolaautobaterie;
}
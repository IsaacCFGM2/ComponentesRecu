module com.mycompany.componentes {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.mycompany.componentes to javafx.fxml;
    exports com.mycompany.componentes;
}

package com.mycompany.componentes;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

public class PrimaryController {
    @FXML private VBox contenedor;
    @FXML
    private void initialize() {
        BotonPersonalizado boton1 = new BotonPersonalizado("Boton 1");
        contenedor.getChildren().add(boton1);
        TextFieldPersonalizado texto1 = new TextFieldPersonalizado("Texto");
        contenedor.getChildren().add(texto1);
    }
}

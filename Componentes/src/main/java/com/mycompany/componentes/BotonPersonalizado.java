/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.componentes;

import javafx.scene.control.Button;

/**
 *
 * @author admin
 */
public class BotonPersonalizado extends Button {
    public BotonPersonalizado(String texto) {
        super(texto);
        
        setOnMouseEntered(e -> {
            setStyle("-fx-background-color: blue; -fx-text-fill: white;");
        });
        
        setOnMouseExited(e -> {
            setStyle("-fx-background-color: lightgray;");
        });
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.listacircularfx.controller;

import ec.edu.espoch.listacircularfx.model.ListaCircular;
import ec.edu.espoch.listacircularfx.view.ListaCircularCanvas;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;

/**
 *
 * @author Admin
 */
public class ListaCircularController {
    @FXML
    private TextField txtValue;

    @FXML
    private Label lblEstado;

    @FXML
    private StackPane canvasHolder;

    private ListaCircular lista;
    private ListaCircularCanvas canvas;

    @FXML
    private void initialize() {
        lista = new ListaCircular();

        canvas = new ListaCircularCanvas();
        canvasHolder.getChildren().add(canvas);

        lblEstado.setText("Lista circular vacía");
        actualizarVista();
    }

    
    @FXML
    private void insertarInicio(ActionEvent event) {
        try {
            int valor = Integer.parseInt(txtValue.getText());
            lista.insertarInicio(valor);
            lblEstado.setText("Insertado al inicio: " + valor);
            txtValue.clear();
            actualizarVista();
        } catch (NumberFormatException e) {
            lblEstado.setText("Ingrese un número válido");
        }
    }

   
    @FXML
    private void insertarFinal(ActionEvent event) {
        try {
            int valor = Integer.parseInt(txtValue.getText());
            lista.insertarFinal(valor);
            lblEstado.setText("Insertado al final: " + valor);
            txtValue.clear();
            actualizarVista();
        } catch (NumberFormatException e) {
            lblEstado.setText("Ingrese un número válido");
        }
    }

   
    @FXML
    private void eliminarInicio(ActionEvent event) {
        if (lista.estaVacia()) {
            lblEstado.setText("La lista está vacía");
            return;
        }

        lista.eliminarInicio();
        lblEstado.setText("Elemento eliminado del inicio");
        actualizarVista();
    }

   
    @FXML
    private void eliminarFinal(ActionEvent event) {
        if (lista.estaVacia()) {
            lblEstado.setText("La lista está vacía");
            return;
        }

        lista.eliminarFinal();
        lblEstado.setText("Elemento eliminado del final");
        actualizarVista();
    }

    
    @FXML
    private void buscar(ActionEvent event) {
        try {
            int valor = Integer.parseInt(txtValue.getText());

            boolean encontrado = lista.buscar(valor);

            if (encontrado) {
                lblEstado.setText("Valor encontrado: " + valor);
            } else {
                lblEstado.setText("Valor NO encontrado: " + valor);
            }

            canvas.setHighlightValue(valor);
            canvas.render();

        } catch (NumberFormatException e) {
            lblEstado.setText("Ingrese un número válido");
        }
    }

    
    @FXML
    private void actualizarVista() {
        canvas.setValues(lista.toList());
        canvas.clearHighlight();
        canvas.render();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.listacircularfx.model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Admin
 */
public class ListaCircular {
    private Node head;
    private Node tail;

    /* INSERTAR AL INICIO */
    public void insertarInicio(int valor) {
        Node nuevo = new Node(valor);

        if (head == null) {
            head = tail = nuevo;
            nuevo.next = nuevo; // círculo
        } else {
            nuevo.next = head;
            tail.next = nuevo;
            head = nuevo;
        }
    }

    /* INSERTAR AL FINAL */
    public void insertarFinal(int valor) {
        Node nuevo = new Node(valor);

        if (head == null) {
            head = tail = nuevo;
            nuevo.next = nuevo;
        } else {
            nuevo.next = head;
            tail.next = nuevo;
            tail = nuevo;
        }
    }

    /* ELIMINAR INICIO */
    public void eliminarInicio() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            head = head.next;
            tail.next = head;
        }
    }

    /* ELIMINAR FINAL */
    public void eliminarFinal() {
        if (head == null) return;

        if (head == tail) {
            head = tail = null;
        } else {
            Node aux = head;
            while (aux.next != tail) {
                aux = aux.next;
            }
            aux.next = head;
            tail = aux;
        }
    }

    /* BUSCAR */
    public boolean buscar(int valor) {
        if (head == null) return false;

        Node aux = head;
        do {
            if (aux.dato == valor) return true;
            aux = aux.next;
        } while (aux != head);

        return false;
    }

    /* PARA EL CANVAS */
    public List<Integer> toList() {
        List<Integer> datos = new ArrayList<>();
        if (head == null) return datos;

        Node aux = head;
        do {
            datos.add(aux.dato);
            aux = aux.next;
        } while (aux != head);

        return datos;
    }

    public boolean estaVacia() {
        return head == null;
    }
}

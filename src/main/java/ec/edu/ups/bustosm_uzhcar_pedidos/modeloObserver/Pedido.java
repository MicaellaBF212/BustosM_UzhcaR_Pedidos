/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.bustosm_uzhcar_pedidos.modeloObserver;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author DELL
 */
public class Pedido implements Sujeto{
    
    public static final String[] ESTADOS = {"Recibido", "En preparación", "En camino", "Entregado"};
    private String codigo;
    private String estadoActual;
    private List<Observer> listaObservadores;
    
    //intancias propias del pedido para guardar el historial
    private Cliente cliente;
    private Bodega bodega;
    private Repartidor repartidor;

    public Pedido(String codigo) {
        this.codigo = codigo;
        this.estadoActual = "Recibido";
        this.listaObservadores = new ArrayList<>();
        
        this.cliente = new Cliente();
        this.bodega = new Bodega();
        this.repartidor = new Repartidor();
        
        registrarObservador(this.cliente);
        registrarObservador(this.bodega);
        registrarObservador(this.repartidor);
    }

    @Override
    public void registrarObservador(Observer observador) {
        if (observador != null && !listaObservadores.contains(observador)){
            listaObservadores.add(observador);
        }
    }

    @Override
    public void eliminaarObservador(Observer observador) {
        listaObservadores.remove(observador);
    }

    @Override
    public void notificarObservador(String estado) {
        for (Observer observador : listaObservadores) {
            observador.actualizar(estado);
        }
    }
    
    
    public void cambiarEstado(String nuevoEstado){
        if(nuevoEstado != null && !this.estadoActual.equals(nuevoEstado)){
            this.estadoActual = nuevoEstado;
            notificarObservador(this.estadoActual);
        }
    }

    public boolean estaSuscrito(Observer observador){
        return listaObservadores.contains(observador);
    }

    public String getCodigo() {
        return codigo;
    }

    public String getEstadoActual() {
        return estadoActual;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Bodega getBodega() {
        return bodega;
    }

    public Repartidor getRepartidor() {
        return repartidor;
    }

    @Override
    public String toString() {
        return codigo;
    }

}

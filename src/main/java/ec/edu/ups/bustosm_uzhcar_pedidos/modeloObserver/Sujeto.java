/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.bustosm_uzhcar_pedidos.modeloObserver;

/**
 *
 * @author DELL
 */
public interface Sujeto {
    void registrarObservador(Observer observador);
    void eliminaarObservador(Observer observador);
    void notificarObservador(String estado);
}

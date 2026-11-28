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
public class Repartidor implements Observer{
    
    private List<String> historial;

    public Repartidor(){
        this.historial = new ArrayList<>();
    }
    
    @Override
    public void actualizar(String estado) {
        historial.add(estado);
    }
    
    public List<String> getHistorial(){
        return historial;
    }
}

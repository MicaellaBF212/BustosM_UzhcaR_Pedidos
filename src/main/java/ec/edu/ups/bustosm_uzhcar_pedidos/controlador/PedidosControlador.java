/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.bustosm_uzhcar_pedidos.controlador;

import ec.edu.ups.bustosm_uzhcar_pedidos.modeloObserver.Observer;
import ec.edu.ups.bustosm_uzhcar_pedidos.modeloObserver.Pedido;
import ec.edu.ups.bustosm_uzhcar_pedidos.vista.VistaPrincipal;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JCheckBox;

/**
 *
 * @author User
 */
public class PedidosControlador {
    
    private VistaPrincipal vista;
    private ArrayList<Pedido> pedidos;
    
    public PedidosControlador(VistaPrincipal vista){
        this.vista = vista;
        this.pedidos = new ArrayList<>();
        cargarPedidos();
        configurarEventosSeleccion();
        configurarEventosSuscripciones();
        configurarEventosActualizar();
        mostrarPedido();
               
    }
    
    private void cargarPedidos() {
        pedidos.add(new Pedido("PED-001"));
        pedidos.add(new Pedido("PED-002"));
        List<String> codigos = new ArrayList<>();
        for (Pedido p : pedidos) {
            codigos.add(p.getCodigo());
        }
        vista.cargarPedidos(codigos);
        vista.cargarEstados(Pedido.ESTADOS);
    }
    
    private Pedido getSeleccionado() {
        int indice = vista.getCmbSeleccionar().getSelectedIndex();
        if (indice < 0) {
            return null;
        }
        return pedidos.get(indice);
    }
    
    public void configurarEventosSeleccion() {
        vista.getCmbSeleccionar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mostrarPedido();
            }
        });
    }
    
    public void suscribir(Observer observador, JCheckBox casilla) {
        Pedido pedido = getSeleccionado();
        if (pedido == null) {
            return;
        }
        if (casilla.isSelected()) {
            pedido.registrarObservador(observador);
        } else {
            pedido.eliminaarObservador(observador);
        }
    }
    
    public void configurarEventosSuscripciones() {
        vista.getCbxCliente().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (getSeleccionado() != null) {
                    suscribir(getSeleccionado().getCliente(), vista.getCbxCliente());
                }
            }
        });
        vista.getCbxBodega().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (getSeleccionado() != null) {
                    suscribir(getSeleccionado().getBodega(), vista.getCbxBodega());
                }
            }
        });
        vista.getCbxRepartidor().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (getSeleccionado() != null) {
                    suscribir(getSeleccionado().getRepartidor(), vista.getCbxRepartidor());
                }
            }
        });
    }
    
    public void actualizarEstado() {
        Pedido pedido = getSeleccionado();
        if (pedido == null) {
            return;
        }
        String nuevoEstado = (String) vista.getCmbNuevoEstado().getSelectedItem();
        pedido.cambiarEstado(nuevoEstado);
        mostrarPedido();
    }
    
    public void configurarEventosActualizar() {
        vista.getBtnActualizarPedido().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarEstado();
            }
        });
    }
    
    public void mostrarPedido() {
        Pedido p = getSeleccionado();
        if (p == null) {
            return;
        }
        vista.getTxtEstadoActual().setText(p.getEstadoActual());
        vista.setNombres(p.getCliente().getClass().getSimpleName(), p.getBodega().getClass().getSimpleName(), p.getRepartidor().getClass().getSimpleName());
        vista.getCbxCliente().setSelected(p.estaSuscrito(p.getCliente()));
        vista.getCbxBodega().setSelected(p.estaSuscrito(p.getBodega()));
        vista.getCbxRepartidor().setSelected(p.estaSuscrito(p.getRepartidor()));
        vista.cargarHistorial(vista.getTblCliente(), p.getCliente().getHistorial());
        vista.cargarHistorial(vista.getTblBodega(), p.getBodega().getHistorial());
        vista.cargarHistorial(vista.getTblRepartidor(), p.getRepartidor().getHistorial());
    }
}

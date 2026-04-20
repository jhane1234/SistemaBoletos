package app;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.HashMap;

public class SistemaBoletosUI extends JFrame {

    JComboBox<String> comboRutas;
    JTextField campoCedula;
    JTextField campoNombre;
    JTextField campoCantidad;
    JTextArea areaRegistro;

    JLabel lblVendidosQG, lblVendidosQC, lblVendidosQL;
    JLabel lblDisponiblesQG, lblDisponiblesQC, lblDisponiblesQL;
    JLabel lblTotalGeneral;

    Ruta r1 = new Ruta("QUITO - GUAYAQUIL", 10.50);
    Ruta r2 = new Ruta("QUITO - CUENCA", 12.75);
    Ruta r3 = new Ruta("QUITO - LOJA", 15.00);

    HashMap<String, Integer> registroClientes = new HashMap<>();
    double ingresosTotales = 0;

    public SistemaBoletosUI() {

        setTitle("Sistema de Venta de Pasajes");
        setSize(750, 580);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel panelDatos = new JPanel(new GridLayout(5, 2, 8, 8));

        panelDatos.add(new JLabel("Seleccione Ruta:"));
        comboRutas = new JComboBox<>();
        comboRutas.addItem(r1.nombre);
        comboRutas.addItem(r2.nombre);
        comboRutas.addItem(r3.nombre);
        panelDatos.add(comboRutas);

        panelDatos.add(new JLabel("Cédula:"));
        campoCedula = new JTextField();
        panelDatos.add(campoCedula);

        panelDatos.add(new JLabel("Nombre:"));
        campoNombre = new JTextField();
        panelDatos.add(campoNombre);

        panelDatos.add(new JLabel("Cantidad de boletos:"));
        campoCantidad = new JTextField();
        panelDatos.add(campoCantidad);

        JButton btnComprar = new JButton("Procesar Compra");
        JButton btnLimpiar = new JButton("Limpiar Campos");

        panelDatos.add(btnComprar);
        panelDatos.add(btnLimpiar);

        add(panelDatos, BorderLayout.NORTH);

        areaRegistro = new JTextArea();
        areaRegistro.setEditable(false);
        add(new JScrollPane(areaRegistro), BorderLayout.CENTER);

        JPanel panelInfo = new JPanel(new GridLayout(7, 1));

        lblVendidosQG = new JLabel();
        lblVendidosQC = new JLabel();
        lblVendidosQL = new JLabel();

        lblDisponiblesQG = new JLabel();
        lblDisponiblesQC = new JLabel();
        lblDisponiblesQL = new JLabel();

        lblTotalGeneral = new JLabel();

        panelInfo.add(lblVendidosQG);
        panelInfo.add(lblVendidosQC);
        panelInfo.add(lblVendidosQL);
        panelInfo.add(lblDisponiblesQG);
        panelInfo.add(lblDisponiblesQC);
        panelInfo.add(lblDisponiblesQL);
        panelInfo.add(lblTotalGeneral);

        add(panelInfo, BorderLayout.SOUTH);

        actualizarVista();

        btnComprar.addActionListener(this::procesarCompra);
        btnLimpiar.addActionListener(e -> limpiarCampos());

        setVisible(true);
    }

    public void procesarCompra(ActionEvent e) {

        String cedula = campoCedula.getText().trim();
        String nombre = campoNombre.getText().trim();
        String textoCantidad = campoCantidad.getText().trim();

        if (cedula.isEmpty() || nombre.isEmpty() || textoCantidad.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }

        int cantidadBoletos;

        try {
            cantidadBoletos = Integer.parseInt(textoCantidad);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ingrese un número válido");
            return;
        }

        if (cantidadBoletos < 1 || cantidadBoletos > 5) {
            JOptionPane.showMessageDialog(this, "Máximo 5 boletos por compra");
            return;
        }

        int yaComprados = registroClientes.getOrDefault(cedula, 0);

        if (yaComprados + cantidadBoletos > 5) {
            JOptionPane.showMessageDialog(this, "Límite total por cédula excedido");
            return;
        }

        Ruta ruta = obtenerRuta();

        if (ruta.vendidos + cantidadBoletos > 20) {
            JOptionPane.showMessageDialog(this, "No hay suficientes asientos");
            return;
        }

        double pago = cantidadBoletos * ruta.precio;

        ruta.vendidos += cantidadBoletos;
        registroClientes.put(cedula, yaComprados + cantidadBoletos);
        ingresosTotales += pago;

        areaRegistro.append(
                "Ruta: " + ruta.nombre +
                        " | Boletos: " + cantidadBoletos +
                        " | Cliente: " + nombre +
                        " | Total: $" + String.format("%.2f", pago) + "\n"
        );

        actualizarVista();
        limpiarCampos();
    }

    public Ruta obtenerRuta() {
        String seleccion = comboRutas.getSelectedItem().toString();

        if (seleccion.equals(r1.nombre)) return r1;
        if (seleccion.equals(r2.nombre)) return r2;
        return r3;
    }

    public void actualizarVista() {
        lblVendidosQG.setText("Vendidos Q-G: " + r1.vendidos);
        lblVendidosQC.setText("Vendidos Q-C: " + r2.vendidos);
        lblVendidosQL.setText("Vendidos Q-L: " + r3.vendidos);

        lblDisponiblesQG.setText("Disponibles Q-G: " + r1.getRestantes());
        lblDisponiblesQC.setText("Disponibles Q-C: " + r2.getRestantes());
        lblDisponiblesQL.setText("Disponibles Q-L: " + r3.getRestantes());

        lblTotalGeneral.setText("Total recaudado: $" + String.format("%.2f", ingresosTotales));
    }

    public void limpiarCampos() {
        campoCedula.setText("");
        campoNombre.setText("");
        campoCantidad.setText("");
    }
}
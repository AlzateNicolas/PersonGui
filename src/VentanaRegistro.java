// Archivo: VentanaRegistro.java
// Esta clase contiene toda la interfaz gráfica con nuevas funcionalidades

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.util.ArrayList;
import java.io.*;

public class VentanaRegistro extends JFrame {
    // Lista para almacenar las personas
    private ArrayList<Persona> listaPersonas;

    // Componentes de la interfaz
    private JTextField txtNombre, txtApellido, txtBuscar;
    private JComboBox<String> cboGenero;
    private JButton btnAgregar, btnEliminar, btnEditar, btnLimpiar, btnGuardar, btnCargar;
    private JTable tabla;
    private DefaultTableModel modeloTabla;
    private TableRowSorter<DefaultTableModel> sorter;

    // Variable para saber si estamos editando
    private boolean modoEdicion = false;
    private int filaEditando = -1;

    // Nombre del archivo donde se guardarán los datos
    private static final String ARCHIVO_DATOS = "personas.txt";

    public VentanaRegistro() {
        // Inicializar la lista de personas
        listaPersonas = new ArrayList<>();

        // Configuración de la ventana principal
        setTitle("Sistema de Registro de Personas");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Crear los paneles
        JPanel panelFormulario = crearPanelFormulario();
        add(panelFormulario, BorderLayout.NORTH);

        JPanel panelTabla = crearPanelTabla();
        add(panelTabla, BorderLayout.CENTER);

        JPanel panelBotones = crearPanelBotones();
        add(panelBotones, BorderLayout.SOUTH);

        // Cargar datos automáticamente al iniciar
        cargarDatos();
    }

    private JPanel crearPanelFormulario() {
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10),
                BorderFactory.createTitledBorder("Datos de la Persona")
        ));

        // Panel de campos
        JPanel panel = new JPanel(new GridLayout(3, 2, 10, 10));

        // Campo Nombre
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(20);
        panel.add(txtNombre);

        // Campo Apellido
        panel.add(new JLabel("Apellido:"));
        txtApellido = new JTextField(20);
        panel.add(txtApellido);

        // Campo Género
        panel.add(new JLabel("Género:"));
        String[] generos = {"Seleccione...", "Masculino", "Femenino", "Otro"};
        cboGenero = new JComboBox<>(generos);
        panel.add(cboGenero);

        panelPrincipal.add(panel, BorderLayout.CENTER);

        // Panel de búsqueda
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.add(new JLabel("Buscar:"));
        txtBuscar = new JTextField(20);
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                buscarPersona();
            }
        });
        panelBusqueda.add(txtBuscar);

        panelPrincipal.add(panelBusqueda, BorderLayout.SOUTH);

        return panelPrincipal;
    }

    private JPanel crearPanelTabla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(0, 10, 10, 10),
                BorderFactory.createTitledBorder("Personas Registradas")
        ));

        // Crear modelo de tabla
        String[] columnas = {"Nombre", "Apellido", "Género"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Hacer celdas no editables
            }
        };

        // Crear tabla
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.getTableHeader().setReorderingAllowed(false);

        // Configurar el filtro de búsqueda
        sorter = new TableRowSorter<>(modeloTabla);
        tabla.setRowSorter(sorter);

        // Agregar scroll a la tabla
        JScrollPane scrollPane = new JScrollPane(tabla);
        panel.add(scrollPane, BorderLayout.CENTER);

        return panel;
    }

    private JPanel crearPanelBotones() {
        JPanel panel = new JPanel(new GridLayout(2, 3, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Botón Agregar
        btnAgregar = new JButton("Agregar Persona");
        btnAgregar.setBackground(new Color(76, 175, 80));
        btnAgregar.setForeground(Color.WHITE);
        btnAgregar.setFocusPainted(false);
        btnAgregar.addActionListener(e -> agregarPersona());
        panel.add(btnAgregar);

        // Botón Editar
        btnEditar = new JButton("Editar Seleccionado");
        btnEditar.setBackground(new Color(33, 150, 243));
        btnEditar.setForeground(Color.WHITE);
        btnEditar.setFocusPainted(false);
        btnEditar.addActionListener(e -> editarPersona());
        panel.add(btnEditar);

        // Botón Eliminar
        btnEliminar = new JButton("Eliminar Seleccionado");
        btnEliminar.setBackground(new Color(244, 67, 54));
        btnEliminar.setForeground(Color.WHITE);
        btnEliminar.setFocusPainted(false);
        btnEliminar.addActionListener(e -> eliminarPersona());
        panel.add(btnEliminar);

        // Botón Limpiar Tabla
        btnLimpiar = new JButton("Limpiar Tabla");
        btnLimpiar.setBackground(new Color(255, 152, 0));
        btnLimpiar.setForeground(Color.WHITE);
        btnLimpiar.setFocusPainted(false);
        btnLimpiar.addActionListener(e -> limpiarTabla());
        panel.add(btnLimpiar);

        // Botón Guardar
        btnGuardar = new JButton("Guardar Datos");
        btnGuardar.setBackground(new Color(103, 58, 183));
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setFocusPainted(false);
        btnGuardar.addActionListener(e -> guardarDatos());
        panel.add(btnGuardar);

        // Botón Cargar
        btnCargar = new JButton("Cargar Datos");
        btnCargar.setBackground(new Color(0, 150, 136));
        btnCargar.setForeground(Color.WHITE);
        btnCargar.setFocusPainted(false);
        btnCargar.addActionListener(e -> cargarDatos());
        panel.add(btnCargar);

        return panel;
    }

    private void agregarPersona() {
        // Si estamos en modo edición, guardar los cambios
        if (modoEdicion) {
            guardarEdicion();
            return;
        }

        // Obtener valores de los campos
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String genero = (String) cboGenero.getSelectedItem();

        // Validar que los campos no estén vacíos
        if (nombre.isEmpty() || apellido.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, complete todos los campos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (genero.equals("Seleccione...")) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, seleccione un género",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Crear objeto Persona
        Persona nuevaPersona = new Persona(nombre, apellido, genero);

        // Agregar a la lista
        listaPersonas.add(nuevaPersona);

        // Agregar fila a la tabla
        Object[] fila = {nombre, apellido, genero};
        modeloTabla.addRow(fila);

        // Limpiar campos
        limpiarCampos();

        JOptionPane.showMessageDialog(this,
                "Persona agregada exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void editarPersona() {
        int filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, seleccione una persona para editar",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Convertir la fila visual a la fila del modelo (importante para el filtro)
        int filaModelo = tabla.convertRowIndexToModel(filaSeleccionada);

        // Cargar datos en los campos
        txtNombre.setText((String) modeloTabla.getValueAt(filaModelo, 0));
        txtApellido.setText((String) modeloTabla.getValueAt(filaModelo, 1));
        cboGenero.setSelectedItem((String) modeloTabla.getValueAt(filaModelo, 2));

        // Activar modo edición
        modoEdicion = true;
        filaEditando = filaModelo;

        // Cambiar texto del botón
        btnAgregar.setText("Guardar Cambios");
        btnAgregar.setBackground(new Color(255, 193, 7));

        // Deshabilitar botones
        btnEditar.setEnabled(false);
        btnEliminar.setEnabled(false);
    }

    private void guardarEdicion() {
        // Obtener valores de los campos
        String nombre = txtNombre.getText().trim();
        String apellido = txtApellido.getText().trim();
        String genero = (String) cboGenero.getSelectedItem();

        // Validar que los campos no estén vacíos
        if (nombre.isEmpty() || apellido.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, complete todos los campos",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (genero.equals("Seleccione...")) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, seleccione un género",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Actualizar en la lista
        Persona persona = listaPersonas.get(filaEditando);
        persona.setNombre(nombre);
        persona.setApellido(apellido);
        persona.setGenero(genero);

        // Actualizar en la tabla
        modeloTabla.setValueAt(nombre, filaEditando, 0);
        modeloTabla.setValueAt(apellido, filaEditando, 1);
        modeloTabla.setValueAt(genero, filaEditando, 2);

        // Desactivar modo edición
        modoEdicion = false;
        filaEditando = -1;

        // Restaurar botón
        btnAgregar.setText("Agregar Persona");
        btnAgregar.setBackground(new Color(76, 175, 80));

        // Habilitar botones
        btnEditar.setEnabled(true);
        btnEliminar.setEnabled(true);

        // Limpiar campos
        limpiarCampos();

        JOptionPane.showMessageDialog(this,
                "Persona actualizada exitosamente",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarPersona() {
        int filaSeleccionada = tabla.getSelectedRow();

        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this,
                    "Por favor, seleccione una persona para eliminar",
                    "Advertencia",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Convertir la fila visual a la fila del modelo
        int filaModelo = tabla.convertRowIndexToModel(filaSeleccionada);

        // Confirmar eliminación
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar esta persona?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            // Eliminar de la lista
            listaPersonas.remove(filaModelo);

            // Eliminar de la tabla
            modeloTabla.removeRow(filaModelo);

            JOptionPane.showMessageDialog(this,
                    "Persona eliminada exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void limpiarTabla() {
        if (modeloTabla.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "La tabla ya está vacía",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Está seguro de eliminar TODAS las personas?\nEsta acción no se puede deshacer.",
                "Confirmar limpieza",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (respuesta == JOptionPane.YES_OPTION) {
            // Limpiar lista
            listaPersonas.clear();

            // Limpiar tabla
            modeloTabla.setRowCount(0);

            JOptionPane.showMessageDialog(this,
                    "Tabla limpiada exitosamente",
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void buscarPersona() {
        String textoBusqueda = txtBuscar.getText().trim();

        if (textoBusqueda.isEmpty()) {
            sorter.setRowFilter(null); // Mostrar todos
        } else {
            // Filtrar por nombre o apellido
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + textoBusqueda));
        }
    }

    private void guardarDatos() {
        try {
            FileWriter fw = new FileWriter(ARCHIVO_DATOS);
            BufferedWriter bw = new BufferedWriter(fw);

            // Escribir cada persona en una línea
            for (Persona persona : listaPersonas) {
                bw.write(persona.toCSV());
                bw.newLine();
            }

            bw.close();

            JOptionPane.showMessageDialog(this,
                    "Datos guardados exitosamente en " + ARCHIVO_DATOS,
                    "Éxito",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar los datos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cargarDatos() {
        File archivo = new File(ARCHIVO_DATOS);

        if (!archivo.exists()) {
            return; // No hay archivo para cargar
        }

        try {
            FileReader fr = new FileReader(ARCHIVO_DATOS);
            BufferedReader br = new BufferedReader(fr);

            // Limpiar datos actuales
            listaPersonas.clear();
            modeloTabla.setRowCount(0);

            String linea;
            while ((linea = br.readLine()) != null) {
                Persona persona = Persona.fromCSV(linea);
                if (persona != null) {
                    listaPersonas.add(persona);
                    Object[] fila = {persona.getNombre(), persona.getApellido(), persona.getGenero()};
                    modeloTabla.addRow(fila);
                }
            }

            br.close();

            if (listaPersonas.size() > 0) {
                JOptionPane.showMessageDialog(this,
                        "Se cargaron " + listaPersonas.size() + " personas",
                        "Éxito",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Error al cargar los datos: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        cboGenero.setSelectedIndex(0);
        txtNombre.requestFocus();
    }

    public ArrayList<Persona> getListaPersonas() {
        return listaPersonas;
    }
}
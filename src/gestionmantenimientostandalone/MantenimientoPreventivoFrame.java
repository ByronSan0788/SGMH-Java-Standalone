package gestionmantenimientostandalone;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Component;
import java.awt.GridLayout;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Clase que representa la ventana del módulo de mantenimiento preventivo
 * del Sistema de Gestión de Mantenimiento Hospitalario.
 */
public class MantenimientoPreventivoFrame extends JFrame {

    // Paneles principales de la ventana
    private JPanel panelPrincipal;
    private JPanel panelSidebar;
    private JPanel panelContenido;
    private DefaultTableModel modeloTabla;
    private JLabel valorProgramados, valorMes, valorVencidos, valorCompletados;

    // Reglas de negocio de esta versión demostrativa.
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter
            .ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final int DURACION_MAXIMA = 24;
    private static final int NOMBRE_MINIMO = 3;
    private static final int NOMBRE_MAXIMO = 60;

    // Datos de ejemplo y nuevos registros durante la ejecución de la aplicación.
    // La lista se conserva al navegar entre ventanas, no al cerrar el programa.
    private static final List<Mantenimiento> REGISTROS = new ArrayList<>();
    static {
        REGISTROS.add(new Mantenimiento("MP-001", "Monitor de signos vitales", "02/04/2026", "Carlos Ruiz", null, "Programado"));
        REGISTROS.add(new Mantenimiento("MP-002", "Ventilador mecánico", "05/04/2026", "Laura Gómez", null, "En proceso"));
        REGISTROS.add(new Mantenimiento("MP-003", "Bomba de infusión", "08/04/2026", "Andrés León", null, "Completado"));
        REGISTROS.add(new Mantenimiento("MP-004", "Electrocardiógrafo", "10/04/2026", "Diana Torres", null, "Vencido"));
    }

    private static class Mantenimiento {
        final String codigo, equipo, fecha, responsable, estado;
        final Integer duracion;

        Mantenimiento(String codigo, String equipo, String fecha, String responsable,
                      Integer duracion, String estado) {
            this.codigo = codigo;
            this.equipo = equipo;
            this.fecha = fecha;
            this.responsable = responsable;
            this.duracion = duracion;
            this.estado = estado;
        }
    }

    /**
     * Constructor de la ventana MantenimientoPreventivoFrame.
     */
    public MantenimientoPreventivoFrame() {
        inicializarComponentes();
    }

    /**
     * Método encargado de construir la interfaz del módulo.
     */
    private void inicializarComponentes() {
        // Configuración general de la ventana
        setTitle("Mantenimiento Preventivo - Gestión de Mantenimiento");
        setSize(1366, 768);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Panel principal
        panelPrincipal = new JPanel();
        panelPrincipal.setLayout(null);
        panelPrincipal.setBackground(new Color(243, 244, 246));
        add(panelPrincipal);

        // =========================
        // SIDEBAR IZQUIERDO
        // =========================
        panelSidebar = new JPanel();
        panelSidebar.setLayout(null);
        panelSidebar.setBounds(0, 0, 235, 768);
        panelSidebar.setBackground(new Color(10, 21, 47));
        panelPrincipal.add(panelSidebar);

        JLabel lblGestion = new JLabel("Gestión de");
        lblGestion.setBounds(12, 18, 150, 30);
        lblGestion.setForeground(Color.WHITE);
        lblGestion.setFont(new Font("Arial", Font.BOLD, 24));
        panelSidebar.add(lblGestion);

        JLabel lblMantenimiento = new JLabel("Mantenimiento");
        lblMantenimiento.setBounds(12, 48, 190, 32);
        lblMantenimiento.setForeground(new Color(255, 107, 0));
        lblMantenimiento.setFont(new Font("Arial", Font.BOLD, 24));
        panelSidebar.add(lblMantenimiento);

        // Dashboard
        JLabel lblDashboard = crearItemMenu("Dashboard", 108);
        lblDashboard.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                DashboardFrame ventana = new DashboardFrame();
                ventana.setVisible(true);
                dispose();
            }
        });
        panelSidebar.add(lblDashboard);

        // Órdenes de Trabajo
        JLabel lblOrdenes = crearItemMenu("Órdenes de Trabajo", 160);
        lblOrdenes.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                OrdenesTrabajoFrame ventana = new OrdenesTrabajoFrame();
                ventana.setVisible(true);
                dispose();
            }
        });
        panelSidebar.add(lblOrdenes);

        // Opción activa
        panelSidebar.add(crearItemActivo("Mantenimiento Preventivo", 212));

        // Inventario de Equipos
        JLabel lblInventario = crearItemMenu("Inventario de Equipos", 264);
        lblInventario.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                InventarioEquiposFrame ventana = new InventarioEquiposFrame();
                ventana.setVisible(true);
                dispose();
            }
        });
        panelSidebar.add(lblInventario);

        // Personal Técnico
        JLabel lblPersonal = crearItemMenu("Personal Técnico", 316);
        lblPersonal.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                PersonalTecnicoFrame ventana = new PersonalTecnicoFrame();
                ventana.setVisible(true);
                dispose();
            }
        });
        panelSidebar.add(lblPersonal);

        // Reportes
        JLabel lblReportes = crearItemMenu("Reportes", 368);
        lblReportes.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                ReportesFrame ventana = new ReportesFrame();
                ventana.setVisible(true);
                dispose();
            }
        });
        panelSidebar.add(lblReportes);

        // Cerrar sesión
        JLabel lblCerrarSesion = crearItemMenu("Cerrar Sesión", 420);
        lblCerrarSesion.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                LoginFrame login = new LoginFrame();
                login.setVisible(true);
                dispose();
            }
        });
        panelSidebar.add(lblCerrarSesion);

        // =========================
        // CONTENIDO DERECHO
        // =========================
        panelContenido = new JPanel();
        panelContenido.setLayout(null);
        panelContenido.setBounds(235, 0, 1131, 768);
        panelContenido.setBackground(new Color(243, 244, 246));
        panelPrincipal.add(panelContenido);

        JLabel lblTitulo = new JLabel("Mantenimiento Preventivo");
        lblTitulo.setBounds(28, 18, 400, 35);
        lblTitulo.setForeground(new Color(10, 21, 47));
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 26));
        panelContenido.add(lblTitulo);

        JPanel panelUsuario = new JPanel();
        panelUsuario.setLayout(null);
        panelUsuario.setBounds(850, 20, 210, 34);
        panelUsuario.setBackground(Color.WHITE);
        panelUsuario.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1, true));
        panelContenido.add(panelUsuario);

        JLabel lblUsuario = new JLabel("Usuario: Administrador");
        lblUsuario.setBounds(12, 6, 190, 20);
        lblUsuario.setFont(new Font("Arial", Font.PLAIN, 14));
        panelUsuario.add(lblUsuario);

        // Indicadores calculados a partir de los registros en memoria.
        valorProgramados = agregarTarjetaResumen("Programados", 28, 80, 250);
        valorMes = agregarTarjetaResumen("Este mes", 288, 80, 250);
        valorVencidos = agregarTarjetaResumen("Vencidos", 548, 80, 250);
        valorCompletados = agregarTarjetaResumen("Completados", 808, 80, 245);

        // Tabla de consulta no editable y con desplazamiento vertical.
        JPanel panelTabla = new JPanel(null);
        panelTabla.setBounds(28, 200, 1025, 480);
        panelTabla.setBackground(Color.WHITE);
        panelTabla.setBorder(BorderFactory.createLineBorder(new Color(225, 225, 225)));
        panelContenido.add(panelTabla);

        JLabel lblSubtitulo = new JLabel("Mantenimientos programados");
        lblSubtitulo.setBounds(22, 18, 400, 30);
        lblSubtitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblSubtitulo.setForeground(new Color(10, 21, 47));
        panelTabla.add(lblSubtitulo);

        JButton btnProgramar = new JButton("Programar mantenimiento");
        btnProgramar.setBounds(760, 17, 240, 36);
        btnProgramar.setBackground(new Color(255, 107, 0));
        btnProgramar.setForeground(Color.WHITE);
        btnProgramar.setFont(new Font("Arial", Font.BOLD, 14));
        btnProgramar.setFocusPainted(false);
        btnProgramar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnProgramar.addActionListener(e -> mostrarFormulario());
        panelTabla.add(btnProgramar);

        modeloTabla = new DefaultTableModel(new String[]{"Código", "Equipo", "Fecha",
            "Responsable", "Horas", "Estado"}, 0) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        JTable tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("Arial", Font.PLAIN, 14));
        tabla.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));
        tabla.setRowHeight(42);
        tabla.setShowVerticalLines(false);
        tabla.setGridColor(new Color(230, 230, 230));
        int[] anchos = {90, 270, 110, 200, 65, 150};
        for (int i = 0; i < anchos.length; i++) {
            tabla.getColumnModel().getColumn(i).setPreferredWidth(anchos[i]);
        }
        tabla.getColumnModel().getColumn(5).setCellRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object valor,
                    boolean seleccionado, boolean foco, int fila, int columna) {
                super.getTableCellRendererComponent(t, valor, seleccionado, foco, fila, columna);
                setHorizontalAlignment(SwingConstants.CENTER);
                setFont(new Font("Arial", Font.BOLD, 12));
                if (!seleccionado) {
                    switch (String.valueOf(valor)) {
                        case "Programado":
                            setBackground(new Color(252, 243, 207)); setForeground(new Color(180, 120, 0)); break;
                        case "En proceso":
                            setBackground(new Color(214, 234, 248)); setForeground(new Color(0, 51, 204)); break;
                        case "Completado":
                            setBackground(new Color(213, 245, 227)); setForeground(new Color(0, 102, 51)); break;
                        default:
                            setBackground(new Color(248, 215, 218)); setForeground(new Color(153, 0, 0));
                    }
                }
                return this;
            }
        });
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBounds(22, 70, 978, 355);
        panelTabla.add(scroll);

        JLabel nota = new JLabel("Versión de demostración: registros en memoria durante la ejecución.");
        nota.setBounds(22, 435, 950, 24);
        nota.setForeground(new Color(96, 105, 122));
        panelTabla.add(nota);
        actualizarListado();
    }

    /** Abre el formulario y conserva los datos escritos si hay un error. */
    private void mostrarFormulario() {
        String codigo = String.format("MP-%03d", REGISTROS.size() + 1);
        JComboBox<String> equipo = new JComboBox<>(new String[]{"Seleccione un equipo",
            "Monitor de signos vitales", "Ventilador mecánico", "Bomba de infusión", "Electrocardiógrafo"});
        JTextField fecha = new JTextField(20);
        JTextField responsable = new JTextField(20);
        JTextField duracion = new JTextField(20);
        JPanel formulario = new JPanel(new GridLayout(0, 2, 8, 10));
        formulario.add(new JLabel("Código:")); formulario.add(new JLabel(codigo));
        formulario.add(new JLabel("Equipo:")); formulario.add(equipo);
        formulario.add(new JLabel("Fecha (DD/MM/AAAA):")); formulario.add(fecha);
        formulario.add(new JLabel("Responsable (3 a 60 caracteres):")); formulario.add(responsable);
        formulario.add(new JLabel("Duración (1 a 24 horas enteras):")); formulario.add(duracion);
        formulario.add(new JLabel("Estado:")); formulario.add(new JLabel("Programado"));

        // Si la validación falla, se muestra el motivo y se vuelve al formulario.
        while (true) {
            int opcion = JOptionPane.showOptionDialog(this, formulario, "Programar mantenimiento preventivo",
                    JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null,
                    new Object[]{"Guardar mantenimiento", "Cancelar"}, "Guardar mantenimiento");
            if (opcion != 0) {
                return;
            }
            String error = validarDatos(equipo.getSelectedIndex(), fecha.getText(),
                    responsable.getText(), duracion.getText(), LocalDate.now());
            if (error != null) {
                JOptionPane.showMessageDialog(this, error, "Error de validación", JOptionPane.WARNING_MESSAGE);
                continue;
            }
            REGISTROS.add(new Mantenimiento(codigo, (String) equipo.getSelectedItem(),
                    fecha.getText().trim(), responsable.getText().trim(),
                    Integer.parseInt(duracion.getText().trim()), "Programado"));
            actualizarListado();
            JOptionPane.showMessageDialog(this, "Mantenimiento " + codigo + " registrado correctamente.",
                    "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
    }

    /** Devuelve el primer error encontrado o null cuando los datos son válidos. */
    static String validarDatos(int equipo, String fecha, String responsable, String duracion, LocalDate hoy) {
        fecha = fecha.trim();
        responsable = responsable.trim();
        duracion = duracion.trim();
        if (equipo <= 0 || fecha.isEmpty() || responsable.isEmpty() || duracion.isEmpty()) {
            return "Por favor complete todos los campos y seleccione un equipo.";
        }
        // El modo STRICT rechaza días y meses inexistentes, incluso en años bisiestos.
        LocalDate fechaProgramada;
        try {
            fechaProgramada = LocalDate.parse(fecha, FORMATO_FECHA);
        } catch (DateTimeParseException e) {
            return "Fecha inválida. Ingrese una fecha real con formato DD/MM/AAAA.";
        }
        if (fechaProgramada.isBefore(hoy)) {
            return "La fecha programada no puede ser anterior a la fecha actual.";
        }
        int longitud = responsable.codePointCount(0, responsable.length());
        if (longitud < NOMBRE_MINIMO || longitud > NOMBRE_MAXIMO) {
            return "El responsable debe contener entre 3 y 60 caracteres.";
        }
        // Admite letras Unicode, tildes, espacios, guiones y apóstrofos internos.
        if (!responsable.matches("[\\p{L}\\p{M}]+(?:[ '\u2019-][\\p{L}\\p{M}]+)*")) {
            return "El responsable solo puede contener letras, espacios, guiones o apóstrofos.";
        }
        if (!duracion.matches("-?[0-9]+")) {
            return "La duración debe ser un número entero de horas.";
        }
        try {
            int horas = Integer.parseInt(duracion);
            if (horas < 1 || horas > DURACION_MAXIMA) {
                return "La duración debe estar entre 1 y 24 horas.";
            }
        } catch (NumberFormatException e) {
            return "La duración debe estar entre 1 y 24 horas.";
        }
        return null;
    }

    /** Actualiza la tabla y los indicadores de este módulo. */
    private void actualizarListado() {
        modeloTabla.setRowCount(0);
        int programados = 0, mes = 0, vencidos = 0, completados = 0;
        LocalDate hoy = LocalDate.now();
        for (Mantenimiento m : REGISTROS) {
            LocalDate fecha = LocalDate.parse(m.fecha, FORMATO_FECHA);
            // Una programación pendiente pasa a vencida si su fecha ya transcurrió.
            String estado = m.estado;
            if (estado.equals("Programado") && fecha.isBefore(hoy)) {
                estado = "Vencido";
            }
            modeloTabla.addRow(new Object[]{m.codigo, m.equipo, m.fecha, m.responsable,
                m.duracion == null ? "—" : m.duracion, estado});
            if (estado.equals("Programado")) programados++;
            if (YearMonth.from(fecha).equals(YearMonth.from(hoy))) mes++;
            if (estado.equals("Vencido")) vencidos++;
            if (estado.equals("Completado")) completados++;
        }
        valorProgramados.setText(String.valueOf(programados));
        valorMes.setText(String.valueOf(mes));
        valorVencidos.setText(String.valueOf(vencidos));
        valorCompletados.setText(String.valueOf(completados));
    }

    /**
     * Crea una opción normal del menú lateral.
     */
    private JLabel crearItemMenu(String texto, int y) {
        JLabel item = new JLabel(texto);
        item.setBounds(24, y, 190, 28);
        item.setForeground(Color.WHITE);
        item.setFont(new Font("Arial", Font.PLAIN, 16));
        item.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return item;
    }

    /**
     * Crea la opción activa del menú lateral.
     */
    private JPanel crearItemActivo(String texto, int y) {
        JPanel itemActivo = new JPanel();
        itemActivo.setLayout(null);
        itemActivo.setBounds(10, y, 206, 42);
        itemActivo.setBackground(new Color(255, 107, 0));
        itemActivo.setBorder(BorderFactory.createEmptyBorder());

        JLabel lblTexto = new JLabel(texto);
        lblTexto.setBounds(14, 8, 190, 25);
        lblTexto.setForeground(Color.WHITE);
        lblTexto.setFont(new Font("Arial", Font.PLAIN, 16));
        itemActivo.add(lblTexto);

        return itemActivo;
    }

    /**
     * Crea una tarjeta de resumen.
     */
    private JLabel agregarTarjetaResumen(String titulo, int x, int y, int ancho) {
        JPanel tarjeta = new JPanel();
        tarjeta.setLayout(null);
        tarjeta.setBounds(x, y, ancho, 95);
        tarjeta.setBackground(Color.WHITE);
        tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230)),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel lblTitulo = new JLabel(titulo);
        lblTitulo.setBounds(18, 16, ancho - 30, 22);
        lblTitulo.setForeground(new Color(96, 105, 122));
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 12));
        tarjeta.add(lblTitulo);

        JLabel lblValor = new JLabel("0");
        lblValor.setBounds(18, 44, 80, 30);
        lblValor.setForeground(new Color(10, 21, 47));
        lblValor.setFont(new Font("Arial", Font.BOLD, 24));
        tarjeta.add(lblValor);

        panelContenido.add(tarjeta);
        return lblValor;
    }

    /**
     * Método principal para ejecutar la ventana de forma independiente.
     */
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            new MantenimientoPreventivoFrame().setVisible(true);
        });
    }
}
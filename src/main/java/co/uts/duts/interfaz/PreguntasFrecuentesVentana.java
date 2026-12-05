package co.uts.duts.interfaz;

import co.uts.duts.datos.texto.PreguntaFrecuenteArchivoRepository;
import co.uts.duts.novedades.PreguntaFrecuente;
import co.uts.duts.usuarios.Usuario;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.io.IOException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/** Vista de preguntas frecuentes y captura de nuevas preguntas para el administrador. */
public class PreguntasFrecuentesVentana extends JDialog {
    private static final Color COLOR_FONDO = new Color(245, 247, 242);
    private final Usuario usuario;
    private final PreguntaFrecuenteArchivoRepository repositorio = new PreguntaFrecuenteArchivoRepository();

    public static void abrir(JFrame padre, Usuario usuario) {
        new PreguntasFrecuentesVentana(padre, usuario).setVisible(true);
    }

    private PreguntasFrecuentesVentana(JFrame padre, Usuario usuario) {
        super(padre, "Preguntas frecuentes", true);
        this.usuario = usuario;
        initComponents();
        lista.setLayout(new BoxLayout(lista, BoxLayout.Y_AXIS));
        setLocationRelativeTo(padre);
        cargarPreguntas();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        etiquetaTitulo = new JLabel("Preguntas frecuentes", JLabel.CENTER);
        lista = new JPanel();
        scrollPreguntas = new JScrollPane();
        scrollPreguntas.setViewportView(lista);
        botonAgregar = new JButton("Agregar pregunta");
        botonCerrar = new JButton("Cerrar");
        panelAcciones = new JPanel();

        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(620, 500);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(COLOR_FONDO);
        panelAcciones.setBackground(COLOR_FONDO);
        scrollPreguntas.getViewport().setBackground(COLOR_FONDO);
        scrollPreguntas.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        etiquetaTitulo.setFont(new java.awt.Font("SansSerif", java.awt.Font.BOLD, 22));
        etiquetaTitulo.setForeground(new Color(52, 83, 31));
        etiquetaTitulo.setBorder(BorderFactory.createEmptyBorder(12, 12, 4, 12));
        lista.setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));
        lista.setBackground(COLOR_FONDO);
        botonAgregar.setBackground(new Color(52, 83, 31));
        botonAgregar.setForeground(Color.WHITE);
        botonAgregar.setVisible("ADMIN".equals(usuario.getRol()));
        botonAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonAgregarActionPerformed(evt);
            }
        });
        botonCerrar.setBackground(new Color(52, 83, 31));
        botonCerrar.setForeground(Color.WHITE);
        botonCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                botonCerrarActionPerformed(evt);
            }
        });
        panelAcciones.add(botonAgregar);
        panelAcciones.add(botonCerrar);
        panelAcciones.setBorder(BorderFactory.createEmptyBorder(0, 8, 10, 8));
        add(etiquetaTitulo, BorderLayout.NORTH);
        add(scrollPreguntas, BorderLayout.CENTER);
        add(panelAcciones, BorderLayout.SOUTH);
    }
    // </editor-fold>//GEN-END:initComponents

    private void botonAgregarActionPerformed(java.awt.event.ActionEvent evt) {
        agregarPregunta();
    }

    private void botonCerrarActionPerformed(java.awt.event.ActionEvent evt) {
        dispose();
    }

    private void cargarPreguntas() {
        lista.removeAll();
        try {
            List<PreguntaFrecuente> preguntas = repositorio.listar();
            

            if (preguntas.isEmpty()) {
                try {
                    repositorio.agregar(
                        "¿Qué son los DUTS?", 
                        "Son los incentivos y créditos institucionales otorgados por las UTS a través de la participación en eventos académicos, culturales y empresariales."
                    );
                    repositorio.agregar(
                        "¿Cómo me inscribo a un evento?", 
                        "Dirígete al apartado de 'Novedades' en tu menú principal, busca el evento de tu interés y haz clic en el botón 'Inscribirse'."
                    );
                    repositorio.agregar(
                        "¿Cómo puedo consultar mi extracto mensual?", 
                        "En la sección correspondiente de tu cuenta puedes seleccionar el mes y año deseado para generar un reporte detallado en formato de texto."
                    );
                    preguntas = repositorio.listar();
                } catch (Exception ex) {

                }
            }
            if (preguntas.isEmpty()) {
                JLabel vacio = new JLabel("Aún no se han agregado preguntas.");
                vacio.setAlignmentX(CENTER_ALIGNMENT);
                lista.add(Box.createVerticalStrut(18));
                lista.add(vacio);
            } else {
                for (PreguntaFrecuente pregunta : preguntas) {
                    JButton boton = new JButton("<html><div style='width:400px;padding:5px'><b>"
                            + escaparHtml(pregunta.getPregunta()) + "</b><br><span style='color:#52713e'>"
                            + "Presiona para ver la respuesta</span></div></html>");
                    boton.setHorizontalAlignment(JButton.LEFT);
                    boton.setBackground(COLOR_FONDO);
                    boton.setFocusPainted(false);
                    boton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                    boton.setBorder(BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(new Color(205, 216, 198), 1, true),
                            BorderFactory.createEmptyBorder(8, 12, 8, 12)));
                    boton.setAlignmentX(LEFT_ALIGNMENT);
                    boton.setMaximumSize(new Dimension(450, 64));
                    boton.addActionListener(event -> mostrarRespuesta(pregunta));
                    lista.add(boton);
                    lista.add(Box.createVerticalStrut(10));
                }
            }
        } catch (IOException ex) {
            mostrarError(ex);
        }
        lista.revalidate();
        lista.repaint();
    }

    private void mostrarRespuesta(PreguntaFrecuente pregunta) {
        JTextArea respuesta = new JTextArea(pregunta.getRespuesta(), 8, 42);
        respuesta.setEditable(false);
        respuesta.setLineWrap(true);
        respuesta.setWrapStyleWord(true);
        JOptionPane.showMessageDialog(this, new JScrollPane(respuesta), pregunta.getPregunta(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    private void agregarPregunta() {
        JTextArea pregunta = new JTextArea(3, 36);
        JTextArea respuesta = new JTextArea(7, 36);
        pregunta.setLineWrap(true);
        pregunta.setWrapStyleWord(true);
        respuesta.setLineWrap(true);
        respuesta.setWrapStyleWord(true);
        JPanel panel = new JPanel(new BorderLayout(6, 8));
        JPanel campos = new JPanel(new java.awt.GridLayout(0, 1, 4, 4));
        campos.add(new JLabel("Pregunta:"));
        campos.add(new JScrollPane(pregunta));
        campos.add(new JLabel("Respuesta:"));
        campos.add(new JScrollPane(respuesta));
        panel.add(campos, BorderLayout.CENTER);
        if (JOptionPane.showConfirmDialog(this, panel, "Agregar pregunta frecuente",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE) != JOptionPane.OK_OPTION) return;
        try {
            repositorio.agregar(pregunta.getText(), respuesta.getText());
            cargarPreguntas();
            JOptionPane.showMessageDialog(this, "Pregunta frecuente guardada en TXT.");
        } catch (IOException | IllegalArgumentException ex) {
            mostrarError(ex);
        }
    }

    private String escaparHtml(String texto) {
        return texto.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private void mostrarError(Exception ex) {
        JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonAgregar;
    private javax.swing.JButton botonCerrar;
    private javax.swing.JLabel etiquetaTitulo;
    private javax.swing.JPanel lista;
    private javax.swing.JScrollPane scrollPreguntas;
    private javax.swing.JPanel panelAcciones;
    // End of variables declaration//GEN-END:variables
}

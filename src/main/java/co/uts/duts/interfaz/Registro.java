/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package co.uts.duts.interfaz;


import co.uts.duts.datos.texto.EstudianteArchivoRepository;
import java.awt.Color;

public class Registro extends javax.swing.JFrame {

    public Registro() {
        initComponents();
        setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        etiquetaTitulo = new javax.swing.JLabel();
        etiquetaNombre = new javax.swing.JLabel();
        campoNombre = new javax.swing.JTextField();
        etiquetaCodigo = new javax.swing.JLabel();
        campoCodigo = new javax.swing.JTextField();
        etiquetaCorreo = new javax.swing.JLabel();
        campoCorreo = new javax.swing.JTextField();
        etiquetaContrasena = new javax.swing.JLabel();
        campoContrasena = new javax.swing.JPasswordField();
        etiquetaCarrera = new javax.swing.JLabel();
        campoCarrera = new javax.swing.JComboBox<>(new String[] {
            "Tecnología en Desarrollo de Sistemas Informáticos",
            "Tecnología en Gestión Empresarial",
            "Tecnología en Producción Industrial",
            "Tecnología en Gestión de Sistemas de Telecomunicaciones",
            "Tecnología en Implementación de Sistemas Electrónicos Industriales",
            "Ingeniería de Sistemas",
            "Ingeniería Industrial",
            "Ingeniería Electrónica",
            "Ingeniería Ambiental",
            "Ingeniería Electromecánica"
        });
        etiquetaSemestre = new javax.swing.JLabel();
        campoSemestre = new javax.swing.JComboBox<>();
        botonRegistrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("DUTS - Registro de estudiante");
        getContentPane().setBackground(new java.awt.Color(245, 247, 242));

        etiquetaTitulo.setFont(new java.awt.Font("SansSerif", 1, 24)); // NOI18N
        etiquetaTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        etiquetaTitulo.setText("Crear cuenta");

        etiquetaNombre.setText("Nombre completo");

        etiquetaCodigo.setText("Código estudiantil");

        etiquetaCorreo.setText("Correo electrónico");

        etiquetaContrasena.setText("Contraseña");
        etiquetaCarrera.setText("Programa académico");
        etiquetaSemestre.setText("Semestre");
        actualizarSemestres();
        campoCarrera.addActionListener(evt -> actualizarSemestres());

        botonRegistrar.setBackground(new java.awt.Color(52, 83, 31));
        botonRegistrar.setForeground(new java.awt.Color(255, 255, 255));
        botonRegistrar.setText("Registrarme");
        botonRegistrar.addActionListener(evt -> registrar());

        org.jdesktop.layout.GroupLayout layout = new org.jdesktop.layout.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(layout.createSequentialGroup()
                .add(45, 45, 45)
                .add(layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
                    .add(etiquetaTitulo, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .add(etiquetaNombre)
                    .add(campoNombre)
                    .add(etiquetaCodigo)
                    .add(campoCodigo)
                    .add(etiquetaCorreo)
                    .add(campoCorreo)
                    .add(etiquetaContrasena)
                    .add(campoContrasena)
                    .add(etiquetaCarrera)
                    .add(campoCarrera)
                    .add(etiquetaSemestre)
                    .add(campoSemestre)
                    .add(botonRegistrar, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, org.jdesktop.layout.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .add(45, 45, 45))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(org.jdesktop.layout.GroupLayout.LEADING)
            .add(layout.createSequentialGroup()
                .add(24, 24, 24)
                .add(etiquetaTitulo)
                .add(18, 18, 18)
                .add(etiquetaNombre)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(campoNombre, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 32, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(12, 12, 12)
                .add(etiquetaCodigo)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(campoCodigo, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 32, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(12, 12, 12)
                .add(etiquetaCorreo)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(campoCorreo, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 32, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(12, 12, 12)
                .add(etiquetaContrasena)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(campoContrasena, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 32, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(12, 12, 12)
                .add(etiquetaCarrera)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(campoCarrera, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 32, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(12, 12, 12)
                .add(etiquetaSemestre)
                .addPreferredGap(org.jdesktop.layout.LayoutStyle.RELATED)
                .add(campoSemestre, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 32, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .add(18, 18, 18)
                .add(botonRegistrar, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE, 40, org.jdesktop.layout.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void registrar() {
        String nombre = campoNombre.getText().trim();
        String codigo = campoCodigo.getText().trim();
        String correo = campoCorreo.getText().trim();
        String contrasena = new String(campoContrasena.getPassword());
        String carrera = (String) campoCarrera.getSelectedItem();
        int semestre = (Integer) campoSemestre.getSelectedItem();
        if (nombre.isEmpty() || codigo.isEmpty() || correo.isEmpty() || contrasena.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Completa todos los campos.", "Validación", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!correo.contains("@")) {
            javax.swing.JOptionPane.showMessageDialog(this, "Ingresa un correo válido.", "Validación", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            EstudianteArchivoRepository repositorio = new EstudianteArchivoRepository();
            if (repositorio.existeCorreoOCodigo(correo, codigo)) {
                javax.swing.JOptionPane.showMessageDialog(this, "El correo o código ya están registrados.", "Registro duplicado", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            repositorio.registrar(nombre, codigo, correo, contrasena, carrera, semestre);
            javax.swing.JOptionPane.showMessageDialog(this, "Cuenta creada. Ya puedes iniciar sesión.");
            dispose();
        } catch (java.io.IOException | IllegalArgumentException ex) {
            javax.swing.JOptionPane.showMessageDialog(this, "No se pudo guardar en el archivo: " + ex.getMessage(), "Error de archivo", javax.swing.JOptionPane.ERROR_MESSAGE);
        }
    }

    private void actualizarSemestres() {
        campoSemestre.removeAllItems();
        String programa = (String) campoCarrera.getSelectedItem();
        int primero = programa != null && programa.startsWith("Tecnología en ") ? 1 : 7;
        int ultimo = primero == 1 ? 6 : 10;
        for (int semestre = primero; semestre <= ultimo; semestre++) {
            campoSemestre.addItem(semestre);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton botonRegistrar;
    private javax.swing.JTextField campoCodigo;
    private javax.swing.JPasswordField campoContrasena;
    private javax.swing.JComboBox<String> campoCarrera;
    private javax.swing.JComboBox<Integer> campoSemestre;
    private javax.swing.JTextField campoCorreo;
    private javax.swing.JTextField campoNombre;
    private javax.swing.JLabel etiquetaCodigo;
    private javax.swing.JLabel etiquetaContrasena;
    private javax.swing.JLabel etiquetaCarrera;
    private javax.swing.JLabel etiquetaSemestre;
    private javax.swing.JLabel etiquetaCorreo;
    private javax.swing.JLabel etiquetaNombre;
    private javax.swing.JLabel etiquetaTitulo;
    // End of variables declaration//GEN-END:variables
}

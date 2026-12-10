package AgentAVIEW;

import AgentAMODEL.User;
import Utils.MessageUtils;
import co.edu.sena.exersiceagentea.persistence.UserFacade;

/**
 * Fecha: 10/12/2026
 * @author camilo
 * Objetivo: vista login 
 */
public class JFrameLogin extends javax.swing.JFrame {

    public JFrameLogin() {
        initComponents();
        getRootPane().setDefaultButton(jButtonLogin);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabelTitle = new javax.swing.JLabel();
        jLabelDocument = new javax.swing.JLabel();
        jTextFieldDocument = new javax.swing.JTextField();
        jLabelPassword = new javax.swing.JLabel();
        jPasswordField1 = new javax.swing.JPasswordField();
        jButtonLogin = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Iniciar sesión");

        jLabelTitle.setFont(new java.awt.Font("Showcard Gothic", 2, 14)); // NOI18N
        jLabelTitle.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabelTitle.setText("Inicio de sesión");

        jLabelDocument.setFont(new java.awt.Font("Showcard Gothic", 2, 14)); // NOI18N
        jLabelDocument.setText("Documento:");

        jLabelPassword.setFont(new java.awt.Font("Showcard Gothic", 2, 14)); // NOI18N
        jLabelPassword.setText("Contraseña:");

        jButtonLogin.setBackground(new java.awt.Color(255, 153, 51));
        jButtonLogin.setFont(new java.awt.Font("Showcard Gothic", 2, 14)); // NOI18N
        jButtonLogin.setText("Ingresar");
        jButtonLogin.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButtonLoginActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabelTitle, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabelDocument)
                    .addComponent(jTextFieldDocument, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabelPassword)
                    .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButtonLogin))
                .addGap(30, 30, 30))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(jLabelTitle)
                .addGap(12, 12, 12)
                .addComponent(jLabelDocument)
                .addGap(12, 12, 12)
                .addComponent(jTextFieldDocument, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jLabelPassword)
                .addGap(12, 12, 12)
                .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(jButtonLogin)
                .addGap(20, 20, 20))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void jButtonLoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButtonLoginActionPerformed
        ingresar();
    }//GEN-LAST:event_jButtonLoginActionPerformed

    private void ingresar() {
        String document = jTextFieldDocument.getText().trim();
        String password = String.valueOf(jPasswordField1.getPassword());

        if (document.isEmpty() || password.isEmpty()) {
            MessageUtils.getInstance().showError("Ingrese el documento y la contraseña");
            return;
        }

        try {
            User user = new UserFacade().login(Long.parseLong(document), password);
            if (user == null) {
                MessageUtils.getInstance().showError("Documento o contraseña incorrectos");
                return;
            }
            MenuNavegacion.abrir(new JFrameUser());
            dispose();
        } catch (NumberFormatException ex) {
            MessageUtils.getInstance().showError("El documento debe contener solo números");
        } catch (Exception | LinkageError ex) {
            MessageUtils.getInstance().showError("No fue posible iniciar sesión: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> new JFrameLogin().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButtonLogin;
    private javax.swing.JLabel jLabelDocument;
    private javax.swing.JLabel jLabelPassword;
    private javax.swing.JLabel jLabelTitle;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextFieldDocument;
    // End of variables declaration//GEN-END:variables
}

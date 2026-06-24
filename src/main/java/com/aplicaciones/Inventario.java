package com.aplicaciones;

import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
//author alexis

public class Inventario extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Inventario.class.getName());

    public Inventario(java.awt.Frame parent, boolean modal) {
        super(parent, modal);

        initComponents();
        this.setTitle("Sistema de Ventas e Inventario - Inventario");
        this.setLocationRelativeTo(null);
        //buscarProductos("");
        txtBuscar.setFocusable(false);
        btnNuevo.requestFocusInWindow();
        txtBuscar.setFocusable(true);
        tblProductos.getTableHeader().setReorderingAllowed(false);
        tblProductos.getTableHeader().setResizingAllowed(false);
        tblProductos.getColumnModel().getColumn(2).setPreferredWidth(300); // Descripción más ancha
        tblProductos.getColumnModel().getColumn(1).setPreferredWidth(150); // Nombre
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        btnNuevo = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblProductos = new javax.swing.JTable();
        btnEliminar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        lblImagen = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 153));
        jLabel1.setText("INVENTARIO DE PRODUCTOS");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel3.setText("Buscar:");

        txtBuscar.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusGained(java.awt.event.FocusEvent evt) {
                txtBuscarFocusGained(evt);
            }
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtBuscarFocusLost(evt);
            }
        });
        txtBuscar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtBuscarKeyReleased(evt);
            }
        });

        btnNuevo.setBackground(new java.awt.Color(0, 51, 153));
        btnNuevo.setForeground(new java.awt.Color(255, 255, 255));
        btnNuevo.setIcon(new javax.swing.ImageIcon("C:\\Users\\alexi\\OneDrive\\Documentos\\NetBeansProjects\\Tienda_Venta\\src\\img\\anadir (2).png")); // NOI18N
        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(this::btnNuevoActionPerformed);

        btnBuscar.setIcon(new javax.swing.ImageIcon("C:\\Users\\alexi\\OneDrive\\Documentos\\NetBeansProjects\\Tienda_Venta\\src\\img\\lupa.png")); // NOI18N

        tblProductos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Codigo", "Nombre", "Descripcion", "Precio Compra", "Precio Venta", "Stock", "Categoria", "Estado"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblProductos);

        btnEliminar.setBackground(new java.awt.Color(204, 0, 51));
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setIcon(new javax.swing.ImageIcon("C:\\Users\\alexi\\OneDrive\\Documentos\\NetBeansProjects\\Tienda_Venta\\src\\img\\basura.png")); // NOI18N
        btnEliminar.setText("Eliminar");
        btnEliminar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnActualizar.setBackground(new java.awt.Color(204, 204, 204));
        btnActualizar.setIcon(new javax.swing.ImageIcon("C:\\Users\\alexi\\OneDrive\\Documentos\\NetBeansProjects\\Tienda_Venta\\src\\img\\actualizar-flecha.png")); // NOI18N
        btnActualizar.setText("Actualizar");
        btnActualizar.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        btnActualizar.addActionListener(this::btnActualizarActionPerformed);

        btnEditar.setBackground(new java.awt.Color(0, 51, 153));
        btnEditar.setForeground(new java.awt.Color(255, 255, 255));
        btnEditar.setIcon(new javax.swing.ImageIcon("C:\\Users\\alexi\\OneDrive\\Documentos\\NetBeansProjects\\Tienda_Venta\\src\\img\\editar.png")); // NOI18N
        btnEditar.setText("Editar");

        lblImagen.setIcon(new javax.swing.ImageIcon("C:\\Users\\alexi\\OneDrive\\Documentos\\NetBeansProjects\\Tienda_Venta\\src\\img\\cadena-de-suministro.png")); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(33, 33, 33)
                            .addComponent(jLabel3))
                        .addGroup(jPanel1Layout.createSequentialGroup()
                            .addGap(30, 30, 30)
                            .addComponent(jLabel2)))
                    .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 391, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 289, Short.MAX_VALUE)
                        .addComponent(btnNuevo)
                        .addGap(31, 31, 31))))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 87, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(btnEliminar)
                .addGap(38, 38, 38)
                .addComponent(btnActualizar)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane1))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(45, 45, 45)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(34, 34, 34)
                        .addComponent(lblImagen, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel3)
                        .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 218, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(35, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarFocusGained(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusGained
        // Borra la frase "Nonbre del producto", cuando el usuario hace click para escribir 
        if (txtBuscar.getText().equals("Código o Nombre del producto")) {
            txtBuscar.setText("");
            txtBuscar.setForeground(Color.BLACK);
        }
    }//GEN-LAST:event_txtBuscarFocusGained

    private void txtBuscarFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtBuscarFocusLost
        // Devuelve el texto cuando el usuario deja el xuadro vacio. 
        if (txtBuscar.getText().isEmpty()) {
            txtBuscar.setForeground(Color.GRAY);
            txtBuscar.setText("Código o Nombre del producto");
        }
    }//GEN-LAST:event_txtBuscarFocusLost

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        try {
            // actualizamos la tablas
            buscarProductos("");
        } catch (SQLException ex) {
            System.getLogger(Inventario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // Conseguimos la ventana principal para mantener la jerarquía correcta
        java.awt.Frame parentFrame = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);

        // Creamos la instancia de tu ventana de registro pasándole el padre
        NuevoProducto formNuevo = new NuevoProducto(parentFrame, true);

        // Centramos la ventanita en la pantalla con respecto al Inventario
        formNuevo.setLocationRelativeTo(this);

        // La mostramos (aquí el programa se "pausa" hasta que el usuario guarde o cancele)
        formNuevo.setVisible(true);
        try {
            buscarProductos("");
        } catch (SQLException ex) {
            System.getLogger(Inventario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // Verificamos si el usuario seleccionó una fila
        int filaSeleccionada = tblProductos.getSelectedRow();

        if (filaSeleccionada == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Por favor, selecciona un producto de la tabla para eliminar.");
        } else {
            // Obtenemos el Código y Nombre para confirmar
            // Usamos la columna 0 (Código) y 1 (Nombre)
            String codigo = tblProductos.getValueAt(filaSeleccionada, 0).toString();
            String nombre = tblProductos.getValueAt(filaSeleccionada, 1).toString();

            // Ventana de confirmación
            int respuesta = javax.swing.JOptionPane.showConfirmDialog(this,
                    "¿Estás seguro de que deseas eliminar el producto:\n" + nombre + "?",
                    "Confirmar Eliminación", javax.swing.JOptionPane.YES_NO_OPTION, javax.swing.JOptionPane.WARNING_MESSAGE);

            if (respuesta == javax.swing.JOptionPane.YES_OPTION) {

                // SQL de Borrado Lógico: Cambiamos el estado a 0
                String sql = "UPDATE productos SET estado = 0 WHERE codigo = ?";

                try (Connection cn = Conexion.conectar(); PreparedStatement pst = cn.prepareStatement(sql)) {

                    pst.setString(1, codigo);
                    int resultado = pst.executeUpdate();

                    if (resultado > 0) {
                        javax.swing.JOptionPane.showMessageDialog(this, "Producto eliminado con éxito.");

                        // REFRESCAMOS LA TABLA
                        // Como tu buscador ahora está vacío, la tabla quedará limpia
                        // Si quieres que se limpie el buscador al eliminar, descomenta la siguiente línea:
                        // txtBuscar.setText("");
                        buscarProductos(txtBuscar.getText().trim());
                    }

                } catch (SQLException e) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Error al eliminar en la base de datos: " + e.getMessage());
                }
            }
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void txtBuscarKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtBuscarKeyReleased
        String texto = txtBuscar.getText().trim(); // Obtenemos lo que el usuario escribió
        if (texto.isEmpty()) {
            // Si el buscador está vacío, limpiamos la tabla para que no muestre nada
            String[] titulos = {"Código", "Nombre", "Descripción", "Precio Compra", "Precio Venta", "Stock", "Categoría",};
            tblProductos.setModel(new DefaultTableModel(null, titulos));
        } else {
            try {
                // Si hay texto, llamamos al método que busca en la base de datos
                buscarProductos(texto);
            } catch (SQLException ex) {
                System.getLogger(Inventario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_txtBuscarKeyReleased

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                Inventario dialog = new Inventario(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblImagen;
    private javax.swing.JTable tblProductos;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
// Definimos el método como 'public' para que pueda ser llamado desde el constructor

    public void buscarProductos(String valor) throws SQLException {
//  EL MODELO: Es un objeto que sirve de "molde" para la tabla. 
// Sin esto, Java no sabe cuántas columnas dibujar ni qué títulos poner.
        String[] titulos = {"Codigo", "Nombre", "Descripcion", "Precio Compra", "Precio Venta", "Stock", "Categoria", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);
// LA CONSULTA SQL: Es la instrucción técnica para la base de datos.
// 'LIKE' busca coincidencias parciales y '?' son parámetros de seguridad.
    String sql = "SELECT p.codigo, p.nombre, p.descripcion, p.precio_compra, p.precio_venta, p.stock, c.nombre AS nombre_categoria, p.estado " +
                     "FROM productos p " +
                     "INNER JOIN categorias c ON p.id_categoria = c.id " +
                     "WHERE (p.nombre LIKE ? OR p.codigo LIKE ?) AND p.estado = 1";

        // ¡MIRA AQUÍ! Abrimos paréntesis en el try y metemos AMBOS recursos dentro, separados por un ";"
        try (Connection cn = Conexion.conectar(); 
             PreparedStatement pst = cn.prepareStatement(sql)) {
            
            pst.setString(1, "%" + valor + "%");
            pst.setString(2, "%" + valor + "%");
            
            // Usamos una llave para envolver la ejecución del ResultSet de forma segura
            try (ResultSet rs = pst.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = {
                        rs.getString("codigo"),
                        rs.getString("nombre"),
                        rs.getString("descripcion"),
                        rs.getString("precio_compra"),
                        rs.getString("precio_venta"),
                        rs.getString("stock"),
                        rs.getString("nombre_categoria"), // Aquí ocurre la magia
                        rs.getString("estado")
                    };
                    modelo.addRow(fila);
                }
            } // Aquí cierra el ResultSet
            
        }catch (SQLException e) {
// Si hay un error (ej. tabla no existe), se imprime en la consola para que sepas qué pasó.
            System.err.println("Error al llenar la tabla: " + e.getMessage());
        }
// LA ASIGNACIÓN: Finalmente, le entregamos el molde lleno a la tabla tblProductos.
            tblProductos.setModel(modelo);

            // RE-APLICAMOS LOS ANCHOS (Esto es lo que te faltaba aquí)
            // Se debe hacer DESPUÉS de setModel para que no se pierdan
            tblProductos.getColumnModel().getColumn(0).setPreferredWidth(80);  // Código
            tblProductos.getColumnModel().getColumn(1).setPreferredWidth(250); // Nombre
            tblProductos.getColumnModel().getColumn(2).setPreferredWidth(350); // Descripcion
            tblProductos.getColumnModel().getColumn(3).setPreferredWidth(120); // Prrecio Compra
            tblProductos.getColumnModel().getColumn(4).setPreferredWidth(100);
            tblProductos.getColumnModel().getColumn(5).setPreferredWidth(50);
            tblProductos.getColumnModel().getColumn(6).setPreferredWidth(100);// Precio Venta
            tblProductos.getColumnModel().getColumn(7).setPreferredWidth(100);  // Stock
            tblProductos.getTableHeader().setReorderingAllowed(false);
    }       
}


import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author Angeline Tulabing
 */
public class FrmMain extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmMain.class.getName());
    ResidentsDAOImpl residentsDAOImpl = new ResidentsDAOImpl();
    RequestDAOImpl requestsDAOImpl = new RequestDAOImpl();
    String residentId;
    String requestId;
    /**
     * Creates new form FrmMain2
     */
    public FrmMain() {
    initComponents();

    loadResidents("*");
    loadRequests("*");
    loadRelease("*");
    loadDashboard();
}

    void loadResidents(String keyword) {
        DefaultTableModel model = (DefaultTableModel) tblResidents.getModel();
        model.setRowCount(0);
        if (keyword.equals("*")) {
            for (Residents resident : this.residentsDAOImpl.getAllResidents()) {
                model.addRow(new Object[]{
                    resident.getResidentId(),
                    resident.getFirstName(),
                    resident.getLastName(),
                    resident.getAddress(),
                    resident.getContactNumber()
                });
            }
        } else {
            for (Residents resident : this.residentsDAOImpl.searchResident(keyword)) {
                model.addRow(new Object[]{
                    resident.getResidentId(),
                    resident.getFirstName(),
                    resident.getLastName(),
                    resident.getAddress(),
                    resident.getContactNumber()
                });
            }
        }
        //updateDashboard();
    }
    
    void loadRequests(String keyword) {
    DefaultTableModel model = (DefaultTableModel) tblRequests.getModel();
    model.setRowCount(0);

    if(keyword.equals("*")){
        for(Requests request : this.requestsDAOImpl.getAllRequests()){
            if(!request.getStatus().equals("Ready for Release") &&
                    !request.getStatus().equals("Released")){

                model.addRow(new Object[]{
                    request.getRequestId(),
                    request.getFirstName(),
                    request.getLastName(),
                    request.getDocumentRequest(),
                    request.getStatus(),
                    request.getContactNum()
                });
            }
        }
    } else {
        for(Requests request : this.requestsDAOImpl.searchRequests(keyword)){
            if(!request.getStatus().equals("Ready for Release") &&
                    !request.getStatus().equals("Released")){

                model.addRow(new Object[]{
                    request.getRequestId(),
                    request.getFirstName(),
                    request.getLastName(),
                    request.getDocumentRequest(),
                    request.getStatus(),
                    request.getContactNum()
                });
            }
        }
    }
}
    
    void loadRelease(String keyword){
    DefaultTableModel model = (DefaultTableModel) tblRelease.getModel();
    model.setRowCount(0);

    if(keyword.equals("*")){
        for(Requests request : this.requestsDAOImpl.getAllRequests()){
            if(request.getStatus().equals("Ready for Release") ||
                    request.getStatus().equals("Released")){

                model.addRow(new Object[]{
                    request.getRequestId(),
                    request.getFirstName(),
                    request.getLastName(),
                    request.getDocumentRequest(),
                    request.getStatus(),
                    request.getContactNum()
                });
            }
        }
    } else {
        for(Requests request : this.requestsDAOImpl.searchRequests(keyword)){
            if(request.getStatus().equals("Ready for Release") ||
                    request.getStatus().equals("Released")){

                model.addRow(new Object[]{
                    request.getRequestId(),
                    request.getFirstName(),
                    request.getLastName(),
                    request.getDocumentRequest(),
                    request.getStatus(),
                    request.getContactNum()
                });
            }
        }
    }
}
    
void loadDashboard(){

    int totalResidents = this.residentsDAOImpl.getAllResidents().size();

    int totalRequests = 0;
    int pendingRequests = 0;
    int readyRequests = 0;

    for(Requests request : this.requestsDAOImpl.getAllRequests()){

        if(!request.getStatus().equals("Ready for Release") &&
                !request.getStatus().equals("Released")){
            totalRequests++;
        }

        if(request.getStatus().equals("Pending")){
            pendingRequests++;
        }

        if(request.getStatus().equals("Ready for Release")){
            readyRequests++;
        }
    }

    lblTotalResidents.setText(String.valueOf(totalResidents));
    lblTotalRequests.setText(String.valueOf(totalRequests));
    lblPendingRequests.setText(String.valueOf(pendingRequests));
    lblReady.setText(String.valueOf(readyRequests));
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pmnuResident = new javax.swing.JPopupMenu();
        pmnuiResidentEdit = new javax.swing.JMenuItem();
        pmnuiResidentDelete = new javax.swing.JMenuItem();
        pmnuRequest = new javax.swing.JPopupMenu();
        pmnuiRequestEdit = new javax.swing.JMenuItem();
        pmnuiRequestDelete = new javax.swing.JMenuItem();
        pmnuUpdate = new javax.swing.JMenuItem();
        pmnuRelease = new javax.swing.JPopupMenu();
        pmnuiReleased = new javax.swing.JMenuItem();
        jLabel7 = new javax.swing.JLabel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        lblTotalResidents = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jTextField2 = new javax.swing.JTextField();
        lblPendingRequests = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jTextField3 = new javax.swing.JTextField();
        lblTotalRequests = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        jTextField4 = new javax.swing.JTextField();
        lblReady = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        tfSearchResident = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblResidents = new javax.swing.JTable();
        btnResidentReg = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        tfSearchRequest = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblRequests = new javax.swing.JTable();
        btnAddRequest = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        tfSearchRelease = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblRelease = new javax.swing.JTable();

        pmnuiResidentEdit.setText("Edit");
        pmnuiResidentEdit.addActionListener(this::pmnuiResidentEditActionPerformed);
        pmnuResident.add(pmnuiResidentEdit);

        pmnuiResidentDelete.setText("Delete");
        pmnuiResidentDelete.addActionListener(this::pmnuiResidentDeleteActionPerformed);
        pmnuResident.add(pmnuiResidentDelete);

        pmnuiRequestEdit.setText("Edit");
        pmnuiRequestEdit.addActionListener(this::pmnuiRequestEditActionPerformed);
        pmnuRequest.add(pmnuiRequestEdit);

        pmnuiRequestDelete.setText("Delete");
        pmnuiRequestDelete.addActionListener(this::pmnuiRequestDeleteActionPerformed);
        pmnuRequest.add(pmnuiRequestDelete);

        pmnuUpdate.setText("Update");
        pmnuUpdate.addActionListener(this::pmnuUpdateActionPerformed);
        pmnuRequest.add(pmnuUpdate);

        pmnuiReleased.setText("Released");
        pmnuRelease.add(pmnuiReleased);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Barangay Resident Record and Management System");

        jPanel5.setBackground(new java.awt.Color(204, 255, 255));
        jPanel5.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTextField1.setEditable(false);
        jTextField1.setBackground(new java.awt.Color(153, 204, 255));
        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField1.setText("Total Residents");

        lblTotalResidents.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblTotalResidents.setForeground(new java.awt.Color(0, 0, 153));
        lblTotalResidents.setText("0");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTextField1)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(lblTotalResidents, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(115, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTotalResidents, javax.swing.GroupLayout.PREFERRED_SIZE, 119, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 29, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(204, 255, 204));
        jPanel6.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTextField2.setEditable(false);
        jTextField2.setBackground(new java.awt.Color(0, 204, 102));
        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField2.setText("Pending Requests");
        jTextField2.addActionListener(this::jTextField2ActionPerformed);

        lblPendingRequests.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblPendingRequests.setForeground(new java.awt.Color(0, 102, 51));
        lblPendingRequests.setText("0");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTextField2)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(lblPendingRequests, javax.swing.GroupLayout.PREFERRED_SIZE, 293, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(120, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblPendingRequests, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        jPanel7.setBackground(new java.awt.Color(255, 204, 204));
        jPanel7.setBorder(new javax.swing.border.SoftBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jTextField3.setEditable(false);
        jTextField3.setBackground(new java.awt.Color(255, 102, 102));
        jTextField3.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField3.setText("Total Requests");

        lblTotalRequests.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblTotalRequests.setForeground(new java.awt.Color(204, 0, 51));
        lblTotalRequests.setText("0");

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTextField3)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblTotalRequests, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTotalRequests, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 21, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 204));

        jTextField4.setBackground(new java.awt.Color(255, 204, 102));
        jTextField4.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jTextField4.setText("Ready for Release");
        jTextField4.addActionListener(this::jTextField4ActionPerformed);

        lblReady.setFont(new java.awt.Font("Segoe UI", 1, 48)); // NOI18N
        lblReady.setForeground(new java.awt.Color(255, 204, 0));
        lblReady.setText("0");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTextField4)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(lblReady, javax.swing.GroupLayout.PREFERRED_SIZE, 328, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(88, Short.MAX_VALUE))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblReady, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 29, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(102, 102, 102)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 115, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(99, 99, 99))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 77, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel7, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(58, 58, 58))
        );

        jTabbedPane1.addTab("Dashboard", jPanel4);

        jLabel2.setText("Search Residents: ");

        tfSearchResident.addCaretListener(this::tfSearchResidentCaretUpdate);

        tblResidents.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Resident Id", "First name", "Last Name", "Address", "Contact no."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblResidents.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblResidentsMouseClicked(evt);
            }
        });
        jScrollPane2.setViewportView(tblResidents);
        if (tblResidents.getColumnModel().getColumnCount() > 0) {
            tblResidents.getColumnModel().getColumn(0).setResizable(false);
            tblResidents.getColumnModel().getColumn(0).setPreferredWidth(5);
            tblResidents.getColumnModel().getColumn(1).setResizable(false);
            tblResidents.getColumnModel().getColumn(2).setResizable(false);
            tblResidents.getColumnModel().getColumn(3).setResizable(false);
            tblResidents.getColumnModel().getColumn(4).setResizable(false);
        }

        btnResidentReg.setText("Register Resident");
        btnResidentReg.addActionListener(this::btnResidentRegActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 1201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfSearchResident, javax.swing.GroupLayout.PREFERRED_SIZE, 555, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnResidentReg)))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(tfSearchResident, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnResidentReg))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 570, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Residents", jPanel3);

        jLabel1.setText("Search Request: ");

        tfSearchRequest.addCaretListener(this::tfSearchRequestCaretUpdate);

        tblRequests.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Resident Id", "First name", "Last name", "Document Request", "Status", "Contact no."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblRequests.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblRequestsMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblRequests);
        if (tblRequests.getColumnModel().getColumnCount() > 0) {
            tblRequests.getColumnModel().getColumn(0).setResizable(false);
            tblRequests.getColumnModel().getColumn(0).setPreferredWidth(5);
            tblRequests.getColumnModel().getColumn(1).setResizable(false);
            tblRequests.getColumnModel().getColumn(2).setResizable(false);
            tblRequests.getColumnModel().getColumn(3).setResizable(false);
            tblRequests.getColumnModel().getColumn(4).setResizable(false);
            tblRequests.getColumnModel().getColumn(5).setResizable(false);
        }

        btnAddRequest.setText("Add Request");
        btnAddRequest.addActionListener(this::btnAddRequestActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1201, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfSearchRequest, javax.swing.GroupLayout.PREFERRED_SIZE, 555, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnAddRequest)))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(tfSearchRequest, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddRequest))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 570, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Requests", jPanel1);

        jLabel3.setText("Search Release: ");

        tfSearchRelease.addCaretListener(this::tfSearchReleaseCaretUpdate);

        tblRelease.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Request Id", "First name", "Last Name", "Document Request", "Status", "Contact no."
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblRelease);
        if (tblRelease.getColumnModel().getColumnCount() > 0) {
            tblRelease.getColumnModel().getColumn(0).setResizable(false);
            tblRelease.getColumnModel().getColumn(0).setPreferredWidth(5);
            tblRelease.getColumnModel().getColumn(1).setResizable(false);
            tblRelease.getColumnModel().getColumn(2).setResizable(false);
            tblRelease.getColumnModel().getColumn(3).setResizable(false);
            tblRelease.getColumnModel().getColumn(4).setResizable(false);
            tblRelease.getColumnModel().getColumn(5).setResizable(false);
        }

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1201, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(tfSearchRelease, javax.swing.GroupLayout.PREFERRED_SIZE, 555, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(3, 3, 3)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(tfSearchRelease, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 571, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Release", jPanel2);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(jTabbedPane1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jTabbedPane1))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void pmnuiResidentEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmnuiResidentEditActionPerformed
        // TODO add your handling code here:
        int index = residentsDAOImpl.getIndex(this.residentId);
        Residents residents = residentsDAOImpl.getAllResidents().get(index);

        FrmResidentEdit frmResidentEdit = new FrmResidentEdit(this, true, residents);
        frmResidentEdit.setVisible(true);

        if(frmResidentEdit.getUpdated() == false){
            return;
        }

        if(this.residentsDAOImpl.updateResident(this.residentId, frmResidentEdit.getResidents()) == true){
            loadResidents("*");
            loadDashboard();
            JOptionPane.showMessageDialog(null, "Resident successfully updated!", "System information", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Error encountered, resident not updated!", "System information", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_pmnuiResidentEditActionPerformed

    private void pmnuiResidentDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmnuiResidentDeleteActionPerformed
        // TODO add your handling code here:
        int option = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirm delete", JOptionPane.OK_CANCEL_OPTION);

        if(option != JOptionPane.OK_OPTION){
            return;
        }

        if(this.residentId == null){
            JOptionPane.showMessageDialog(null, "Please select a resident first!");
            return;
        }

        if(this.residentsDAOImpl.deleteResident(this.residentId) == true){
            loadResidents("*");
            loadDashboard();
            this.residentId = null;

            JOptionPane.showMessageDialog(null, "Resident successfully deleted!", "System information", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Error encountered, resident not deleted!", "System information", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_pmnuiResidentDeleteActionPerformed

    private void pmnuiRequestDeleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmnuiRequestDeleteActionPerformed
        // TODO add your handling code here:
        int option = JOptionPane.showConfirmDialog(null, "Are you sure?", "Confirm delete", JOptionPane.OK_CANCEL_OPTION);

        if(option != JOptionPane.OK_OPTION){
            return;
        }

        if(this.requestId == null){
            JOptionPane.showMessageDialog(null, "Please select a request first!");
            return;
        }

        if(this.requestsDAOImpl.deleteRequest(this.requestId) == true){
            loadRequests("*");
            loadDashboard();
            this.requestId = null;

            JOptionPane.showMessageDialog(null, "Request successfully deleted!", "System information", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Error encountered, request not deleted!", "System information", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_pmnuiRequestDeleteActionPerformed

    private void pmnuiRequestEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmnuiRequestEditActionPerformed
        // TODO add your handling code here:
        int index = requestsDAOImpl.getIndex(this.requestId);

    if(index == -1){
        JOptionPane.showMessageDialog(null, "Please select a request first!");
        return;
    }

    Requests requests = requestsDAOImpl.getAllRequests().get(index);

    FrmRequestEdit frmRequestEdit = new FrmRequestEdit(this, true, requests);
    frmRequestEdit.setVisible(true);

    if(frmRequestEdit.getUpdated() == false){
        return;
    }

    if(this.requestsDAOImpl.updateRequest(this.requestId, frmRequestEdit.getRequests()) == true){
        loadRequests("*");
        loadDashboard();
        JOptionPane.showMessageDialog(null, "Request successfully updated!", "System information", JOptionPane.INFORMATION_MESSAGE);
    } else {
        JOptionPane.showMessageDialog(null, "Error encountered, request not updated!", "System information", JOptionPane.WARNING_MESSAGE);
    }
    }//GEN-LAST:event_pmnuiRequestEditActionPerformed

    private void btnAddRequestActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddRequestActionPerformed
        // TODO add your handling code here:
        FrmRequestAdd frmreqadd = new FrmRequestAdd(this, true);
    frmreqadd.setVisible(true);

    if(frmreqadd.getRequests() == null){
        return;
    }

    Requests newRequest = frmreqadd.getRequests();
    boolean residentExists = false;

    for(Residents resident : this.residentsDAOImpl.getAllResidents()){

        if(resident.getFirstName().trim().equalsIgnoreCase(newRequest.getFirstName().trim()) &&
                resident.getLastName().trim().equalsIgnoreCase(newRequest.getLastName().trim()) &&
                resident.getContactNumber().trim().equals(newRequest.getContactNum().trim())){

            residentExists = true;
            break;
        }
    }

    if(residentExists == false){
        JOptionPane.showMessageDialog(this,
                "Resident not found! Only registered residents can make requests.",
                "Invalid Resident",
                JOptionPane.WARNING_MESSAGE);
        return;
    }

    if(this.requestsDAOImpl.addRequest(newRequest) == true){
        loadRequests("*");
        loadRelease("*");
        loadDashboard();

        JOptionPane.showMessageDialog(this, "Request successfully saved!");
    } else {
        JOptionPane.showMessageDialog(this, "Request not saved!");
    }
    }//GEN-LAST:event_btnAddRequestActionPerformed

    private void tblRequestsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblRequestsMouseClicked
        // TODO add your handling code here:
        int row = tblRequests.rowAtPoint(evt.getPoint());

        if(row == -1){
            return;
        }

        tblRequests.setRowSelectionInterval(row, row);

        DefaultTableModel model = (DefaultTableModel) tblRequests.getModel();

        this.requestId = model.getValueAt(row, 0).toString();

        pmnuRequest.show(evt.getComponent(), evt.getX(), evt.getY());
    }//GEN-LAST:event_tblRequestsMouseClicked

    private void tfSearchRequestCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_tfSearchRequestCaretUpdate
        // TODO add your handling code here:
        String keyword = tfSearchRequest.getText();
        loadRequests(keyword);
    }//GEN-LAST:event_tfSearchRequestCaretUpdate

    private void btnResidentRegActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResidentRegActionPerformed
        // TODO add your handling code here:
        FrmResidentRegister frmresreg = new FrmResidentRegister(this, true);
        frmresreg.setVisible(true);

        if(frmresreg.getResident() == null){
            return;
        }

        if(this.residentsDAOImpl.addResident(frmresreg.getResident()) == true){
            loadResidents("*");
            loadDashboard();
            JOptionPane.showMessageDialog(null, "Resident successfully saved!", "System Information", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Error encountered, contact not saved!", "System information", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_btnResidentRegActionPerformed

    private void tblResidentsMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblResidentsMouseClicked
        // TODO add your handling code here:
        int row = tblResidents.rowAtPoint(evt.getPoint());

        if(row == -1){
            return;
        }

        tblResidents.setRowSelectionInterval(row, row);

        DefaultTableModel model = (DefaultTableModel) tblResidents.getModel();

        this.residentId = model.getValueAt(row, 0).toString();

        pmnuResident.show(evt.getComponent(), evt.getX(), evt.getY());
    }//GEN-LAST:event_tblResidentsMouseClicked

    private void tfSearchResidentCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_tfSearchResidentCaretUpdate
        // TODO add your handling code here:
        String keyword = tfSearchResident.getText();
        loadResidents(keyword);
    }//GEN-LAST:event_tfSearchResidentCaretUpdate

    private void pmnuUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_pmnuUpdateActionPerformed
        // TODO add your handling code here:
        int index = requestsDAOImpl.getIndex(this.requestId);

    if(index == -1){
        JOptionPane.showMessageDialog(this, "Please select a request first!");
        return;
    }

    Requests requests = requestsDAOImpl.getAllRequests().get(index);

    FrmUpdateStatus frmUpdateStatus = new FrmUpdateStatus(this, true, requests);
    frmUpdateStatus.setVisible(true);

    if(frmUpdateStatus.getUpdated() == false){
        return;
    }

    if(requestsDAOImpl.updateRequestStatus(this.requestId, frmUpdateStatus.getStatus()) == true){
        loadRequests("*");
        loadRelease("*");
        loadDashboard();

        JOptionPane.showMessageDialog(this, "Request status successfully updated!");
    } else {
        JOptionPane.showMessageDialog(this, "Request status not updated!");
    }
    }//GEN-LAST:event_pmnuUpdateActionPerformed

    private void jTextField4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField4ActionPerformed

    private void jTextField2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField2ActionPerformed

    private void tfSearchReleaseCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_tfSearchReleaseCaretUpdate
        // TODO add your handling code here:
        String keyword = tfSearchRequest.getText();
        loadRelease(keyword);
    }//GEN-LAST:event_tfSearchReleaseCaretUpdate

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

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new FrmMain().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddRequest;
    private javax.swing.JButton btnResidentReg;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
    private javax.swing.JLabel lblPendingRequests;
    private javax.swing.JLabel lblReady;
    private javax.swing.JLabel lblTotalRequests;
    private javax.swing.JLabel lblTotalResidents;
    private javax.swing.JPopupMenu pmnuRelease;
    private javax.swing.JPopupMenu pmnuRequest;
    private javax.swing.JPopupMenu pmnuResident;
    private javax.swing.JMenuItem pmnuUpdate;
    private javax.swing.JMenuItem pmnuiReleased;
    private javax.swing.JMenuItem pmnuiRequestDelete;
    private javax.swing.JMenuItem pmnuiRequestEdit;
    private javax.swing.JMenuItem pmnuiResidentDelete;
    private javax.swing.JMenuItem pmnuiResidentEdit;
    private javax.swing.JTable tblRelease;
    private javax.swing.JTable tblRequests;
    private javax.swing.JTable tblResidents;
    private javax.swing.JTextField tfSearchRelease;
    private javax.swing.JTextField tfSearchRequest;
    private javax.swing.JTextField tfSearchResident;
    // End of variables declaration//GEN-END:variables
}

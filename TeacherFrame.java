public class TeacherFrame extends javax.swing.JFrame {
    private User user;
    private javax.swing.JButton btnBack;
    private javax.swing.JLabel lblTitle;
    private javax.swing.JLabel lblUserInfo;

    public TeacherFrame() {
        initComponents();
    }

    // Overloaded Constructor รับอ็อบเจกต์ User ข้ามฟอร์ม
    public TeacherFrame(User user) {
        initComponents();
        setLocationRelativeTo(null);
        this.user = user;

        // เรียกใช้เมธอดผ่าน Polymorphism
        lblTitle.setText(user.getDashboardTitle());
        lblUserInfo.setText(user.welcomeMessage());
    }

    private void initComponents() {
        lblTitle = new javax.swing.JLabel();
        lblUserInfo = new javax.swing.JLabel();
        btnBack = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Teacher Portal");

        lblTitle.setFont(new java.awt.Font("SansSerif", 1, 22));
        lblTitle.setText("Dashboard Title");

        lblUserInfo.setFont(new java.awt.Font("SansSerif", 0, 14));
        lblUserInfo.setText("User Info");

        btnBack.setText("Back to Login");
        btnBack.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBackActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnBack)
                    .addComponent(lblUserInfo)
                    .addComponent(lblTitle))
                .addContainerGap(220, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(35, 35, 35)
                .addComponent(lblTitle)
                .addGap(18, 18, 18)
                .addComponent(lblUserInfo)
                .addGap(35, 35, 35)
                .addComponent(btnBack)
                .addContainerGap(45, Short.MAX_VALUE))
        );

        pack();
    }

    private void btnBackActionPerformed(java.awt.event.ActionEvent evt) {
        new LoginFrame().setVisible(true);
        this.dispose();
    }
}
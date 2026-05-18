
package vn.tranxuan.phanmemquanlysieuthimini.ui;


import java.awt.CardLayout;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import vn.tranxuan.phanmemquanlysieuthimini.dao.HoaDonChiTietDAO;
import vn.tranxuan.phanmemquanlysieuthimini.dao.HoaDonDAO;
import vn.tranxuan.phanmemquanlysieuthimini.dao.SanPhamDAO;
import vn.tranxuan.phanmemquanlysieuthimini.dto.HoaDon;
import vn.tranxuan.phanmemquanlysieuthimini.dto.HoaDonChiTiet;
import vn.tranxuan.phanmemquanlysieuthimini.dto.SanPham;


public class MainForm extends javax.swing.JFrame {
    private static final java.util.logging.Logger logger =
        java.util.logging.Logger.getLogger(MainForm.class.getName());

    DefaultTableModel model;
    DefaultTableModel modelBanHang;
    DefaultTableModel modelGioHang;
    DefaultTableModel modelHoaDon;
    DefaultTableModel modelHoaDonChiTiet;
    SanPhamDAO sanPhamDAO = new SanPhamDAO();
    HoaDonDAO hoaDonDAO = new HoaDonDAO();
    HoaDonChiTietDAO hoaDonChiTietDAO = new HoaDonChiTietDAO();
    



    
    
    public MainForm() {
        initComponents();
        setLocationRelativeTo(null);
        
        panelmain.removeAll();
        panelmain.setLayout(null);
        panelmain.setBackground(new java.awt.Color(240,240,240));
        panelmain.setLayout(null);

        pnMenu.setBounds(0, 0, 0, height); 
        pnMenu.addMouseListener(new java.awt.event.MouseAdapter() {});
        
        pncardlayout.setBounds(30, 0, 800, height);
        Menubar.setBounds(0, 0, 30, 30);

        panelmain.add(pnMenu);
        panelmain.add(Menubar);
        panelmain.add(pncardlayout);
        
        panelmain.setComponentZOrder(pnMenu, 0);

        model = (DefaultTableModel) tblSanPham.getModel();
        loadTable();
        
        modelBanHang = (DefaultTableModel) tblBanHangSanPham.getModel();
        loadSanPhamBanHang();
        
        modelGioHang = (DefaultTableModel) tblGioHang.getModel();
        modelGioHang.setRowCount(0);
        
        modelHoaDon = (DefaultTableModel) tblHoaDon.getModel();
        
        modelHoaDonChiTiet = (DefaultTableModel) jTable1.getModel();
        
        addTableSelectionListener();
        addHoaDonSelectionListener();
        

    }
    
    private void loadTable() {
    model.setRowCount(0); 

        for (SanPham sp : sanPhamDAO.getAll()) {
            model.addRow(new Object[]{
                sp.getId(),
                sp.getTen(),
                sp.getLoai(),
                sp.getGia()
            });
        }
    }
    



    


    
    // [192, 579]
    
    // 798, 579
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelmain = new javax.swing.JPanel();
        pnMenu = new javax.swing.JPanel();
        lbsanpham = new javax.swing.JLabel();
        lbdangxuat = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lbtrangchu = new javax.swing.JLabel();
        lbsanpham1 = new javax.swing.JLabel();
        lbthoatapp = new javax.swing.JLabel();
        Menubar = new javax.swing.JLabel();
        pncardlayout = new javax.swing.JPanel();
        pntrangchu = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        scroll = new javax.swing.JScrollPane();
        tblBanHangSanPham = new javax.swing.JTable();
        jLabel5 = new javax.swing.JLabel();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblGioHang = new javax.swing.JTable();
        jLabel6 = new javax.swing.JLabel();
        txtSoLuong = new javax.swing.JTextField();
        btnThemVaoGio = new javax.swing.JButton();
        jlabel = new javax.swing.JLabel();
        lblTongTien = new javax.swing.JLabel();
        btnThanhToan = new javax.swing.JButton();
        btnXoa = new javax.swing.JButton();
        pnsanpham = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        txtTimKiem = new javax.swing.JTextField();
        btnTimKiem = new javax.swing.JButton();
        btnThemMoi = new javax.swing.JButton();
        btnSua = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblSanPham = new javax.swing.JTable();
        btnxoa = new javax.swing.JButton();
        pnChiTiet = new javax.swing.JPanel();
        jlabel1 = new javax.swing.JLabel();
        jlabel2 = new javax.swing.JLabel();
        jlabel3 = new javax.swing.JLabel();
        jlabel4 = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        lblTen = new javax.swing.JLabel();
        lblLoai = new javax.swing.JLabel();
        lblGia = new javax.swing.JLabel();
        pnhoadon = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jscroll = new javax.swing.JScrollPane();
        tblHoaDon = new javax.swing.JTable();
        jLabel9 = new javax.swing.JLabel();
        tblHoaDonChiTiet = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        btnXoaHoaDon = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelmain.setBackground(new java.awt.Color(255, 255, 255));

        pnMenu.setBackground(new java.awt.Color(255, 255, 255));
        pnMenu.setPreferredSize(new java.awt.Dimension(192, 579));
        pnMenu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lbsanpham.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbsanpham.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbsanpham.setText("Sản phẩm");
        lbsanpham.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbsanphamMouseClicked(evt);
            }
        });
        pnMenu.add(lbsanpham, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 210, 32));

        lbdangxuat.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbdangxuat.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbdangxuat.setText("Đăng xuất");
        lbdangxuat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbdangxuatMouseClicked(evt);
            }
        });
        pnMenu.add(lbdangxuat, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 520, 210, 32));

        jLabel2.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("X");
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        pnMenu.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 10, 25, -1));

        lbtrangchu.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbtrangchu.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbtrangchu.setText("Trang chủ");
        lbtrangchu.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbtrangchuMouseClicked(evt);
            }
        });
        pnMenu.add(lbtrangchu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 120, 210, 32));

        lbsanpham1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbsanpham1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbsanpham1.setText("Hóa Đơn");
        lbsanpham1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbsanpham1MouseClicked(evt);
            }
        });
        pnMenu.add(lbsanpham1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 200, 210, 32));

        lbthoatapp.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        lbthoatapp.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbthoatapp.setText("THOÁT APP");
        lbthoatapp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                lbthoatappMouseClicked(evt);
            }
        });
        pnMenu.add(lbthoatapp, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 480, 210, 32));

        Menubar.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        Menubar.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Menubar.setText("<+>");
        Menubar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                MenubarMouseClicked(evt);
            }
        });

        pncardlayout.setLayout(new java.awt.CardLayout());

        pntrangchu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setText("--TRANG CHỦ--");
        pntrangchu.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 6, -1, -1));

        jLabel1.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel1.setText("Danh sách sản phẩm");
        pntrangchu.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, -1, -1));

        tblBanHangSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Tên sản phẩm", "Loại", "Giá"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scroll.setViewportView(tblBanHangSanPham);

        pntrangchu.add(scroll, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 370, 200));

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Giỏ hàng");
        pntrangchu.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 100, -1, -1));

        tblGioHang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "ID SP", "Tên SP", "Số lượng", "Đơn giá", "Thành tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane3.setViewportView(tblGioHang);

        pntrangchu.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(440, 140, 320, 200));

        jLabel6.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jLabel6.setText("Số lượng");
        pntrangchu.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 390, -1, 20));

        txtSoLuong.setText("1");
        pntrangchu.add(txtSoLuong, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 390, 120, -1));

        btnThemVaoGio.setText("Thêm vào giỏ");
        btnThemVaoGio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemVaoGioActionPerformed(evt);
            }
        });
        pntrangchu.add(btnThemVaoGio, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 390, -1, -1));

        jlabel.setFont(new java.awt.Font("Arial", 1, 12)); // NOI18N
        jlabel.setText("Tổng tiền:");
        pntrangchu.add(jlabel, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 440, 60, 20));

        lblTongTien.setText("0");
        pntrangchu.add(lblTongTien, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 440, 70, -1));

        btnThanhToan.setText("THANH TOÁN");
        btnThanhToan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThanhToanActionPerformed(evt);
            }
        });
        pntrangchu.add(btnThanhToan, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 440, 110, -1));

        btnXoa.setText("❌ Xóa");
        btnXoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaActionPerformed(evt);
            }
        });
        pntrangchu.add(btnXoa, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 390, 90, -1));

        pncardlayout.add(pntrangchu, "card2");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel4.setText("--SẢN PHẨM--");

        txtTimKiem.setFont(new java.awt.Font("Arial", 0, 12)); // NOI18N

        btnTimKiem.setText("🔍 Tìm");
        btnTimKiem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTimKiemActionPerformed(evt);
            }
        });

        btnThemMoi.setText("➕ Thêm");
        btnThemMoi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnThemMoiActionPerformed(evt);
            }
        });

        btnSua.setText("✏️ Sửa");
        btnSua.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSuaActionPerformed(evt);
            }
        });

        tblSanPham.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Tên sản phẩm", "Loại sản phẩm", "Giá"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblSanPham);

        btnxoa.setText("Xóa");
        btnxoa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnxoaActionPerformed(evt);
            }
        });

        pnChiTiet.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Thông tin chi tiết sản phẩm", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Arial", 1, 18))); // NOI18N

        jlabel1.setText("ID");

        jlabel2.setText("Tên");

        jlabel3.setText("Loại");

        jlabel4.setText("Giá");

        lblId.setBackground(new java.awt.Color(255, 255, 255));

        lblTen.setBackground(new java.awt.Color(255, 255, 255));

        lblLoai.setBackground(new java.awt.Color(255, 255, 255));

        lblGia.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout pnChiTietLayout = new javax.swing.GroupLayout(pnChiTiet);
        pnChiTiet.setLayout(pnChiTietLayout);
        pnChiTietLayout.setHorizontalGroup(
            pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnChiTietLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jlabel1)
                    .addComponent(jlabel2)
                    .addComponent(jlabel3)
                    .addComponent(jlabel4))
                .addGap(50, 50, 50)
                .addGroup(pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblGia, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblTen, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(17, Short.MAX_VALUE))
        );
        pnChiTietLayout.setVerticalGroup(
            pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnChiTietLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(pnChiTietLayout.createSequentialGroup()
                        .addGroup(pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(pnChiTietLayout.createSequentialGroup()
                                .addGroup(pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jlabel1)
                                    .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(18, 18, 18)
                                .addComponent(jlabel2))
                            .addComponent(lblTen, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jlabel3))
                    .addComponent(lblLoai, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnChiTietLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jlabel4)
                    .addComponent(lblGia, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnsanphamLayout = new javax.swing.GroupLayout(pnsanpham);
        pnsanpham.setLayout(pnsanphamLayout);
        pnsanphamLayout.setHorizontalGroup(
            pnsanphamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnsanphamLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addGap(0, 667, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnsanphamLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, 106, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnTimKiem)
                .addGap(180, 180, 180)
                .addComponent(btnThemMoi)
                .addGap(18, 18, 18)
                .addComponent(btnSua)
                .addGap(18, 18, 18)
                .addComponent(btnxoa)
                .addGap(126, 126, 126))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pnsanphamLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(pnsanphamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 708, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(64, 64, 64))
        );
        pnsanphamLayout.setVerticalGroup(
            pnsanphamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnsanphamLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pnsanphamLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtTimKiem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTimKiem)
                    .addComponent(btnThemMoi)
                    .addComponent(btnSua)
                    .addComponent(btnxoa))
                .addGap(43, 43, 43)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 71, Short.MAX_VALUE)
                .addComponent(pnChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        pncardlayout.add(pnsanpham, "card3");

        pnhoadon.setPreferredSize(new java.awt.Dimension(798, 579));

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel7.setText("--HÓA ĐƠN--");

        jLabel8.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel8.setText("Danh sách hóa đơn");

        tblHoaDon.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "ID", "Ngày", "Tổng tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jscroll.setViewportView(tblHoaDon);

        jLabel9.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel9.setText("Chi tiết hóa đơn");

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Tên SP", "Số lượng", "Đơn giá", "Thành tiền"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tblHoaDonChiTiet.setViewportView(jTable1);

        btnXoaHoaDon.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        btnXoaHoaDon.setText("Xóa hóa đơn");
        btnXoaHoaDon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnXoaHoaDonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnhoadonLayout = new javax.swing.GroupLayout(pnhoadon);
        pnhoadon.setLayout(pnhoadonLayout);
        pnhoadonLayout.setHorizontalGroup(
            pnhoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnhoadonLayout.createSequentialGroup()
                .addGap(124, 124, 124)
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel9)
                .addGap(158, 158, 158))
            .addGroup(pnhoadonLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(0, 677, Short.MAX_VALUE))
            .addGroup(pnhoadonLayout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(pnhoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jscroll, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnXoaHoaDon))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(tblHoaDonChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 329, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(49, 49, 49))
        );
        pnhoadonLayout.setVerticalGroup(
            pnhoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnhoadonLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addGap(42, 42, 42)
                .addGroup(pnhoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(pnhoadonLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(pnhoadonLayout.createSequentialGroup()
                        .addComponent(jscroll, javax.swing.GroupLayout.PREFERRED_SIZE, 231, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnXoaHoaDon))
                    .addComponent(tblHoaDonChiTiet, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0))
        );

        pncardlayout.add(pnhoadon, "card4");

        javax.swing.GroupLayout panelmainLayout = new javax.swing.GroupLayout(panelmain);
        panelmain.setLayout(panelmainLayout);
        panelmainLayout.setHorizontalGroup(
            panelmainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelmainLayout.createSequentialGroup()
                .addComponent(pnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(Menubar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pncardlayout, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelmainLayout.setVerticalGroup(
            panelmainLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 579, javax.swing.GroupLayout.PREFERRED_SIZE)
            .addComponent(pncardlayout, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelmainLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Menubar, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelmain, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelmain, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
   

    private void MenubarMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_MenubarMouseClicked
        if (pnMenu.getWidth() == 0) {
            openMenubar();
        } else {
            closeMenubar();
        }
    }//GEN-LAST:event_MenubarMouseClicked

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        closeMenubar();
    }//GEN-LAST:event_jLabel2MouseClicked

    private void lbtrangchuMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbtrangchuMouseClicked
        CardLayout cl = (CardLayout) pncardlayout.getLayout();
        cl.show(pncardlayout, "card2");
        closeMenubar();
    }//GEN-LAST:event_lbtrangchuMouseClicked

    private void lbsanphamMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbsanphamMouseClicked
        CardLayout cl = (CardLayout) pncardlayout.getLayout();
        cl.show(pncardlayout, "card3");
        closeMenubar();
    }//GEN-LAST:event_lbsanphamMouseClicked

    private void lbdangxuatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbdangxuatMouseClicked
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn chắc chắn muốn Đăng xuất tài khoản", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            this.dispose();
        new LoginForm().setVisible(true);
        }
    }//GEN-LAST:event_lbdangxuatMouseClicked

    private void lbthoatappMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbthoatappMouseClicked
        int confirm = JOptionPane.showConfirmDialog(this, "Bạn chắc chắn muốn thoát", "Xác nhận", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }//GEN-LAST:event_lbthoatappMouseClicked

    private void btnThemMoiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemMoiActionPerformed
        FormThemSanPham form = new FormThemSanPham((ten, loai, gia) -> {
        try {
            SanPham sp = new SanPham();
            sp.setTen(ten);
            sp.setLoai(loai);
            sp.setGia(gia);

            sanPhamDAO.insert(sp);
                loadTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi thêm sản phẩm");
            }
        });

        form.setVisible(true);
    }//GEN-LAST:event_btnThemMoiActionPerformed

    private void btnSuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSuaActionPerformed
        int row = tblSanPham.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần sửa");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());
        String ten = model.getValueAt(row, 1).toString();
        String loai = model.getValueAt(row, 2).toString();
        double gia = Double.parseDouble(model.getValueAt(row, 3).toString());

        FormThemSanPham form = new FormThemSanPham((tenMoi, loaiMoi, giaMoi) -> {
            try {
                SanPham sp = new SanPham();
                sp.setId(id);
                sp.setTen(tenMoi);
                sp.setLoai(loaiMoi);
                sp.setGia(giaMoi);

                sanPhamDAO.update(sp);
                loadTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi sửa sản phẩm");
            }
        });

        form.setData(ten, loai, gia);
        form.setVisible(true);
    }//GEN-LAST:event_btnSuaActionPerformed

    private void btnxoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnxoaActionPerformed
        int row = tblSanPham.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần xóa");
            return;
        }

        int id = Integer.parseInt(model.getValueAt(row, 0).toString());

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc chắn muốn xóa?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                sanPhamDAO.delete(id);
                loadTable();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa sản phẩm");
            }
        }
    }//GEN-LAST:event_btnxoaActionPerformed

    private void btnTimKiemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTimKiemActionPerformed
        String keyword = txtTimKiem.getText().trim();

        try {
            model.setRowCount(0);
            for (SanPham sp : sanPhamDAO.search(keyword)) {
                model.addRow(new Object[]{
                    sp.getId(),
                    sp.getTen(),
                    sp.getLoai(),
                    sp.getGia()
                });
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi tìm kiếm");
        }
    }//GEN-LAST:event_btnTimKiemActionPerformed

    private void btnThemVaoGioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThemVaoGioActionPerformed
        int rowSP = tblBanHangSanPham.getSelectedRow();
        if (rowSP == -1) {
            JOptionPane.showMessageDialog(this, "Vui lòng chọn sản phẩm");
            return;
        }

        int id = Integer.parseInt(tblBanHangSanPham.getValueAt(rowSP, 0).toString());
        String ten = tblBanHangSanPham.getValueAt(rowSP, 1).toString();
        double gia = Double.parseDouble(tblBanHangSanPham.getValueAt(rowSP, 3).toString());

        int soLuong;
        try {
            soLuong = Integer.parseInt(txtSoLuong.getText());
            if (soLuong <= 0) {
                JOptionPane.showMessageDialog(this, "Số lượng phải > 0");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Số lượng không hợp lệ");
            return;
        }

        DefaultTableModel modelGio = (DefaultTableModel) tblGioHang.getModel();

    
        for (int i = 0; i < modelGio.getRowCount(); i++) {
            int idTrongGio = Integer.parseInt(modelGio.getValueAt(i, 0).toString());
            if (idTrongGio == id) {
                int soLuongCu = Integer.parseInt(modelGio.getValueAt(i, 2).toString());
                int soLuongMoi = soLuongCu + soLuong;
                modelGio.setValueAt(soLuongMoi, i, 2);
                modelGio.setValueAt(soLuongMoi * gia, i, 4);
                tinhTongTien();
                return; // ⛔ KHÔNG THÊM DÒNG MỚI
            }
        }

    
        modelGio.addRow(new Object[]{
            id, ten, soLuong, gia, soLuong * gia
        });

        tinhTongTien();
    }//GEN-LAST:event_btnThemVaoGioActionPerformed

    private void btnXoaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaActionPerformed
        int row = tblGioHang.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn sản phẩm cần xóa");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Bạn có chắc muốn xóa sản phẩm này?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            DefaultTableModel modelGio =
                (DefaultTableModel) tblGioHang.getModel();
            modelGio.removeRow(row);
            tinhTongTien();
        }
    }//GEN-LAST:event_btnXoaActionPerformed

    private void lbsanpham1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_lbsanpham1MouseClicked
        CardLayout cl = (CardLayout) pncardlayout.getLayout();
        cl.show(pncardlayout, "card4");
        closeMenubar();

        loadHoaDon();                 
        modelHoaDonChiTiet.setRowCount(0);
        
        pncardlayout.revalidate();       
        pncardlayout.repaint();
    }//GEN-LAST:event_lbsanpham1MouseClicked

    private void btnThanhToanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnThanhToanActionPerformed
        if (tblGioHang.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Giỏ hàng trống");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Xác nhận thanh toán?",
            "Thanh toán",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm != JOptionPane.YES_OPTION) return;

        try {
            double tongTien = Double.parseDouble(lblTongTien.getText());

            // 1. Tạo hóa đơn
            int hoaDonId = hoaDonDAO.insertHoaDon(tongTien);
            if (hoaDonId == -1) {
                JOptionPane.showMessageDialog(this, "Lỗi tạo hóa đơn");
                return;
            }

            // 2. Lưu chi tiết
            DefaultTableModel modelGio =
                (DefaultTableModel) tblGioHang.getModel();

            for (int i = 0; i < modelGio.getRowCount(); i++) {
                HoaDonChiTiet ct = new HoaDonChiTiet();
                ct.setHoaDonId(hoaDonId);
                ct.setSanPhamId(Integer.parseInt(modelGio.getValueAt(i, 0).toString()));
                ct.setSoLuong(Integer.parseInt(modelGio.getValueAt(i, 2).toString()));
                ct.setDonGia(Double.parseDouble(modelGio.getValueAt(i, 3).toString()));
                ct.setThanhTien(Double.parseDouble(modelGio.getValueAt(i, 4).toString()));

                hoaDonChiTietDAO.insert(ct);
            }

            // 3. Reset UI
            modelGio.setRowCount(0);
            lblTongTien.setText("0");

            // 4. Load lại hóa đơn
            loadHoaDon();
            modelHoaDonChiTiet.setRowCount(0);

            JOptionPane.showMessageDialog(this, "Thanh toán thành công");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi thanh toán");
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnThanhToanActionPerformed

    private void btnXoaHoaDonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnXoaHoaDonActionPerformed
        int row = tblHoaDon.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Chọn hóa đơn cần xóa");
            return;
        }

        int hoaDonId = Integer.parseInt(
            modelHoaDon.getValueAt(row, 0).toString()
        );

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Xóa hóa đơn này và toàn bộ chi tiết?",
            "Xác nhận",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                // 1️⃣ XÓA CHI TIẾT TRƯỚC
                hoaDonChiTietDAO.deleteByHoaDonId(hoaDonId);

                // 2️⃣ XÓA HÓA ĐƠN
                hoaDonDAO.delete(hoaDonId);

                // 3️⃣ LOAD LẠI GIAO DIỆN
                loadHoaDon();
                modelHoaDonChiTiet.setRowCount(0);

                JOptionPane.showMessageDialog(this, "Đã xóa hóa đơn");

            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Lỗi xóa hóa đơn");
                e.printStackTrace();
            }
        }
    }//GEN-LAST:event_btnXoaHoaDonActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new MainForm().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel Menubar;
    private javax.swing.JButton btnSua;
    private javax.swing.JButton btnThanhToan;
    private javax.swing.JButton btnThemMoi;
    private javax.swing.JButton btnThemVaoGio;
    private javax.swing.JButton btnTimKiem;
    private javax.swing.JButton btnXoa;
    private javax.swing.JButton btnXoaHoaDon;
    private javax.swing.JButton btnxoa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTable jTable1;
    private javax.swing.JLabel jlabel;
    private javax.swing.JLabel jlabel1;
    private javax.swing.JLabel jlabel2;
    private javax.swing.JLabel jlabel3;
    private javax.swing.JLabel jlabel4;
    private javax.swing.JScrollPane jscroll;
    private javax.swing.JLabel lbdangxuat;
    private javax.swing.JLabel lblGia;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblLoai;
    private javax.swing.JLabel lblTen;
    private javax.swing.JLabel lblTongTien;
    private javax.swing.JLabel lbsanpham;
    private javax.swing.JLabel lbsanpham1;
    private javax.swing.JLabel lbthoatapp;
    private javax.swing.JLabel lbtrangchu;
    private javax.swing.JPanel panelmain;
    private javax.swing.JPanel pnChiTiet;
    private javax.swing.JPanel pnMenu;
    private javax.swing.JPanel pncardlayout;
    private javax.swing.JPanel pnhoadon;
    private javax.swing.JPanel pnsanpham;
    private javax.swing.JPanel pntrangchu;
    private javax.swing.JScrollPane scroll;
    private javax.swing.JTable tblBanHangSanPham;
    private javax.swing.JTable tblGioHang;
    private javax.swing.JTable tblHoaDon;
    private javax.swing.JScrollPane tblHoaDonChiTiet;
    private javax.swing.JTable tblSanPham;
    private javax.swing.JTextField txtSoLuong;
    private javax.swing.JTextField txtTimKiem;
    // End of variables declaration//GEN-END:variables



    
    int width = 202;
    int height = 579;
    
    

    
    private void openMenubar() {
        pnMenu.setBounds(0, 0, width, height);
    }


    private void closeMenubar() {
        pnMenu.setBounds(0, 0, 0, height);
    }
    
    




    private void addTableSelectionListener() {
        tblSanPham.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                showProductDetail();
            }
        });
    }

    private void showProductDetail() {
        int row = tblSanPham.getSelectedRow();
        if (row == -1) return;

        lblId.setText(model.getValueAt(row, 0).toString());
        lblTen.setText(model.getValueAt(row, 1).toString());
        lblLoai.setText(model.getValueAt(row, 2).toString());
        lblGia.setText(model.getValueAt(row, 3).toString());
    }

    private void loadSanPhamBanHang() {
        try {
            modelBanHang.setRowCount(0);

            for (SanPham sp : sanPhamDAO.getAll()) {
                modelBanHang.addRow(new Object[]{
                    sp.getId(),
                    sp.getTen(),
                    sp.getLoai(),
                    sp.getGia()
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Lỗi load sản phẩm");
            e.printStackTrace();
        }      
    }

    private void tinhTongTien() {
        double tong = 0;
    DefaultTableModel modelGio =
        (DefaultTableModel) tblGioHang.getModel();

    for (int i = 0; i < modelGio.getRowCount(); i++) {
        tong += Double.parseDouble(
            modelGio.getValueAt(i, 4).toString()
        );
    }

    lblTongTien.setText(String.valueOf(tong));
    }
    
    private void loadHoaDon() {
        modelHoaDon.setRowCount(0);

        for (HoaDon hd : hoaDonDAO.getAll()) {
            modelHoaDon.addRow(new Object[]{
                hd.getId(),
                hd.getNgayBan(),
                hd.getTongTien()
            });
        }
    }
    
    private void loadHoaDonChiTiet(int hoaDonId) {
        modelHoaDonChiTiet.setRowCount(0);

        for (HoaDonChiTiet ct : hoaDonChiTietDAO.getByHoaDonId(hoaDonId)) {
            modelHoaDonChiTiet.addRow(new Object[]{
                ct.getTenSP(),
                ct.getSoLuong(),
                ct.getDonGia(),
                ct.getThanhTien()
            });
        }
    }

    private void addHoaDonSelectionListener() {
        tblHoaDon.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                int row = tblHoaDon.getSelectedRow();
                if (row >= 0) {
                    int hoaDonId = Integer.parseInt(
                        modelHoaDon.getValueAt(row, 0).toString()
                    );
                    loadHoaDonChiTiet(hoaDonId);
                }
            }
        });
    }


}

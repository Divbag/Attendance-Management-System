/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package attendanemanagement;

import java.sql.*;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.JOptionPane;

/**
 *
 * @author MacBook
 */
public class RemoveUpdateStudent extends javax.swing.JFrame {

      DbMethodClass obj=new DbMethodClass();
      
      
      private int admission_no;
      private String grade, section, name,father_name,father_no,mother_name;
      private String mother_no,blood_grp,address,transport;
     
              
    public RemoveUpdateStudent() {
        
        initComponents();
    
            
    mesg.setText("Welcome Teacher :  "+Login.fname+" "+Login.lname+"   Your Students of Class   "+Login.grade+"  "+Login.section+"");
      try
        {
            Class.forName("java.sql.DriverManager");
            Connection con=obj.getConnection();
            Statement st=con.createStatement();
           ResultSet r=st.executeQuery("select * from student_details where grade ='"+Login.grade+""
                            + "' and section='"+Login.section+"'");
            while(r.next()){
                  admission_no =Integer.parseInt(r.getString(1));//converting string into int
                 
                 
                 combo_admissionNum.addItem(Integer.toString(admission_no));//converting int into string
                 combo_admissionNum.getSelectedItem();
                  }
        }catch(Exception ex)
        {
                ex.printStackTrace();
        }
              
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        admission_txt = new javax.swing.JTextField();
        studentName_txt = new javax.swing.JTextField();
        fatherNo_txt = new javax.swing.JTextField();
        motherName_txt = new javax.swing.JTextField();
        fatherName_txt = new javax.swing.JTextField();
        bloodGrp_txt = new javax.swing.JTextField();
        motherNo_txt = new javax.swing.JTextField();
        Update_btn = new javax.swing.JButton();
        Back = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        residentialAddress_txt = new javax.swing.JTextArea();
        jLabel16 = new javax.swing.JLabel();
        combo_admissionNum = new javax.swing.JComboBox<>();
        check = new javax.swing.JButton();
        mesg = new javax.swing.JLabel();
        delete = new javax.swing.JButton();
        section_txt = new javax.swing.JTextField();
        grade_txt = new javax.swing.JTextField();
        transport_txt = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(204, 255, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Add Student", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 3, 18), new java.awt.Color(0, 51, 204))); // NOI18N

        jLabel1.setForeground(new java.awt.Color(0, 51, 204));
        jLabel1.setText("Student Name");

        jLabel2.setForeground(new java.awt.Color(0, 51, 204));
        jLabel2.setText("Student ID");

        jLabel3.setForeground(new java.awt.Color(0, 51, 204));
        jLabel3.setText("Mother's Name");

        jLabel4.setForeground(new java.awt.Color(0, 51, 204));
        jLabel4.setText("Grade");

        jLabel5.setForeground(new java.awt.Color(0, 51, 204));
        jLabel5.setText("Section");

        jLabel6.setForeground(new java.awt.Color(0, 51, 204));
        jLabel6.setText("Father's Name");

        jLabel7.setForeground(new java.awt.Color(0, 51, 204));
        jLabel7.setText("Father's Pn.No.");

        jLabel8.setForeground(new java.awt.Color(0, 51, 204));
        jLabel8.setText("Mother's Pn.No.");

        jLabel9.setForeground(new java.awt.Color(0, 51, 204));
        jLabel9.setText("Residential Address");

        jLabel10.setForeground(new java.awt.Color(0, 51, 204));
        jLabel10.setText("Blood Group");

        jLabel12.setForeground(new java.awt.Color(0, 51, 204));
        jLabel12.setText("School Transport");

        jLabel13.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Untitled drawing (5).png"))); // NOI18N
        jLabel13.setText("jLabel13");

        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/image/Untitled drawing (2).png"))); // NOI18N
        jLabel15.setText("jLabel15");

        admission_txt.setEditable(false);
        admission_txt.setToolTipText("Admission number is not Editable");
        admission_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                admission_txtActionPerformed(evt);
            }
        });

        studentName_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                studentName_txtActionPerformed(evt);
            }
        });

        fatherNo_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fatherNo_txtActionPerformed(evt);
            }
        });

        motherName_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                motherName_txtActionPerformed(evt);
            }
        });

        fatherName_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                fatherName_txtActionPerformed(evt);
            }
        });

        bloodGrp_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bloodGrp_txtActionPerformed(evt);
            }
        });

        motherNo_txt.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                motherNo_txtActionPerformed(evt);
            }
        });

        Update_btn.setBackground(new java.awt.Color(225, 223, 223));
        Update_btn.setForeground(new java.awt.Color(0, 51, 204));
        Update_btn.setText("Update");
        Update_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Update_btnActionPerformed(evt);
            }
        });

        Back.setBackground(new java.awt.Color(225, 223, 223));
        Back.setForeground(new java.awt.Color(0, 51, 204));
        Back.setText("Back");
        Back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BackActionPerformed(evt);
            }
        });

        residentialAddress_txt.setColumns(20);
        residentialAddress_txt.setRows(5);
        jScrollPane2.setViewportView(residentialAddress_txt);

        jLabel16.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(0, 51, 204));
        jLabel16.setText("SELECT STUDENT ADMISSION NUMBER");

        combo_admissionNum.setModel(new javax.swing.DefaultComboBoxModel(new String[] { }));

        check.setBackground(new java.awt.Color(225, 223, 223));
        check.setForeground(new java.awt.Color(0, 51, 204));
        check.setText("Check");
        check.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                checkActionPerformed(evt);
            }
        });

        mesg.setText("jLabel11");

        delete.setBackground(new java.awt.Color(225, 223, 223));
        delete.setForeground(new java.awt.Color(0, 51, 204));
        delete.setText("Delete");
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(249, 249, 249)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 207, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(83, 83, 83)
                                .addComponent(jLabel12)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(transport_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 294, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel3)
                                .addGap(38, 38, 38)
                                .addComponent(motherName_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel4)
                                    .addComponent(jLabel1)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel6)
                                    .addComponent(jLabel7))
                                .addGap(40, 40, 40)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(fatherName_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(fatherNo_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(studentName_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(admission_txt, javax.swing.GroupLayout.PREFERRED_SIZE, 228, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(section_txt, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 87, Short.MAX_VALUE)
                                        .addComponent(grade_txt, javax.swing.GroupLayout.Alignment.LEADING))))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel8)
                                    .addComponent(jLabel10)
                                    .addComponent(jLabel9))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(delete)
                                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(bloodGrp_txt, javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(motherNo_txt)
                                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 228, Short.MAX_VALUE)))))
                        .addGap(12, 12, 12)
                        .addComponent(jLabel14))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(Back)
                        .addGap(38, 38, 38)
                        .addComponent(Update_btn))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(mesg, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(combo_admissionNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(81, 81, 81)
                                .addComponent(check)))))
                .addContainerGap(55, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(mesg)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(combo_admissionNum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(check))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel15, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(admission_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(studentName_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel1))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(grade_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(section_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(fatherName_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(fatherNo_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel7))
                        .addGap(6, 6, 6)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(motherName_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(9, 9, 9)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel8)
                            .addComponent(motherNo_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(bloodGrp_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12)
                            .addComponent(transport_txt, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Update_btn)
                            .addComponent(Back))
                        .addGap(30, 30, 30))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(delete)
                        .addContainerGap(30, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 802, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 21, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 21, Short.MAX_VALUE)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 672, Short.MAX_VALUE)
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void admission_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_admission_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_admission_txtActionPerformed

    private void studentName_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_studentName_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_studentName_txtActionPerformed

    private void fatherNo_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fatherNo_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fatherNo_txtActionPerformed

    private void motherName_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_motherName_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_motherName_txtActionPerformed

    private void fatherName_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_fatherName_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_fatherName_txtActionPerformed

    private void bloodGrp_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bloodGrp_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bloodGrp_txtActionPerformed

    private void motherNo_txtActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_motherNo_txtActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_motherNo_txtActionPerformed

    private void Update_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Update_btnActionPerformed
    
       
        this.name=studentName_txt.getText();
        this.father_name=fatherName_txt.getText();
        this.father_no=fatherNo_txt.getText();
        this.mother_name=motherName_txt.getText();
        this.mother_no=motherNo_txt.getText();
        this.blood_grp=bloodGrp_txt.getText();
        this.address=residentialAddress_txt.getText();
        this.grade=grade_txt.getText();
        this.section=section_txt.getText();
        this.transport=transport_txt.getText();
        try
        {
            Class.forName("java.sql.DriverManager");
            Connection con=obj.getConnection();
            Statement st=con.createStatement();
            
            ResultSet r=st.executeQuery("select * from student_details");
                        while(r.next())
                        {
                           //if unique student id from databse table is matched with textfield then updation will happen in Login_tbl.sql and Studentdetail.sql
                          if(r.getInt(1)==Integer.parseInt(this.combo_admissionNum.getSelectedItem().toString()) )
                          {
                          //int x=st.executeUpdate("update student_details set first_name ='"+this.firstname+"',last_name='"+this.lastname+"',contact_number="+this.contactno+""
                         int x=st.executeUpdate("update student_details set studen_name='"+this.name+"',father_name='"+this.father_name+"',father_phone='"+this.father_no+"',mother_name='"+this.mother_name+"',mother_phone='"+this.mother_no+"',blood_group='"+this.blood_grp+"',residential_adress='"+this.address+"',school_transport='"+this.transport+"',grade='"+this.grade+"',section='"+this.section+"' where admission_no="+Integer.parseInt(this.combo_admissionNum.getSelectedItem().toString()) );  
   
                                  
                                  if(x>0 ) {
                          javax.swing.JOptionPane.showMessageDialog(this,"Details has been updated");
                            new RemoveUpdateStudent().setVisible(true);
                                this.dispose();
                         
                           } 
                          else
                              JOptionPane.showMessageDialog(this,"Something went Wrong!");
                          }
                        }
                          }catch(Exception e) {
                             e.printStackTrace(); }
         
            
            
            
            
        
        
        
        
    }//GEN-LAST:event_Update_btnActionPerformed

    private void BackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BackActionPerformed
        if(Login.category.equals("Teacher")){
                            DashboardTeacher dt = new DashboardTeacher();
                            dt.show();
                             this.dispose();
        
                            }
                              else if(Login.category.equals("Admin")){
                              DashboardAdmin da = new DashboardAdmin();
                              da.show();
                              this.dispose();
        
                            } 
    }//GEN-LAST:event_BackActionPerformed

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed
        try
        {
            Class.forName("java.sql.DriverManager");
            Connection con=obj.getConnection();
            Statement st=con.createStatement();
           int x=st.executeUpdate("delete from student_details where admission_no="+Integer.parseInt(combo_admissionNum.getSelectedItem().toString()))  ;     
        if(x>0)
        {
            JOptionPane.showMessageDialog(this,"Student Details has been deleted successfully!");
            new RemoveUpdateStudent().setVisible(true);
            this.dispose();
        }else{
            JOptionPane.showMessageDialog(this, "Unsuccessful operation!...contact Admin");
        }
        
        }catch(Exception e){
            JOptionPane.showMessageDialog(this, e.getMessage());
            e.printStackTrace();
        }
        
        
    }//GEN-LAST:event_deleteActionPerformed

    private void checkActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_checkActionPerformed
       
      try{
                    
                    Class.forName("java.sql.DriverManager");
                    Connection con = obj.getConnection();
                    Statement st=con.createStatement();
               
                   
                   ResultSet r=st.executeQuery("select * from student_details where admission_no ="+combo_admissionNum.getSelectedItem().toString());
                                  
                   
                    
          while(r.next()){
               
                String admission= r.getString(1);
                String name = r.getString(2);
                String grade = r.getString(10);
                String section = r.getString(11);
                String father_name = r.getString(3);
                String father_no = r.getString(4);
                String mother_name = r.getString(5);
                String mother_no = r.getString(6);
                String blood_grp = r.getString(7);
                String address = r.getString(8);
                String transport = r.getString(9);
                  admission_txt.setText(admission);
                  studentName_txt.setText(name);
                  grade_txt.setText(grade);
                  section_txt.setText(section);
                  fatherName_txt.setText(father_name);     
                  fatherNo_txt.setText(father_no);
                  motherName_txt.setText(mother_name);
                  motherNo_txt.setText(mother_no);
                  bloodGrp_txt.setText(blood_grp);
                  residentialAddress_txt.setText(address);
                  transport_txt.setText(transport);
            }
      }catch(Exception e)
      {
          e.printStackTrace();
          JOptionPane.showMessageDialog(this, "Technical Error ");
      }
    }//GEN-LAST:event_checkActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RemoveUpdateStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RemoveUpdateStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RemoveUpdateStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RemoveUpdateStudent.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        
        };
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Back;
    private javax.swing.JButton Update_btn;
    private javax.swing.JTextField admission_txt;
    private javax.swing.JTextField bloodGrp_txt;
    private javax.swing.JButton check;
    private javax.swing.JComboBox<String> combo_admissionNum;
    private javax.swing.JButton delete;
    private javax.swing.JTextField fatherName_txt;
    private javax.swing.JTextField fatherNo_txt;
    private javax.swing.JTextField grade_txt;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel mesg;
    private javax.swing.JTextField motherName_txt;
    private javax.swing.JTextField motherNo_txt;
    private javax.swing.JTextArea residentialAddress_txt;
    private javax.swing.JTextField section_txt;
    private javax.swing.JTextField studentName_txt;
    private javax.swing.JTextField transport_txt;
    // End of variables declaration//GEN-END:variables
        }

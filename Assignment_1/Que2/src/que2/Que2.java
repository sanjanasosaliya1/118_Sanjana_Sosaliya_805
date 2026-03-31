/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package que2;

/**
 *
 * @author root
 */

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

class Address {
    private String name;
    private String homeAddress;
    private String homePhone;
    private String businessAddress;
    private String businessPhone;
    private String fax;
    private String mobile;
    private String pager;

    public Address(String name, String homeAddress, String homePhone,
                   String businessAddress, String businessPhone,
                   String fax, String mobile, String pager) {
        this.name = name;
        this.homeAddress = homeAddress;
        this.homePhone = homePhone;
        this.businessAddress = businessAddress;
        this.businessPhone = businessPhone;
        this.fax = fax;
        this.mobile = mobile;
        this.pager = pager;
    }

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getHomeAddress() { return homeAddress; }
    public void setHomeAddress(String homeAddress) { this.homeAddress = homeAddress; }

    public String getHomePhone() { return homePhone; }
    public void setHomePhone(String homePhone) { this.homePhone = homePhone; }

    public String getBusinessAddress() { return businessAddress; }
    public void setBusinessAddress(String businessAddress) { this.businessAddress = businessAddress; }

    public String getBusinessPhone() { return businessPhone; }
    public void setBusinessPhone(String businessPhone) { this.businessPhone = businessPhone; }

    public String getFax() { return fax; }
    public void setFax(String fax) { this.fax = fax; }

    public String getMobile() { return mobile; }
    public void setMobile(String mobile) { this.mobile = mobile; }

    public String getPager() { return pager; }
    public void setPager(String pager) { this.pager = pager; }

    @Override
    public String toString() {
        return name;
    }
}
public class Que2 extends JFrame{
    ArrayList<Address> addressList = new ArrayList<>();
    DefaultListModel<Address> listModel = new DefaultListModel<>();
    JList<Address> list = new JList<>(listModel);

    JTextField txtName, txtHomeAddr, txtHomePhone,
            txtBizAddr, txtBizPhone, txtFax, txtMobile, txtPager;
    
     public Que2() {
        setTitle("Address Book");
        setSize(800, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Left Panel (List)
        add(new JScrollPane(list), BorderLayout.WEST);

        // Center Panel (Form)
        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));

        txtName = new JTextField();
        txtHomeAddr = new JTextField();
        txtHomePhone = new JTextField();
        txtBizAddr = new JTextField();
        txtBizPhone = new JTextField();
        txtFax = new JTextField();
        txtMobile = new JTextField();
        txtPager = new JTextField();

        panel.add(new JLabel("Name")); panel.add(txtName);
        panel.add(new JLabel("Home Address")); panel.add(txtHomeAddr);
        panel.add(new JLabel("Home Phone")); panel.add(txtHomePhone);
        panel.add(new JLabel("Business Address")); panel.add(txtBizAddr);
        panel.add(new JLabel("Business Phone")); panel.add(txtBizPhone);
        panel.add(new JLabel("Fax")); panel.add(txtFax);
        panel.add(new JLabel("Mobile")); panel.add(txtMobile);
        panel.add(new JLabel("Pager")); panel.add(txtPager);

        add(panel, BorderLayout.CENTER);

        // Bottom Panel (Buttons)
        JPanel btnPanel = new JPanel();

        JButton btnAdd = new JButton("Add");
        JButton btnUpdate = new JButton("Update");
        JButton btnDelete = new JButton("Delete");
        JButton btnFind = new JButton("Find");

        btnPanel.add(btnAdd);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnDelete);
        btnPanel.add(btnFind);

        add(btnPanel, BorderLayout.SOUTH);

        // Button Actions
        btnAdd.addActionListener(e -> addRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnFind.addActionListener(e -> findRecord());

        list.addListSelectionListener(e -> showSelected());
    }

    // =========================
    // Operations
    // =========================
    private void addRecord() {
        Address a = new Address(
                txtName.getText(),
                txtHomeAddr.getText(),
                txtHomePhone.getText(),
                txtBizAddr.getText(),
                txtBizPhone.getText(),
                txtFax.getText(),
                txtMobile.getText(),
                txtPager.getText()
        );
        addressList.add(a);
        listModel.addElement(a);
        clearFields();
    }

    private void updateRecord() {
        int index = list.getSelectedIndex();
        if (index >= 0) {
            Address a = addressList.get(index);
            a.setName(txtName.getText());
            a.setHomeAddress(txtHomeAddr.getText());
            a.setHomePhone(txtHomePhone.getText());
            a.setBusinessAddress(txtBizAddr.getText());
            a.setBusinessPhone(txtBizPhone.getText());
            a.setFax(txtFax.getText());
            a.setMobile(txtMobile.getText());
            a.setPager(txtPager.getText());
            list.repaint();
        }
    }

    private void deleteRecord() {
        int index = list.getSelectedIndex();
        if (index >= 0) {
            addressList.remove(index);
            listModel.remove(index);
            clearFields();
        }
    }

    private void findRecord() {
        String name = JOptionPane.showInputDialog(this, "Enter name to search");
        if (name == null) return;

        for (int i = 0; i < addressList.size(); i++) {
            if (addressList.get(i).getName().equalsIgnoreCase(name)) {
                list.setSelectedIndex(i);
                return;
            }
        }
        JOptionPane.showMessageDialog(this, "Record not found");
    }

    private void showSelected() {
        Address a = list.getSelectedValue();
        if (a != null) {
            txtName.setText(a.getName());
            txtHomeAddr.setText(a.getHomeAddress());
            txtHomePhone.setText(a.getHomePhone());
            txtBizAddr.setText(a.getBusinessAddress());
            txtBizPhone.setText(a.getBusinessPhone());
            txtFax.setText(a.getFax());
            txtMobile.setText(a.getMobile());
            txtPager.setText(a.getPager());
        }
    }

    private void clearFields() {
        txtName.setText("");
        txtHomeAddr.setText("");
        txtHomePhone.setText("");
        txtBizAddr.setText("");
        txtBizPhone.setText("");
        txtFax.setText("");
        txtMobile.setText("");
        txtPager.setText("");
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        SwingUtilities.invokeLater(() -> new Que2().setVisible(true));
    }
    
}

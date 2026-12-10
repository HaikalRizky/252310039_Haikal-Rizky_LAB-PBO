package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.SwingConstants;

public class Latihan02 extends JFrame {

    private JTextField txtFullname;
    private JTextField txtEmail;
    private JTextField txtPhone;
    private JRadioButton rbFemale;
    private JRadioButton rbMale;
    private ButtonGroup bgGender;
    private JComboBox<String> cbCitizenship;
    private JButton btnSubmit;

    public Latihan02() {
        setTitle("Latihan 02 - Register");
        setSize(380, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Fullname
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Fullname"), gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        txtFullname = new JTextField(15);
        formPanel.add(txtFullname, gbc);

        // Email
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Email"), gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.7;
        txtEmail = new JTextField(15);
        formPanel.add(txtEmail, gbc);

        // Phone
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Phone"), gbc);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.7;
        txtPhone = new JTextField(15);
        formPanel.add(txtPhone, gbc);

        // Gender
        gbc.gridx = 0; gbc.gridy = 3; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Gender"), gbc);
        gbc.gridx = 1; gbc.gridy = 3; gbc.weightx = 0.7;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        rbFemale = new JRadioButton("Female");
        rbMale = new JRadioButton("Male");
        bgGender = new ButtonGroup();
        bgGender.add(rbFemale);
        bgGender.add(rbMale);
        genderPanel.add(rbFemale);
        genderPanel.add(rbMale);
        formPanel.add(genderPanel, gbc);

        // Citizenship
        gbc.gridx = 0; gbc.gridy = 4; gbc.weightx = 0.3;
        formPanel.add(new JLabel("Citizenship"), gbc);
        gbc.gridx = 1; gbc.gridy = 4; gbc.weightx = 0.7;
        String[] negara = {"-- Pilih Negara --", "Indonesia", "Malaysia", "Singapore", "Japan", "Other"};
        cbCitizenship = new JComboBox<>(negara);
        formPanel.add(cbCitizenship, gbc);

        // Submit Button
        gbc.gridx = 1; gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;
        btnSubmit = new JButton("Submit");
        formPanel.add(btnSubmit, gbc);

        add(formPanel, BorderLayout.CENTER);

        JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblCopyright.setForeground(Color.GRAY);
        add(lblCopyright, BorderLayout.SOUTH);

        // ActionListener Tombol Submit -> Tampilkan Dialog -> Masuk ke Latihan04
        btnSubmit.addActionListener(e -> prosesSubmit());
    }

    private void prosesSubmit() {
        String fullname = txtFullname.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String gender = rbFemale.isSelected() ? "Female" : (rbMale.isSelected() ? "Male" : "");
        String citizenship = cbCitizenship.getSelectedItem().toString();

        if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty() || gender.isEmpty() || cbCitizenship.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Data tidak boleh kosong. Silakan periksa kembali isian anda.", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            // Simpan data pendaftaran ke akun aktif
            Latihan03.registeredName = fullname;
            Latihan03.registeredEmail = email;

            String hasil = "Data anda adalah:\n"
                         + "Fullname : " + fullname + "\n"
                         + "Email : " + email + "\n"
                         + "Phone : " + phone + "\n"
                         + "Gender : " + gender + "\n"
                         + "Citizenship : " + citizenship;

            JOptionPane.showMessageDialog(this, hasil, "Informasi Biodata", JOptionPane.INFORMATION_MESSAGE);

            // Lanjut ke halaman Form Penilaian Matakuliah PBO (Latihan04)
            new Latihan04().setVisible(true);
            dispose();
        }
    }
}
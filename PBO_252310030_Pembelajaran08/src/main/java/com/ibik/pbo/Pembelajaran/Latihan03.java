package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class Latihan03 extends JFrame {

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkRemember;
    private JButton btnLogin;
    private JButton btnRegister;

    // Kredensial default + bisa diperbarui dari Form Register
    public static String registeredEmail = "abdillahhh003@gmail.com";
    public static String registeredPassword = "252310039";
    public static String registeredName = "Muhammad Haikal Rizky Abdillah";

    public Latihan03() {
        setTitle("Latihan 03 - Login");
        setSize(380, 230);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Email
        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        panel.add(new JLabel("Email"), gbc);

        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        txtEmail = new JTextField(15);
        panel.add(txtEmail, gbc);

        // Password
        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        panel.add(new JLabel("Password"), gbc);

        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.7;
        txtPassword = new JPasswordField(15);
        panel.add(txtPassword, gbc);

        // Remember Password
        gbc.gridx = 1; gbc.gridy = 2;
        chkRemember = new JCheckBox("Remember Password");
        panel.add(chkRemember, gbc);

        // Tombol Register & Login
        gbc.gridx = 1; gbc.gridy = 3;
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        btnRegister = new JButton("Register");
        btnLogin = new JButton("Login");
        btnPanel.add(btnRegister);
        btnPanel.add(btnLogin);
        panel.add(btnPanel, gbc);

        add(panel);

        // ActionListener Tombol Login -> Pindah ke Latihan04
        btnLogin.addActionListener(e -> prosesLogin());

        // ActionListener Tombol Register -> Pindah ke Latihan02
        btnRegister.addActionListener(e -> {
            new Latihan02().setVisible(true);
            dispose(); // Tutup form login
        });
    }

    private void prosesLogin() {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silahkan mengisi data dengan benar", "Peringatan", JOptionPane.WARNING_MESSAGE);
        } else if (!email.equalsIgnoreCase(registeredEmail) || !password.equals(registeredPassword)) {
            JOptionPane.showMessageDialog(this, "Data yang anda masukan salah", "Error", JOptionPane.ERROR_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Selamat Datang " + registeredName, "Login Berhasil", JOptionPane.INFORMATION_MESSAGE);
            // Buka Form Penilaian (Latihan04) dan tutup halaman Login
            new Latihan04().setVisible(true);
            dispose();
        }
    }
}
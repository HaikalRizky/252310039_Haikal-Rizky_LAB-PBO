package com.ibik.pbo.Pembelajaran;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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

    // Data kredensial yang valid sesuai ketentuan soal
    private final String VALID_EMAIL = "abdillahhh003@gmail.com";
    private final String VALID_PASSWORD = "252310039";
    private final String NAMA_LENGKAP = "Muhammad Haikal Rizky Abdillah";

    public Latihan03() {
        // Pengaturan dasar JFrame
        setTitle("Latihan 03");
        setSize(360, 220);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Input Email
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Email"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        txtEmail = new JTextField(15);
        panel.add(txtEmail, gbc);

        // 2. Input Password
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        panel.add(new JLabel("Password"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        txtPassword = new JPasswordField(15);
        panel.add(txtPassword, gbc);

        // 3. Checkbox Remember Password
        gbc.gridx = 1;
        gbc.gridy = 2;
        chkRemember = new JCheckBox("Remember Password");
        panel.add(chkRemember, gbc);

        // 4. Tombol Login
        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.WEST;
        btnLogin = new JButton("Login");
        panel.add(btnLogin, gbc);

        add(panel);

        // Event klik tombol Login
        btnLogin.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesLogin();
            }
        });
    }

    private void prosesLogin() {
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword()).trim();

        // Kondisi 1: Jika salah satu isian kosong (tidak terpenuhi)
        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Silahkan mengisi data dengan benar",
                "Peringatan",
                JOptionPane.WARNING_MESSAGE
            );
        } 
        // Kondisi 2: Jika email atau password tidak sesuai dengan email & NPM
        else if (!email.equalsIgnoreCase(VALID_EMAIL) || !password.equals(VALID_PASSWORD)) {
            JOptionPane.showMessageDialog(
                this,
                "Data yang anda masukan salah",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        } 
        // Kondisi 3: Jika semua kondisi benar
        else {
            JOptionPane.showMessageDialog(
                this,
                "Selamat Datang " + NAMA_LENGKAP,
                "Login Berhasil",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        Latihan03 frame = new Latihan03();
        frame.setVisible(true);
    }
}
package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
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
        // Pengaturan dasar JFrame
        setTitle("Latihan 02");
        setSize(380, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel Form Utama
        JPanel formPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 10, 6, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // 1. Fullname
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Fullname"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.weightx = 0.7;
        txtFullname = new JTextField(15);
        formPanel.add(txtFullname, gbc);

        // 2. Email
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Email"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 0.7;
        txtEmail = new JTextField(15);
        formPanel.add(txtEmail, gbc);

        // 3. Phone
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Phone"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 0.7;
        txtPhone = new JTextField(15);
        formPanel.add(txtPhone, gbc);

        // 4. Gender (JRadioButton)
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Gender"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 3;
        gbc.weightx = 0.7;
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        rbFemale = new JRadioButton("Female");
        rbMale = new JRadioButton("Male");
        bgGender = new ButtonGroup();
        bgGender.add(rbFemale);
        bgGender.add(rbMale);
        genderPanel.add(rbFemale);
        genderPanel.add(rbMale);
        formPanel.add(genderPanel, gbc);

        // 5. Citizenship (JComboBox)
        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.weightx = 0.3;
        formPanel.add(new JLabel("Citizenship"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 4;
        gbc.weightx = 0.7;
        String[] negara = {"-- Pilih Negara --", "Indonesia", "Malaysia", "Singapore", "Japan", "Other"};
        cbCitizenship = new JComboBox<>(negara);
        formPanel.add(cbCitizenship, gbc);

        // 6. Tombol Submit
        gbc.gridx = 1;
        gbc.gridy = 5;
        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.NONE;
        btnSubmit = new JButton("Submit");
        formPanel.add(btnSubmit, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Footer Copyright sesuai gambar
        JLabel lblCopyright = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);
        lblCopyright.setFont(new Font("SansSerif", Font.PLAIN, 10));
        lblCopyright.setForeground(Color.GRAY);
        add(lblCopyright, BorderLayout.SOUTH);

        // Event Handler saat tombol Submit diklik
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prosesSubmit();
            }
        });
    }

    private void prosesSubmit() {
        String fullname = txtFullname.getText().trim();
        String email = txtEmail.getText().trim();
        String phone = txtPhone.getText().trim();
        String gender = "";
        if (rbFemale.isSelected()) {
            gender = "Female";
        } else if (rbMale.isSelected()) {
            gender = "Male";
        }
        String citizenship = cbCitizenship.getSelectedItem().toString();

        // Kondisi 1: Jika salah satu isian kosong / belum dipilih
        if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty() || gender.isEmpty() || cbCitizenship.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(
                this,
                "Data tidak boleh kosong. Silakan periksa kembali isian anda.",
                "Error",
                JOptionPane.ERROR_MESSAGE
            );
        } else {
            // Kondisi 2: Jika seluruh isian terpenuhi, tampilkan seluruh data di Kotak Dialog
            String hasil = "Biodata Berhasil Disimpan:\n\n"
                         + "Fullname     : " + fullname + "\n"
                         + "Email        : " + email + "\n"
                         + "Phone        : " + phone + "\n"
                         + "Gender       : " + gender + "\n"
                         + "Citizenship  : " + citizenship;

            JOptionPane.showMessageDialog(
                this,
                hasil,
                "Informasi Biodata",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    public static void main(String[] args) {
        Latihan02 frame = new Latihan02();
        frame.setVisible(true);
    }
}
package com.ibik.pbo.Pembelajaran;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Latihan01 extends JFrame {

    public Latihan01() {
        // Pengaturan dasar JFrame
        setTitle("Latihan 01");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Posisi window di tengah layar

        // Panel dengan tata letak FlowLayout (sejajar dan otomatis turun baris)
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout(FlowLayout.CENTER, 15, 15));

        // Membuat 3 buah JButton sesuai gambar
        JButton btnHallo = new JButton("ハロー");
        JButton btnEveryone = new JButton("everyone");
        JButton btnIbik = new JButton("IBIK");

        // Event klik untuk tombol "ハロー"
        btnHallo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    null,
                    "ハロー is a word for 'Hello'",
                    "You just click ハロー",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Event klik untuk tombol "everyone"
        btnEveryone.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    null,
                    "everyone is a word for 'Everyone'",
                    "You just click everyone",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Event klik untuk tombol "IBIK"
        btnIbik.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                    null,
                    "IBIK is an acronym for 'Institut Bisnis dan Informatika Kesatuan'",
                    "You just click IBIK",
                    JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        // Menambahkan tombol ke dalam panel, lalu panel ke dalam JFrame
        panel.add(btnHallo);
        panel.add(btnEveryone);
        panel.add(btnIbik);
        add(panel);
    }

    public static void main(String[] args) {
        // Menjalankan frame agar tampil di layar
        Latihan01 frame = new Latihan01();
        frame.setVisible(true);
    }
}
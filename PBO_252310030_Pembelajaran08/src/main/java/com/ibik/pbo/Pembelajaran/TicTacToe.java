package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

public class TicTacToe extends JFrame implements MouseListener {

    private JLabel lblScore;
    private JLabel[][] kotak = new JLabel[3][3];
    private boolean giliranX = true; // true = giliran X, false = giliran O
    private int scoreX = 0;
    private int scoreO = 0;

    public TicTacToe() {
        // Pengaturan dasar JFrame
        setTitle("Tic Tac Toe");
        setSize(320, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(5, 5));

        // Panel Header untuk Judul & Skor ("Score X: 0 O: 0")
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        lblScore = new JLabel("Score X: 0   O: 0", SwingConstants.CENTER);
        lblScore.setFont(new Font("SansSerif", Font.BOLD, 14));
        headerPanel.add(lblScore, BorderLayout.CENTER);
        add(headerPanel, BorderLayout.NORTH);

        // Panel Grid 3x3 untuk Papan Permainan
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        for (int baris = 0; baris < 3; baris++) {
            for (int kolom = 0; kolom < 3; kolom++) {
                kotak[baris][kolom] = new JLabel("", SwingConstants.CENTER);
                kotak[baris][kolom].setFont(new Font("SansSerif", Font.BOLD, 28));
                kotak[baris][kolom].setOpaque(true);
                kotak[baris][kolom].setBackground(Color.WHITE);
                kotak[baris][kolom].setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
                
                // Daftarkan MouseListener ke setiap kotak
                kotak[baris][kolom].addMouseListener(this);
                boardPanel.add(kotak[baris][kolom]);
            }
        }

        add(boardPanel, BorderLayout.CENTER);
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        JLabel kotakDiklik = (JLabel) e.getSource();

        // Abaikan jika kotak sudah terisi X atau O
        if (!kotakDiklik.getText().isEmpty()) {
            return;
        }

        // Isi kotak sesuai giliran pemain
        if (giliranX) {
            kotakDiklik.setText("X");
            kotakDiklik.setForeground(Color.BLACK);
        } else {
            kotakDiklik.setText("O");
            kotakDiklik.setForeground(Color.BLUE);
        }

        // Cek apakah ada pemenang atau seri
        if (cekPemenang()) {
            String pemenang = giliranX ? "X" : "O";
            if (giliranX) {
                scoreX++;
            } else {
                scoreO++;
            }
            updateSkor();

            // Tampilkan dialog sesuai gambar ("X got point 1" / "O got point 1")
            JOptionPane.showMessageDialog(
                this,
                pemenang + " got point 1",
                "Message",
                JOptionPane.INFORMATION_MESSAGE
            );
            resetPapan();
        } else if (isPapanPenuh()) {
            JOptionPane.showMessageDialog(
                this,
                "Permainan Seri (Draw)!",
                "Message",
                JOptionPane.INFORMATION_MESSAGE
            );
            resetPapan();
        } else {
            // Ganti giliran pemain
            giliranX = !giliranX;
        }
    }

    private boolean cekPemenang() {
        String simbol = giliranX ? "X" : "O";

        // Cek 3 baris & 3 kolom
        for (int i = 0; i < 3; i++) {
            if (kotak[i][0].getText().equals(simbol) &&
                kotak[i][1].getText().equals(simbol) &&
                kotak[i][2].getText().equals(simbol)) {
                return true;
            }
            if (kotak[0][i].getText().equals(simbol) &&
                kotak[1][i].getText().equals(simbol) &&
                kotak[2][i].getText().equals(simbol)) {
                return true;
            }
        }

        // Cek 2 diagonal
        if (kotak[0][0].getText().equals(simbol) &&
            kotak[1][1].getText().equals(simbol) &&
            kotak[2][2].getText().equals(simbol)) {
            return true;
        }
        if (kotak[0][2].getText().equals(simbol) &&
            kotak[1][1].getText().equals(simbol) &&
            kotak[2][0].getText().equals(simbol)) {
            return true;
        }

        return false;
    }

    private boolean isPapanPenuh() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (kotak[i][j].getText().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    private void updateSkor() {
        lblScore.setText("Score X: " + scoreX + "   O: " + scoreO);
    }

    private void resetPapan() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                kotak[i][j].setText("");
            }
        }
        giliranX = true;
    }

    // Method wajib dari interface MouseListener
    @Override
    public void mousePressed(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        TicTacToe game = new TicTacToe();
        game.setVisible(true);
    }
}
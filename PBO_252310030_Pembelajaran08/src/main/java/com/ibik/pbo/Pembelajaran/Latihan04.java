package com.ibik.pbo.Pembelajaran;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableModel;

public class Latihan04 extends JFrame {

    private JTextField txtNpm, txtNama;
    private JRadioButton rbA, rbB, rbC, rbD, rbE, rbF;
    private ButtonGroup bgNilai;
    private JButton btnSave, btnDelete, btnClear;
    private JTable table;
    private DefaultTableModel tableModel;

    public Latihan04() {
        setTitle("Latihan 04");
        setSize(720, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemExit = new JMenuItem("Exit");
        menuFile.add(itemNew);
        menuFile.add(itemSave);
        menuFile.addSeparator();
        menuFile.add(itemExit);

        menuBar.add(menuFile);
        menuBar.add(new JMenu("Edit"));
        menuBar.add(new JMenu("Help"));
        setJMenuBar(menuBar);

        // Judul
        JLabel lblJudul = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        lblJudul.setFont(new Font("SansSerif", Font.BOLD, 16));
        lblJudul.setBorder(BorderFactory.createEmptyBorder(10, 0, 5, 0));
        add(lblJudul, BorderLayout.NORTH);

        // Panel Utama
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Panel Form Kiri
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("Form Mahasiswa"));
        GridBagConstraints fgbc = new GridBagConstraints();
        fgbc.insets = new Insets(6, 8, 6, 8);
        fgbc.fill = GridBagConstraints.HORIZONTAL;
        fgbc.anchor = GridBagConstraints.WEST;

        fgbc.gridx = 0; fgbc.gridy = 0;
        formPanel.add(new JLabel("NPM"), fgbc);
        fgbc.gridx = 0; fgbc.gridy = 1;
        txtNpm = new JTextField(18);
        formPanel.add(txtNpm, fgbc);

        fgbc.gridx = 0; fgbc.gridy = 2;
        formPanel.add(new JLabel("Nama"), fgbc);
        fgbc.gridx = 0; fgbc.gridy = 3;
        txtNama = new JTextField(18);
        formPanel.add(txtNama, fgbc);

        fgbc.gridx = 0; fgbc.gridy = 4;
        formPanel.add(new JLabel("Nilai"), fgbc);
        fgbc.gridx = 0; fgbc.gridy = 5;
        JPanel radioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        rbA = new JRadioButton("A"); rbB = new JRadioButton("B"); rbC = new JRadioButton("C");
        rbD = new JRadioButton("D"); rbE = new JRadioButton("E"); rbF = new JRadioButton("F");
        bgNilai = new ButtonGroup();
        bgNilai.add(rbA); bgNilai.add(rbB); bgNilai.add(rbC);
        bgNilai.add(rbD); bgNilai.add(rbE); bgNilai.add(rbF);
        radioPanel.add(rbA); radioPanel.add(rbB); radioPanel.add(rbC);
        radioPanel.add(rbD); radioPanel.add(rbE); radioPanel.add(rbF);
        formPanel.add(radioPanel, fgbc);

        fgbc.gridx = 0; fgbc.gridy = 6;
        fgbc.insets = new Insets(15, 5, 5, 5);
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        btnSave = new JButton("Save");
        btnDelete = new JButton("Delete");
        btnClear = new JButton("Clear");
        btnPanel.add(btnSave); btnPanel.add(btnDelete); btnPanel.add(btnClear);
        formPanel.add(btnPanel, fgbc);

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.4; gbc.weighty = 1.0;
        mainPanel.add(formPanel, gbc);

        // Panel Tabel Kanan
        String[] kolom = {"NPM", "Nama", "Nilai"};
        Object[][] dataAwal = {
            {"212310018", "FATHURAHMAN AL FARIDZI", "B"},
            {"212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C"},
            {"212310020", "MUHAMMAD SUBHAN RIZKI AFIA", "A"}
        };
        tableModel = new DefaultTableModel(dataAwal, kolom);
        table = new JTable(tableModel);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.6; gbc.weighty = 1.0;
        mainPanel.add(new JScrollPane(table), gbc);

        add(mainPanel, BorderLayout.CENTER);

        // Event Listeners
        ActionListener aksiSave = e -> simpanData();
        btnSave.addActionListener(aksiSave);
        itemSave.addActionListener(aksiSave);

        btnDelete.addActionListener(e -> hapusData());

        ActionListener aksiClear = e -> bersihkanForm();
        btnClear.addActionListener(aksiClear);
        itemNew.addActionListener(aksiClear);

        // File -> Exit kembali ke halaman Login
        itemExit.addActionListener(e -> {
            new Latihan03().setVisible(true);
            dispose();
        });

        table.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    txtNpm.setText(tableModel.getValueAt(row, 0).toString());
                    txtNama.setText(tableModel.getValueAt(row, 1).toString());
                    pilihRadioNilai(tableModel.getValueAt(row, 2).toString());
                }
            }
        });
    }

    private void simpanData() {
        String npm = txtNpm.getText().trim();
        String nama = txtNama.getText().trim();
        String nilai = getNilaiTerpilih();

        if (npm.isEmpty() || nama.isEmpty() || nilai.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data NPM, Nama, dan Nilai tidak boleh kosong!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0 && tableModel.getValueAt(selectedRow, 0).toString().equals(npm)) {
            tableModel.setValueAt(nama, selectedRow, 1);
            tableModel.setValueAt(nilai, selectedRow, 2);
            JOptionPane.showMessageDialog(this, "Data berhasil diperbarui!");
        } else {
            tableModel.addRow(new Object[]{npm, nama, nilai});
            JOptionPane.showMessageDialog(this, "Data berhasil disimpan!");
        }
        bersihkanForm();
    }

    private void hapusData() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow >= 0) {
            if (JOptionPane.showConfirmDialog(this, "Hapus data terpilih?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                tableModel.removeRow(selectedRow);
                bersihkanForm();
            }
        } else {
            JOptionPane.showMessageDialog(this, "Pilih baris data di tabel terlebih dahulu!", "Info", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void bersihkanForm() {
        txtNpm.setText("");
        txtNama.setText("");
        bgNilai.clearSelection();
        table.clearSelection();
    }

    private String getNilaiTerpilih() {
        if (rbA.isSelected()) return "A";
        if (rbB.isSelected()) return "B";
        if (rbC.isSelected()) return "C";
        if (rbD.isSelected()) return "D";
        if (rbE.isSelected()) return "E";
        if (rbF.isSelected()) return "F";
        return "";
    }

    private void pilihRadioNilai(String nilai) {
        switch (nilai) {
            case "A": rbA.setSelected(true); break;
            case "B": rbB.setSelected(true); break;
            case "C": rbC.setSelected(true); break;
            case "D": rbD.setSelected(true); break;
            case "E": rbE.setSelected(true); break;
            case "F": rbF.setSelected(true); break;
        }
    }
}
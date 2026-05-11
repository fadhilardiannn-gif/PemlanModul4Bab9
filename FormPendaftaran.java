import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class FormPendaftaran extends JFrame {

    // Komponen Form
    JTextField tfNama, tfTanggal, tfNoDaftar, tfNoTelp, tfEmail;
    JTextArea taAlamat;
    JButton btnSubmit;

    public FormPendaftaran() {

        setTitle("Form Online Data Daftar Ulang Mahasiswa");
        setSize(500, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel utama
        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 255));

        // Judul
        JLabel title = new JLabel("FORM DAFTAR ULANG MAHASISWA");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setBounds(80, 20, 350, 30);
        panel.add(title);

        // Label dan TextField
        JLabel lblNama = new JLabel("Nama Lengkap");
        lblNama.setBounds(40, 80, 120, 25);
        panel.add(lblNama);

        tfNama = new JTextField();
        tfNama.setBounds(180, 80, 220, 25);
        panel.add(tfNama);

        JLabel lblTanggal = new JLabel("Tanggal Lahir");
        lblTanggal.setBounds(40, 120, 120, 25);
        panel.add(lblTanggal);

        tfTanggal = new JTextField();
        tfTanggal.setBounds(180, 120, 220, 25);
        panel.add(tfTanggal);

        JLabel lblNoDaftar = new JLabel("Nomor Pendaftaran");
        lblNoDaftar.setBounds(40, 160, 140, 25);
        panel.add(lblNoDaftar);

        tfNoDaftar = new JTextField();
        tfNoDaftar.setBounds(180, 160, 220, 25);
        panel.add(tfNoDaftar);

        JLabel lblNoTelp = new JLabel("No. Telp");
        lblNoTelp.setBounds(40, 200, 120, 25);
        panel.add(lblNoTelp);

        tfNoTelp = new JTextField();
        tfNoTelp.setBounds(180, 200, 220, 25);
        panel.add(tfNoTelp);

        JLabel lblAlamat = new JLabel("Alamat");
        lblAlamat.setBounds(40, 240, 120, 25);
        panel.add(lblAlamat);

        taAlamat = new JTextArea();
        JScrollPane scrollAlamat = new JScrollPane(taAlamat);
        scrollAlamat.setBounds(180, 240, 220, 70);
        panel.add(scrollAlamat);

        JLabel lblEmail = new JLabel("E-mail");
        lblEmail.setBounds(40, 330, 120, 25);
        panel.add(lblEmail);

        tfEmail = new JTextField();
        tfEmail.setBounds(180, 330, 220, 25);
        panel.add(tfEmail);

        // Tombol Submit
        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(180, 370, 100, 30);
        panel.add(btnSubmit);

        // Event tombol
        btnSubmit.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                // Validasi form kosong
                if (tfNama.getText().isEmpty() ||
                        tfTanggal.getText().isEmpty() ||
                        tfNoDaftar.getText().isEmpty() ||
                        tfNoTelp.getText().isEmpty() ||
                        taAlamat.getText().isEmpty() ||
                        tfEmail.getText().isEmpty()) {

                    JOptionPane.showMessageDialog(
                            null,
                            "Semua kolom harus diisi!",
                            "Peringatan",
                            JOptionPane.WARNING_MESSAGE
                    );

                } else {

                    // Konfirmasi
                    int pilihan = JOptionPane.showConfirmDialog(
                            null,
                            "Apakah anda yakin data yang Anda isi sudah benar?",
                            "Konfirmasi",
                            JOptionPane.OK_CANCEL_OPTION
                    );

                    // Jika OK
                    if (pilihan == JOptionPane.OK_OPTION) {

                        tampilkanData();

                    }
                }
            }
        });

        add(panel);
    }

    // Method menampilkan data
    public void tampilkanData() {

        JFrame frameData = new JFrame("Data Mahasiswa");
        frameData.setSize(450, 350);
        frameData.setLocationRelativeTo(null);

        JTextArea hasil = new JTextArea();
        hasil.setEditable(false);
        hasil.setFont(new Font("Monospaced", Font.PLAIN, 14));

        hasil.setText(
                "Nama            : " + tfNama.getText() +
                        "\nTanggal Lahir : " + tfTanggal.getText() +
                        "\nNo.Pendaftaran : " + tfNoDaftar.getText() +
                        "\nNo.Telp        : " + tfNoTelp.getText() +
                        "\nAlamat         : " + taAlamat.getText() +
                        "\nE-mail         : " + tfEmail.getText()
        );

        frameData.add(new JScrollPane(hasil));
        frameData.setVisible(true);
    }

    // Main method
    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new FormPendaftaran().setVisible(true);
            }
        });
    }
}
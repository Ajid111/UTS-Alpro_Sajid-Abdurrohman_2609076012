import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class SempoaKalkulator extends JFrame {

    static final int BATANG = 9;
    static final long NILAI_MAKS = 999_999_999L;

    static class Sempoa {
        int[] atas = new int[BATANG]; 
        int[] bawah = new int[BATANG];

        long getNilai() {
            long total = 0;
            for (int r = 0; r < BATANG; r++) {
                int digit = atas[r] * 5 + bawah[r];
                total = total * 10 + digit;
            }
            return total;
        }

        void setNilai(long n) {
            for (int r = BATANG - 1; r >= 0; r--) {
                int digit = (int) (n % 10);
                n /= 10;
                atas[r] = digit >= 5 ? 1 : 0;
                bawah[r] = digit % 5;
            }
        }

        void reset() {
            setNilai(0);
        }

        int digit(int r) {
            return atas[r] * 5 + bawah[r];
        }
    }

    static class PanelSempoa extends JPanel {
        final Sempoa sempoa;
        final Runnable onBerubah;

        static final int JARAK = 64, MARGIN_X = 40;
        static final int BEAD_W = 46, BEAD_H = 26;
        static final int Y_SEKAT = 120, TEBAL_SEKAT = 10;
        static final int Y_ATAS_AKTIF = Y_SEKAT - BEAD_H - 2;
        static final int Y_ATAS_NONAKTIF = 36;
        static final int Y_BAWAH_MULAI = Y_SEKAT + TEBAL_SEKAT + 2;
        static final int Y_BAWAH_GAP = 36;

        PanelSempoa(Sempoa s, Runnable onBerubah) {
            this.sempoa = s;
            this.onBerubah = onBerubah;
            setPreferredSize(new Dimension(MARGIN_X * 2 + JARAK * (BATANG - 1) + 20, 340));
            setBackground(new Color(250, 244, 230));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mousePressed(MouseEvent e) {
                    klik(e.getX(), e.getY());
                }
            });
        }

        int cx(int r) {
            return MARGIN_X + r * JARAK;
        }

        int yAtas(int r) {
            return sempoa.atas[r] == 1 ? Y_ATAS_AKTIF : Y_ATAS_NONAKTIF;
        }

        int yBawah(int r, int i) {
            int y = Y_BAWAH_MULAI + i * (BEAD_H + 2);
            return i < sempoa.bawah[r] ? y : y + Y_BAWAH_GAP;
        }

        void klik(int mx, int my) {
            for (int r = 0; r < BATANG; r++) {
                int x = cx(r) - BEAD_W / 2;
                if (mx < x || mx > x + BEAD_W) continue;

                // manik atas: toggle
                int ya = yAtas(r);
                if (my >= ya && my <= ya + BEAD_H) {
                    sempoa.atas[r] = 1 - sempoa.atas[r];
                    onBerubah.run();
                    repaint();
                    return;
                }
                // manik bawah
                for (int i = 0; i < 4; i++) {
                    int yb = yBawah(r, i);
                    if (my >= yb && my <= yb + BEAD_H) {
                        sempoa.bawah[r] = (i < sempoa.bawah[r]) ? i : i + 1;
                        onBerubah.run();
                        repaint();
                        return;
                    }
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g0) {
            super.paintComponent(g0);
            Graphics2D g = (Graphics2D) g0;
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int lebar = MARGIN_X * 2 + JARAK * (BATANG - 1);

            g.setColor(new Color(110, 70, 35));
            g.setStroke(new BasicStroke(6));
            g.drawRoundRect(10, 12, lebar + 0, 316, 18, 18);

            g.setStroke(new BasicStroke(3));
            g.setColor(new Color(90, 60, 30));
            for (int r = 0; r < BATANG; r++) {
                g.drawLine(cx(r), 16, cx(r), 300);
            }

            g.setColor(new Color(110, 70, 35));
            g.fillRect(10, Y_SEKAT, lebar, TEBAL_SEKAT);

            g.setColor(Color.WHITE);
            for (int r = 0; r < BATANG; r++) {
                if ((BATANG - 1 - r) % 3 == 0) {
                    g.fillOval(cx(r) - 3, Y_SEKAT + 2, 6, 6);
                }
            }

            for (int r = 0; r < BATANG; r++) {
                int x = cx(r) - BEAD_W / 2;
                gambarManik(g, x, yAtas(r), sempoa.atas[r] == 1, new Color(200, 60, 50));
                for (int i = 0; i < 4; i++) {
                    gambarManik(g, x, yBawah(r, i), i < sempoa.bawah[r], new Color(60, 120, 190));
                }
            }

            g.setFont(new Font("SansSerif", Font.BOLD, 18));
            g.setColor(new Color(60, 40, 20));
            for (int r = 0; r < BATANG; r++) {
                String s = String.valueOf(sempoa.digit(r));
                int w = g.getFontMetrics().stringWidth(s);
                g.drawString(s, cx(r) - w / 2, 322);
            }
        }

        private void gambarManik(Graphics2D g, int x, int y, boolean aktif, Color warna) {
            Color c = aktif ? warna : warna.brighter().brighter();
            if (!aktif) c = new Color(c.getRed(), c.getGreen(), c.getBlue(), 150);
            g.setColor(c);
            g.fillRoundRect(x, y, BEAD_W, BEAD_H, 26, 26);
            g.setColor(new Color(40, 25, 10));
            g.setStroke(new BasicStroke(1.5f));
            g.drawRoundRect(x, y, BEAD_W, BEAD_H, 26, 26);
        }
    }

    private final Sempoa sempoa = new Sempoa();
    private final PanelSempoa panel;
    private final JLabel lblNilai = new JLabel("Nilai sempoa: 0");
    private final JLabel lblLayar = new JLabel("Layar: -");
    private final JTextArea log = new JTextArea(8, 40);
    private final JTextField txtInput = new JTextField(10);

    private Long operandA = null;
    private char operator = ' ';

    public SempoaKalkulator() {
        super("Sempoa Kalkulator Tradisional (Soroban)");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        panel = new PanelSempoa(sempoa, this::perbaruiTampilan);
        add(panel, BorderLayout.CENTER);

        JPanel bawah = new JPanel(new BorderLayout(6, 6));
        bawah.setBorder(BorderFactory.createEmptyBorder(4, 10, 10, 10));

        JPanel info = new JPanel(new GridLayout(2, 1));
        lblNilai.setFont(new Font("SansSerif", Font.BOLD, 20));
        lblLayar.setFont(new Font("SansSerif", Font.PLAIN, 15));
        info.add(lblNilai);
        info.add(lblLayar);
        bawah.add(info, BorderLayout.NORTH);

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 4));
        tombol.add(new JLabel("Ketik angka:"));
        tombol.add(txtInput);
        JButton btnPasang = new JButton("Pasang");
        btnPasang.addActionListener(e -> pasangAngka());
        tombol.add(btnPasang);
        for (char op : new char[]{'+', '-', '*', '/'}) {
            String teks = op == '*' ? "×" : op == '/' ? "÷" : String.valueOf(op);
            JButton b = new JButton(teks);
            b.addActionListener(e -> pilihOperator(op));
            tombol.add(b);
        }
        JButton btnSama = new JButton("=");
        btnSama.addActionListener(e -> hitung());
        tombol.add(btnSama);
        JButton btnReset = new JButton("Reset");
        btnReset.addActionListener(e -> resetSemua());
        tombol.add(btnReset);
        bawah.add(tombol, BorderLayout.CENTER);

        log.setEditable(false);
        log.setLineWrap(true);
        log.setWrapStyleWord(true);
        bawah.add(new JScrollPane(log), BorderLayout.SOUTH);

        add(bawah, BorderLayout.SOUTH);

        tulis("Selamat datang! Klik manik untuk mengatur angka.\n"
                + "Manik atas = 5, manik bawah = 1. Geser manik ke arah sekat tengah untuk 'mengaktifkan' nilainya.");

        perbaruiTampilan();
        pack();
        setLocationRelativeTo(null);
    }

    private void perbaruiTampilan() {
        long n = sempoa.getNilai();
        lblNilai.setText("Nilai sempoa: " + String.format("%,d", n).replace(',', '.'));
        if (operandA == null) {
            lblLayar.setText("Layar: -");
        } else {
            lblLayar.setText("Layar: " + operandA + " " + simbol(operator) + " ...");
        }
    }

    private String simbol(char op) {
        return op == '*' ? "×" : op == '/' ? "÷" : String.valueOf(op);
    }

    private void tulis(String s) {
        log.append(s + "\n");
        log.setCaretPosition(log.getDocument().getLength());
    }

    private void pasangAngka() {
        String t = txtInput.getText().trim();
        try {
            long n = Long.parseLong(t);
            if (n < 0 || n > NILAI_MAKS) {
                tulis("! Angka harus 0 sampai " + NILAI_MAKS + " (sempoa punya " + BATANG + " batang).");
                return;
            }
            sempoa.setNilai(n);
            panel.repaint();
            perbaruiTampilan();
            tulis("Angka " + n + " dipasang di sempoa.");
            tulis(penjabaran(n));
        } catch (NumberFormatException ex) {
            tulis("! Input harus berupa bilangan bulat tanpa spasi/huruf.");
        }
    }

    private void pilihOperator(char op) {
        operandA = sempoa.getNilai();
        operator = op;
        sempoa.reset();
        panel.repaint();
        perbaruiTampilan();
        tulis("A = " + operandA + ", operator " + simbol(op)
                + ". Sempoa dikosongkan -> pasang angka B lalu tekan '='.");
    }

    private void hitung() {
        if (operandA == null) {
            tulis("! Pilih operator dulu (+, -, ×, ÷) setelah memasang angka A.");
            return;
        }
        long a = operandA;
        long b = sempoa.getNilai();
        long hasil;
        String keterangan = "";

        switch (operator) {
            case '+':
                hasil = a + b;
                break;
            case '-':
                hasil = a - b;
                if (hasil < 0) {
                    keterangan = " (hasil negatif: sempoa hanya menampilkan nilai mutlak " + Math.abs(hasil) + ")";
                    hasil = Math.abs(hasil);
                }
                break;
            case '*':
                hasil = a * b;
                break;
            default: // '/'
                if (b == 0) {
                    tulis("! Tidak bisa dibagi nol. Pasang angka B yang bukan 0.");
                    return;
                }
                hasil = a / b;
                keterangan = " sisa " + (a % b);
                break;
        }

        if (hasil > NILAI_MAKS) {
            tulis("! Hasil " + hasil + " melebihi kapasitas sempoa (" + NILAI_MAKS + ").");
            return;
        }

        sempoa.setNilai(hasil);
        panel.repaint();
        tulis(a + " " + simbol(operator) + " " + b + " = " + hasil + keterangan);
        tulis(penjabaran(hasil));
        operandA = null;
        operator = ' ';
        perbaruiTampilan();
    }

    private void resetSemua() {
        sempoa.reset();
        operandA = null;
        operator = ' ';
        panel.repaint();
        perbaruiTampilan();
        tulis("Sempoa direset ke 0.");
    }

    private String penjabaran(long n) {
        if (n == 0) return "  0 = semua manik di posisi awal.";
        String[] nama = {"satuan", "puluhan", "ratusan", "ribuan", "puluh ribuan",
                "ratus ribuan", "jutaan", "puluh jutaan", "ratus jutaan"};
        StringBuilder sb = new StringBuilder("  Penjabaran: ");
        boolean pertama = true;
        for (int r = 0; r < BATANG; r++) {
            int d = sempoa.digit(r);
            if (d == 0) continue;
            String bagian = d + " " + nama[BATANG - 1 - r];
            if (d >= 5) bagian += " (1 atas=5 + " + (d - 5) + " bawah)";
            else bagian += " (" + d + " bawah)";
            if (!pertama) sb.append(", ");
            sb.append(bagian);
            pertama = false;
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SempoaKalkulator().setVisible(true));
    }
}
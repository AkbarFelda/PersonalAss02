import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Scanner;

class Pelanggan {
    String nomorAntrian;
    String namaPelanggan;
    int totalBelanja;

    public Pelanggan(String nomorAntrian, String namaPelanggan, int totalBelanja) {
        this.nomorAntrian = nomorAntrian;
        this.namaPelanggan = namaPelanggan;
        this.totalBelanja = totalBelanja;
    }

    @Override
    public String toString() {
        return "Nomor Antrian: " + nomorAntrian + " | Nama: " + namaPelanggan + " | Total Belanja: " + totalBelanja;
    }
}

public class KasirToko {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Pelanggan> antrian = new LinkedList<>(); // Queue untuk antrian pelanggan
        Stack<Pelanggan> riwayatTransaksi = new Stack<>(); // Stack untuk riwayat transaksi
        int pilihan;

        // Tambahkan minimal 5 pelanggan
        antrian.add(new Pelanggan("A001", "Andi", 125000));
        antrian.add(new Pelanggan("A002", "Budi", 150000));
        antrian.add(new Pelanggan("A003", "Cici", 175000));
        antrian.add(new Pelanggan("A004", "Dewi", 200000));
        antrian.add(new Pelanggan("A005", "Eka", 225000));

        do {
            // Menu program
            System.out.println("\n=== SISTEM KASIR TOKO ===");
            System.out.println("1. Tambah Antrian");
            System.out.println("2. Layani Pelanggan");
            System.out.println("3. Tampilkan Antrian");
            System.out.println("4. Lihat Riwayat Transaksi");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine();

            switch (pilihan) {
                case 1:
                    // Menambah antrian pelanggan
                    System.out.print("Masukkan Nomor Antrian: ");
                    String nomorAntrian = scanner.nextLine();
                    System.out.print("Masukkan Nama Pelanggan: ");
                    String namaPelanggan = scanner.nextLine();
                    System.out.print("Masukkan Total Belanja: ");
                    int totalBelanja = scanner.nextInt();
                    antrian.add(new Pelanggan(nomorAntrian, namaPelanggan, totalBelanja));
                    System.out.println("Data pelanggan ditambahkan ke antrian!");
                    break;

                case 2:
                    if (!antrian.isEmpty()) {
                        Pelanggan pelanggan = antrian.poll(); // Ambil pelanggan pertama dari antrian
                        riwayatTransaksi.push(pelanggan); // Simpan transaksi ke stack
                        System.out.println("Melayani pelanggan " + pelanggan.nomorAntrian + " (" + pelanggan.namaPelanggan + ")");
                        System.out.println("Transaksi disimpan ke riwayat.");
                    } else {
                        System.out.println("Antrian kosong, tidak ada pelanggan untuk dilayani.");
                    }
                    break;

                case 3:
                    if (!antrian.isEmpty()) {
                        System.out.println("\nAntrian Pelanggan saat ini:");
                        for (Pelanggan p : antrian) {
                            System.out.println(p);
                        }
                    } else {
                        System.out.println("Antrian kosong.");
                    }
                    break;

                case 4:
                    // Lihat riwayat transaksi (dari terbaru ke lama)
                    if (!riwayatTransaksi.isEmpty()) {
                        System.out.println("\nRiwayat Transaksi:");
                        Stack<Pelanggan> tempStack = (Stack<Pelanggan>) riwayatTransaksi.clone();
                        while (!tempStack.isEmpty()) {
                            System.out.println(tempStack.pop());
                        }
                    } else {
                        System.out.println("Riwayat transaksi kosong.");
                    }
                    break;

                case 5:
                    // Keluar dari program
                    System.out.println("Terima kasih! Keluar dari program.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 5);

        scanner.close();
    }
}
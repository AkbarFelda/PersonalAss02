import java.util.Scanner;

// Class untuk Node
class Node {
    String kodeBuku;
    String judul;
    String penulis;
    Node next;

    public Node(String kodeBuku, String judul, String penulis) {
        this.kodeBuku = kodeBuku;
        this.judul = judul;
        this.penulis = penulis;
        this.next = null;
    }
}

// Class untuk LinkedList
class LinkedList {
    Node head;
    int size;

    public LinkedList() {
        this.head = null;
        this.size = 0;
    }

    // Menambah buku di akhir daftar
    public void tambahBuku(String kodeBuku, String judul, String penulis) {
        if (kodeBuku.length() > 5) {
            System.out.println("Kode Buku maksimal 5 karakter!");
            return;
        }
        Node newNode = new Node(kodeBuku, judul, penulis);
        if (head == null) {
            head = newNode;
        } else {
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }
        size++;
        System.out.println("Data berhasil ditambahkan!");
    }

    // Menghapus buku terakhir
    public void hapusBuku() {
        if (head == null) {
            System.out.println("Tidak ada data untuk dihapus.");
            return;
        }
        if (head.next == null) {
            head = null;
        } else {
            Node current = head;
            while (current.next != null && current.next.next != null) {
                current = current.next;
            }
            current.next = null;
        }
        size--;
        System.out.println("Buku terakhir berhasil dihapus.");
    }

    // Mencari buku berdasarkan kodeBuku
    public void cariBuku(String kodeBuku) {
        Node current = head;
        while (current != null) {
            if (current.kodeBuku.equals(kodeBuku)) {
                System.out.println("Buku ditemukan!");
                System.out.println("Kode: " + current.kodeBuku);
                System.out.println("Judul: " + current.judul);
                System.out.println("Penulis: " + current.penulis);
                return;
            }
            current = current.next;
        }
        System.out.println("Buku tidak ditemukan.");
    }

    // Menampilkan semua buku
    public void tampilkanSemuaBuku() {
        if (head == null) {
            System.out.println("Tidak ada buku dalam daftar.");
            return;
        }
        Node current = head;
        System.out.println("Daftar Buku:");
        while (current != null) {
            System.out.println("Kode: " + current.kodeBuku + " | Judul: " + current.judul + " | Penulis: " + current.penulis);
            current = current.next;
        }
        System.out.println("Total Buku: " + size);
    }
}

public class Perpustakaan {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList daftarBuku = new LinkedList();
        int pilihan;

        do {
            System.out.println("===== SISTEM DATA BUKU =====");
            System.out.println("1. Tambah Buku");
            System.out.println("2. Hapus Buku");
            System.out.println("3. Cari Buku");
            System.out.println("4. Lihat Semua Buku");
            System.out.println("5. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            scanner.nextLine(); // Mengambil newline setelah input angka

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan Kode Buku: ");
                    String kodeBuku = scanner.nextLine();
                    System.out.print("Masukkan Judul: ");
                    String judul = scanner.nextLine();
                    System.out.print("Masukkan Penulis: ");
                    String penulis = scanner.nextLine();
                    daftarBuku.tambahBuku(kodeBuku, judul, penulis);
                    break;
                case 2:
                    daftarBuku.hapusBuku();
                    break;
                case 3:
                    System.out.print("Masukkan Kode Buku yang dicari: ");
                    String kodeCari = scanner.nextLine();
                    daftarBuku.cariBuku(kodeCari);
                    break;
                case 4:
                    daftarBuku.tampilkanSemuaBuku();
                    break;
                case 5:
                    System.out.println("Terima kasih! Keluar dari program.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }

        } while (pilihan != 5);

        scanner.close();
    }
}
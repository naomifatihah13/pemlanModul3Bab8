package latihaninterface;
import java.util.Scanner;;
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int pilihan;
        do {
            System.out.println("\nKamu Mau Jadi Manusia Apa Hewan... Atau Alien? (wkwkwk)");
            System.out.println("1. MANUSIA aja yg mainstream");
            System.out.println("2. Jadi HEWAN seru ga si");
            System.out.println("3. Jadi ALIEN, biar beda dari yang lain");
            System.out.println("0. skip. mau jadi batu aja");
            System.out.print("Pilih doeloe bestie: ");
            pilihan = in.nextInt();
            in.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("\nMasukkan nama: ");
                    String nama = in.nextLine();
                    System.out.print("Masukkan umur: ");
                    int umur = in.nextInt();

                    Manusia m = new Manusia(nama, umur);

                    System.out.println("Iya Kamu Emang Manusia Sihh");
                    m.tampilkanNama();
                    m.tampilkanUmur();
                    m.makan();
                    m.berjalan();
                    m.bersuara();
                    break;
                case 2:
                    Hewan h = new Hewan();

                    System.out.println("\nKamu Ditakdirkan Jadi Hewan, Yeyyy");
                    h.makan();
                    h.berjalan();
                    h.bersuara();
                    break;
                case 3:
                    System.out.print("\nMasukkan nama: ");
                    String namaAlien = in.nextLine();
                    System.out.print("Masukkan umur: ");
                    int umurAlien = in.nextInt();

                    Alien a = new Alien(namaAlien, umurAlien);

                    System.out.println("\nJadi Alien, Keren Bangetttt");
                    a.tampilkanNama();
                    a.tampilkanUmur();
                    a.tampilkanPlanetAsal();
                    a.makan();
                    a.berjalan();
                    a.bersuara();
                    break;
                case 0:
                    System.out.println("\nKamu Memilih Untuk Menjadi Batu, Hmmm... Oke Deh");
                    break;
                default:
                    System.out.println("\nPilih yang bener lah. Kagak ada pilihan ini.");
                    break;
            }
        } while (pilihan != 0);
    }
}

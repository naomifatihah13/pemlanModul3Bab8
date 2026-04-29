package TugasPraktikum.PerusahaanNVMeneer;
import java.util.Scanner;
public class MainPerusahaan {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Halo ... Selamat Datang!");
        System.out.println("==============================");
        System.out.print("Masukkan ID Anda: ");
        int id = in.nextInt();
        in.nextLine();
        System.out.print("Masukkan Nama Anda: ");
        String name = in.nextLine();
        System.out.print("Masukkan Gaji Per Bulan: ");
        int salary = in.nextInt();
        System.out.print("Masukkan Jumlah Belanja Anda: ");
        int n = in.nextInt();
        Invoice[] invoices = new Invoice[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nData Belanja ke-" + (i + 1));
            System.out.print("Masukkan Nama Produk: ");
            String produk = in.next();
            System.out.print("Masukkan Jumlah Produk: ");
            int quantity = in.nextInt();
            System.out.print("Masukkan Harga per Item: ");
            int price = in.nextInt();
            invoices[i] = new Invoice(produk, quantity, price);
        }

        Employee emp = new Employee(id, name, salary, invoices);
        Payable[] payables = new Payable[n + 1];
        for (int i = 0; i < n; i++) {
            payables[i] = invoices[i];
        }
        payables[n] = emp;

        System.out.println("\nSummary:");
        for (Payable p : payables) {
            System.out.println("Jumlah Bayar: " + p.getPayableAmount());
        }
        System.out.println("\nDetail Karyawan:");
        emp.displayInfo();
    }
}

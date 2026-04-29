package TugasPraktikum.PerusahaanNVMeneer;

public class Employee implements Payable {
    private int registrationNumber;
    private String name;
    private int salaryPerMonth;
    private Invoice[] invoices;

    public Employee(int registrationNumber, String name, int salaryPerMonth, Invoice[] invoices) {
        this.registrationNumber = registrationNumber;
        this.name = name;
        this.salaryPerMonth = salaryPerMonth;
        this.invoices = invoices;
    }

    public double getTotalInvoice() {
        double total = 0;
        for (Invoice inv : invoices) {
            total += inv.getPayableAmount();
        }
        return total;
    }

    @Override
    public double getPayableAmount() {
        return salaryPerMonth - getTotalInvoice();
    }

    public void displayInfo() {
        System.out.println("ID: " + registrationNumber);
        System.out.println("Nama: " + name);
        System.out.println("Gaji awal: " + salaryPerMonth);
        System.out.println("\nDetail Belanja: ");
        for (Invoice inv : invoices) {
            System.out.println(inv);
        }
        System.out.println("Total Belanja: " + getTotalInvoice());
        System.out.println("Gaji setelah potongan: " + getPayableAmount());
    }
}

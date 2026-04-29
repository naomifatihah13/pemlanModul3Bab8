package latihaninterface;

public class Alien implements MakhlukHidup, Identitas {
    private String nama;
    private int umur;

    public Alien(String nama, int umur) {
        this.nama = nama;
        this.umur = umur;
    }

    @Override
    public void makan() {
        System.out.println("Makan pakai alat khusus");
    }

    @Override
    public void berjalan() {
        System.out.println("Jalan pakai banyak kaki");
    }

    @Override
    public void bersuara() {
        System.out.println("Suaranya aneh");
    }

    @Override
    public void tampilkanNama() {
        System.out.println("Nama saya: " + this.nama);
    }

    @Override
    public void tampilkanUmur() {
        System.out.println("Umur saya: " + this.umur);
    }

    public void tampilkanPlanetAsal() {
        System.out.println("Planet asal biasanya sih Mars, tapi bisa juga dari galaksi lain");
    }
}

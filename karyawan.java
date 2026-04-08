public class Karyawan {
    private String nama;
    protected double gaji;

    public Karyawan(String nama, double gaji) {
        this.nama = nama;
        this.gaji = gaji;
    }

    public String getNama() {
        return nama;
    }

    private double hitungGaji() {
        return gaji;
    }

    public void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Gaji Pokok: " + gaji);
    }
}


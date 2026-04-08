public class Manajer extends Karyawan {
    public double bonus;

    public Manajer(String nama, double gaji) {
        super(nama, gaji);
    }

    public void setBonus(double bonusBaru) {
        this.bonus = bonusBaru;
    }

    public double hitungTotalGaji() {
        return gaji + bonus;
    }

    @Override
    public void tampilkanData() {
        super.tampilkanData();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Gaji: " + hitungTotalGaji());
    }
}

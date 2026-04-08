import java.util.ArrayList;
import java.util.List;

public class Departemen {
    private String namaDepartemen;
    private List<Karyawan> daftarKaryawan;

    public Departemen(String namaDepartemen) {
        this.namaDepartemen = namaDepartemen;
        this.daftarKaryawan = new ArrayList<>();
    }

    public void tambahKaryawan(Karyawan k) {
        daftarKaryawan.add(k);
    }

    public void hapusKaryawan(Karyawan k) {
        daftarKaryawan.remove(k);
    }

    public int getJumlahKaryawan() {
        return daftarKaryawan.size();
    }
}

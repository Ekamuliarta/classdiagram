import java.util.ArrayList;
import java.util.List;

public class Proyek {
    private String rimba; // Nama proyek sesuai diagram
    private String deadline;
    private List<Karyawan> anggota;

    public Proyek(String rimba, String deadline) {
        this.rimba = rimba;
        this.deadline = deadline;
        this.anggota = new ArrayList<>();
    }

    public String getRimba() {
        return rimba;
    }

    public void tambahAnggota(Karyawan k) {
        anggota.add(k);
    }
}

import akademis.MataKuliah;

public class main {
    public static void main(String[] args) {

        Mahasiswa mhs = new Mahasiswa("2410020162", "Muhammad Nahwan Adh Hari", 3.8, 4);

        System.out.println("=== Data Mahasiswa ===");
        mhs.tampilData();

        MataKuliah mk = new MataKuliah("IF101", "Pemrograman Berbasis Objek");

        System.out.println("\n=== Data Mata Kuliah ===");
        mk.tampilData();
    }
}
 
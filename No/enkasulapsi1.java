import java.util.Scanner;

class Mahasiswa {
    private String nama;
    private String nim;
    private String prodi;
    private int angkatan;

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNim(String nim) {
        this.nim = nim;
    }

    public void setProdi(String prodi) {
        this.prodi = prodi;
    }

    public void setAngkatan(int angkatan) {
        this.angkatan = angkatan;
    }

    public String getNama() {
        return nama;
    }

    public String getNim() {
        return nim;
    }

    public String getProdi() {
        return prodi;
    }

    public int getAngkatan() {
        return angkatan;
    }
}

public class enkasulapsi1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        Mahasiswa mhs = new Mahasiswa();

        System.out.println("----- INPUT DATA (NIM GANJIL) -----");
        
        System.out.print("Masukkan Nama     : ");
        String inputNama = input.nextLine();
        mhs.setNama(inputNama); 

        System.out.print("Masukkan NIM      : ");
        String inputNim = input.nextLine();
        mhs.setNim(inputNim);

        System.out.print("Masukkan Prodi    : ");
        String inputProdi = input.nextLine();
        mhs.setProdi(inputProdi);

        System.out.print("Masukkan Angkatan : ");
        int inputAngkatan = input.nextInt();
        mhs.setAngkatan(inputAngkatan);

        System.out.println("\n----- OUTPUT DATA MAHASISWA -----");
        System.out.println("Nama Mahasiswa : " + mhs.getNama());
        System.out.println("NIM            : " + mhs.getNim());
        System.out.println("Program Studi  : " + mhs.getProdi());
        System.out.println("Angkatan       : " + mhs.getAngkatan());
        
        input.close();
    }
}
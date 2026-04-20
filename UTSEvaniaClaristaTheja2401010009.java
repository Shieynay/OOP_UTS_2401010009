/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package uts.evania.clarista.theja.pkg2401010009;
import java.util.Scanner;
/**
 *
 * @author : Evania Clarista Theja 
 * NIM     : 2401010009 
 * TGL     : 04/19/2026
 * KELAS   : A, IF-MDI
 * MATKUL  : OOP 
 */
public class UTSEvaniaClaristaTheja2401010009 {
    private String nama;
    private String mataKuliah;
    private String hari;
    private long nim;
    private double jamClockIn;
    private double jamClockOut;

    public UTSEvaniaClaristaTheja2401010009(
        String nama,
        String mataKuliah,
        String hari,
        long nim,
        double jamClockIn) {
        this.nama = nama;
        this.nim = nim;
        this.mataKuliah = mataKuliah;
        this.hari = hari;
        this.jamClockIn = jamClockIn;
    }
    // METHOD 1
    public void tampilData() {
        System.out.println("\n=== DATA KEHADIRAN MAHASISWA ===");
        System.out.println("Nama        : " + nama);
        System.out.println("Mata Kuliah : " + mataKuliah);
        System.out.println("NIM         : " + nim);
        System.out.println("Hari        : " + hari);
        System.out.printf ("Clock In    : %.2f\n",jamClockIn);
        System.out.printf ("Clock Out   : %.2f\n",jamClockOut);
    }
    // METHOD 2
    public void cekHariKuliah() {
        if (hari.equalsIgnoreCase("Sabtu")
                || hari.equalsIgnoreCase("Minggu")) {
            System.out.println("Status : Hari Libur");
        } else {
            System.out.println("Status : Hari Kuliah Aktif");
        }
    }
    // METHOD 3 
    public void clockOut(double jamKeluar) {
        this.jamClockOut = jamKeluar;
        System.out.println("Clock Out berhasil dicatat!");
    }
    // METHOD 4
    public void hitungDurasi() {
    int jamMasukInt = (int) jamClockIn;
    int menitMasuk = (int)((jamClockIn - jamMasukInt) * 100);
    int jamKeluarInt = (int) jamClockOut;
    int menitKeluar = (int)((jamClockOut - jamKeluarInt) * 100);
    int totalMasukMenit = (jamMasukInt * 60) + menitMasuk;
    int totalKeluarMenit = (jamKeluarInt * 60) + menitKeluar;
    int selisihMenit = totalKeluarMenit - totalMasukMenit;
    int jam = selisihMenit / 60;
    int menit = selisihMenit % 60;
    System.out.println("Durasi Kehadiran : " + jam + " jam " + menit + " menit");
    }
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("=== INPUT DATA KEHADIRAN MAHASISWA ===");
            System.out.print("Masukkan Nama Mahasiswa : ");
            String nama = input.nextLine();
            System.out.print("Masukan NIM Anda        : ");
            long nim  = input.nextLong();
            input.nextLine();
            System.out.print("Masukkan Mata Kuliah    : ");
            String matkul = input.nextLine();
            System.out.print("Masukkan Hari           : ");
            String hari = input.nextLine();
            System.out.print("Masukkan Jam Clock In   : ");
            double clockIn = input.nextDouble();
            
            UTSEvaniaClaristaTheja2401010009 data = new UTSEvaniaClaristaTheja2401010009(nama, matkul, hari, nim , clockIn);
            
            // OUTPUT AWAL
            data.tampilData();
            data.cekHariKuliah();
            // INPUT CLOCK OUT
            System.out.print("\nMasukkan Jam Clock Out : ");
            double clockOut = input.nextDouble();
            data.clockOut(clockOut);
            // OUTPUT AKHIR
            data.tampilData();
            data.hitungDurasi();
        }
    }

}
package pbo;

import java.util.Scanner;

public class KlinikApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Patient[] patients = new Patient[100];
        int count = 0;

        while (true) {
            try {
                System.out.println("\n=== MENU KLINIK ===");
                System.out.println("1. Tambah Pasien");
                System.out.println("2. Tampilkan Semua Pasien");
                System.out.println("3. Keluar");
                System.out.print("Pilihan: ");
                int pilihan = Integer.parseInt(input.nextLine());

                if (pilihan == 1) {
                    if (count >= patients.length) {
                        System.out.println("Kapasitas pasien penuh!");
                        continue;
                    }

                    System.out.print("Nama Pasien: ");
                    String nama = input.nextLine();
                    System.out.print("Usia Pasien: ");
                    int usia = Integer.parseInt(input.nextLine());
                    System.out.print("Penyakit: ");
                    String penyakit = input.nextLine();

                    patients[count] = new Patient(nama, usia, penyakit);
                    count++;
                    System.out.println("Pasien berhasil ditambahkan.\n");

                } else if (pilihan == 2) {
                    if (count == 0) {
                        System.out.println("Belum ada data pasien.");
                    } else {
                        for (int i = 0; i < count; i++) {
                            System.out.println("\nPasien ke-" + (i + 1));
                            patients[i].displayInfo();
                        }
                    }

                } else if (pilihan == 3) {
                    System.out.println("Terima kasih, program selesai.");
                    break;

                } else {
                    System.out.println("Pilihan tidak tersedia!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid! Harus berupa angka.");
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
            }
        }

        input.close();
    }
}

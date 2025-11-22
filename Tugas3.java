package tugas3;

import java.util.Scanner;

public class Tugas3 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        int[] gaji = {5000000, 6500000, 9500000};
        int[] lembur = {30, 32, 34, 36, 38};
        
        System.out.println("=================================");
        System.out.println("SISTEM PERHITUNGAN GAJI KARYAWAN");
        System.out.println("=================================\n");
        
        System.out.print("Masukan Golongan (A/B/C): ");
        String gol = input.nextLine().toUpperCase();
        
        System.out.print("Masukan Jam Lembur: ");
        int jam = input.nextInt();
        
        int indexGaji= -1;
        
        if(gol.equals("A")) {
            indexGaji=0;
        } else if(gol.equals("B")) {
            indexGaji=1;
        } else if(gol.equals("C")) {
            indexGaji=2;
        } else {
            System.out.println("\n Golongan tidak valid!");
            return;
        }
        
        int gajiPokok = gaji[indexGaji];
        
        int persenLembur;
        if (jam == 1) {
            persenLembur = lembur[0];
        } else if (jam == 2) {
            persenLembur = lembur[1];
        } else if (jam == 3) {
            persenLembur = lembur[2];
        } else if (jam == 4) {
            persenLembur = lembur[3];
        } else if (jam >= 5) {
            persenLembur = lembur[4];
        } else {
            persenLembur = 0;
        }
        
        double gajiLembur = gajiPokok * persenLembur / 100.0;
        double totalGaji = gajiPokok + gajiLembur;
        
        System.out.println("--------------------------------");
        System.out.println("Golongan           : " + gol);
        System.out.println("Gaji Pokok         : Rp" + gajiPokok);
        System.out.println("Jam Lembur         : " + jam + " jam");
        System.out.println("Persen Lembur      : " + persenLembur + "%");
        System.out.println("Gaji Lembur        : Rp" + gajiLembur);
        System.out.println("Total Gaji         : Rp" + totalGaji);
        System.out.println("--------------------------------");
    }
}
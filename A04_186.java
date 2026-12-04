package uap_186_alimanda.sahal.ziaulhaque.ahmad;
import java.util.Scanner;
public class UAP_186_AlimandaSahalZiaulhaqueAhmad {

    public static boolean isPrima(long angka) {

        if (angka < 2) {
            return false;
        }

        for (long i = 2; i <= angka / i; i++) {
            if (angka % i == 0) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int N;
        int jumlah = 0;

        System.out.print("Masukkan N: ");
        N = input.nextInt();

        if (N <= 0) {
            System.out.println("N harus bilangan bulat positif!");
            input.close();
            return;
        }

        System.out.println("\nPasangan bilangan yang memenuhi:");

        for (int a = 1; a <= N; a++) {

            for (int b = a; b <= N; b++) {

                if (a + b == N) {

                    System.out.println(a + " + " + b + " = " + N);

                    jumlah++;
                }
            }
        }
        System.out.println("Jumlah pasangan: " + jumlah);

        System.out.println("\nPasangan dengan hasil kali prima:");

        for (int a = 1; a <= N; a++) {

            for (int b = a; b <= N; b++) {

                if (a + b == N) {

                    long hasilKali = (long) a * b;

                    if (isPrima(hasilKali)) {

                        System.out.println(a + " x " + b
                                + " = " + hasilKali);
                    }
                }
            }
        }

        input.close();
    }
    
}

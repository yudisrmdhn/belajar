import java.util.Scanner;

public class RegulaFalsi {

    // Fungsi yang akan dicari akarnya
    static double f(double x) {
        return x * x - x - 2; // f(x) = x² - x - 2
    }

    static void regulaFalsi(double a, double b, double tol, int maxIter) {
        if (f(a) * f(b) > 0) {
            System.out.println("Fungsi tidak memiliki akar dalam interval [" + a + ", " + b + "]");
            return;
        }

        double xr = 0;
        System.out.println();
        System.out.printf("%-6s%-15s%-15s%-15s%-15s%n", "Iter", "a", "b", "xr", "f(xr)");
        System.out.println("----------------------------------------------------------------");

        for (int i = 1; i <= maxIter; i++) {
            xr = (a * f(b) - b * f(a)) / (f(b) - f(a));
            double fxr = f(xr);

            System.out.printf("%-6d%-15f%-15f%-15f%-15f%n", i, a, b, xr, fxr);

            if (Math.abs(fxr) < tol) {
                System.out.println("\nAkar hampiran ditemukan: " + xr + " pada iterasi ke-" + i);
                return;
            }

            if (f(a) * fxr < 0) {
                b = xr;
            } else {
                a = xr;
            }
        }

        System.out.println("\nBatas iterasi tercapai. Akar hampiran: " + xr);
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Masukkan batas bawah (a): ");
        double a = in.nextDouble();

        System.out.print("Masukkan batas atas (b): ");
        double b = in.nextDouble();

        System.out.print("Masukkan toleransi error: ");
        double tol = in.nextDouble();

        System.out.print("Masukkan jumlah iterasi maksimum: ");
        int maxIter = in.nextInt();

        regulaFalsi(a, b, tol, maxIter);
    }
}
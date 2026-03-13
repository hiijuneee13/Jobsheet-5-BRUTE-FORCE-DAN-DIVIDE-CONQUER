import java.util.Scanner;

public class MainFaktorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nilai n: ");
        int n = sc.nextInt();

        Faktorial25 fk = new Faktorial25();

        System.out.println("Hasil Faktorial Brute Force: " + fk.faktorialBF(n));
        System.out.println("Hasil Faktorial Divide Conquer: " + fk.faktorialDC(n));
    }
}
import java.util.Scanner;

public class MainSum {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen: ");
        int elm = sc.nextInt();

        Sum25 sm = new Sum25(elm);

        for(int i = 0; i < elm; i++){

            System.out.print("Masukkan keuntungan ke-" + (i+1) + " : ");
            sm.keuntungan[i] = sc.nextDouble();
        }

        System.out.println("Total keuntungan Brute Force : "
                + sm.totalBF());

        System.out.println("Total keuntungan Divide dan Conquer : "
                + sm.totalDC(0, elm-1));
    }
}
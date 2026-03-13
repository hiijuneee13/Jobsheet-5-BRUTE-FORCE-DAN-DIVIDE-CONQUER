import java.util.Scanner;

public class MainPangkat {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah elemen : ");
        int elemen = sc.nextInt();

        Pangkat25[] png = new Pangkat25[elemen];

        for(int i = 0; i < elemen; i++){

            System.out.print("Masukkan nilai basis elemen ke - " + (i+1) + " : ");
            int nilai = sc.nextInt();

            System.out.print("Masukan basis pangkat elemen ke - " + (i+1) + " : ");
            int pangkat = sc.nextInt();

            png[i] = new Pangkat25(nilai, pangkat);
        }

        System.out.println("\nHASIL PANGKAT BRUTE FORCE");

        for(int i = 0; i < elemen; i++){
            System.out.println("Hasil dari "
                    + png[i].nilai + " pangkat "
                    + png[i].pangkat + " adalah "
                    + png[i].pangkatBF());
        }

        System.out.println("\nHASIL PANGKAT DIVIDE CONQUER");

        for(int i = 0; i < elemen; i++){
            System.out.println("Hasil dari "
                    + png[i].nilai + " pangkat "
                    + png[i].pangkat + " adalah "
                    + png[i].pangkatDC(png[i].nilai, png[i].pangkat));
        }
    }
}
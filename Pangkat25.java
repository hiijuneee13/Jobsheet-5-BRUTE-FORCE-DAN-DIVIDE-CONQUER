public class Pangkat25 {

    int nilai;
    int pangkat;

    Pangkat25(int nilai, int pangkat){
        this.nilai = nilai;
        this.pangkat = pangkat;
    }

    int pangkatBF(){
        int hasil = 1;

        for(int i = 1; i <= pangkat; i++){
            hasil *= nilai;
        }

        return hasil;
    }

    int pangkatDC(int a, int n){
        if(n==0){
            return 1;
        }else{
            return a * pangkatDC(a, n-1);
        }
    }
}
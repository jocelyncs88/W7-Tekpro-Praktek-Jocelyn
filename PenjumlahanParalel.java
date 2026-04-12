import java.util.Scanner;

public class PenjumlahanParalel {
    private static long total = 0; //var global untuk menampung hasil akhir penjumlahan

    public static void main(String[] args) throws InterruptedException{
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah Thread: ");
        int jmlThread = sc.nextInt();
        System.out.print("Angka akhir: ");
        int angkaAkhir = sc.nextInt();

        Thread[] threads = new Thread[jmlThread];
        int rentang = angkaAkhir/jmlThread; //mekanisme pembagian tugas

        for(int i=0; i<jmlThread; i++){
            int start = i * rentang + 1;
            int end = (i == jmlThread -1) ? angkaAkhir : (i+1) * rentang;
            int id = i + 1;

            //mekanisme pembuatan thread baru, setiap thread baru akan mendapatkan informasi angka start & end
            threads[i] = new Thread(() -> {
                long hasilParsial = 0;
                System.err.println("Thread " + id + " mengerjakan: " + start + " - " + end);

                //thread menghitung jumlah angka yang ada pada threadnya, hasilnya disimpan di hasilParsial 
                for (int j=start; j<=end; j++){
                    hasilParsial += j;
                }

                System.out.println("Hasil Parsial Thread " + id + ": " + hasilParsial);

                //melakukan sinkronisasi (Thread safety) supaya tidak ada rebutan dalam menambahkan total
                synchronized (PenjumlahanParalel.class){
                    total += hasilParsial;
                }
            });

            threads[i].start(); //untuk menjalankan thread
        }

        //Membuat sistem menunggu semua thread selesai terlebih dahulu
        for(Thread t : threads){
            t.join();
        }

        System.out.println("----------------------------------------");
        System.out.println("Hasil akhir: " + total);
    }
}
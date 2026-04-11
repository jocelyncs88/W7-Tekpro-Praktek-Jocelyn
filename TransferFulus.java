class Account {
    int balance = 150;
}

public class TransferFulus {
    public static void main(String[] args) throws InterruptedException {
        Account acc1 = new Account();
        Account acc2 = new Account();

        // Thread 1: Menjumlahkan/transfer fulus dari acc1 ke acc2
        Thread t1 = new Thread(() -> {
            synchronized (acc1) { //Thread 1 mengunci acc1
                synchronized (acc2) { //Thread 2 mengunci acc2
                    System.out.println("Thread 1: Berhasil mengunci acc1 & acc2, melakukan transfer!");
                    acc2.balance += acc1.balance;
                    acc1.balance = 0; //mengosongkan acc1 karena uang sudah ditransfer
                }
            }
        });

        // Thread 2: Menjumlahkan/ transfer fulus dari acc2 ke acc1
        Thread t2 = new Thread(() -> {
            synchronized (acc1) { //Thread 1 mengunci acc1
                synchronized (acc2) { //Thread 2 mengunci acc2
                    System.out.println("Thread 2: Berhasil mengunci acc1 & acc2, melakukan transfer!");
                    acc1.balance += acc2.balance;
                    acc2.balance = 0; //mengosongkan acc2 karena uang sudah ditransfer
                }       
            }     
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("--- HASIL AKHIR ---");
        System.out.println("Saldo Akhir acc1: " + acc1.balance);
        System.out.println("Saldo Akhir acc2: " + acc2.balance);
    }
}

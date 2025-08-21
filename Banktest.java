import java.util.ArrayList;

public class Banktest {
    public static void main(String[] args) {
        BankAccount a = new BankAccount();
        ArrayList<Thread> t = new ArrayList<>();
        int Num_DEPOSITOR = 3;
        int Num_WITHDRWER = 3;
        int VALUE = 100;
        int ROUND = 10000;

        for(int i=0;i< Num_DEPOSITOR;i++){
            Thread x = new Thread(new Depositor(a, VALUE,ROUND));
            t.add(x);
        }

        for(int i=0;i< Num_WITHDRWER;i++){
            Thread x = new Thread(new Withdrawer(a, VALUE,ROUND));
            t.add(x);
        }

        for(Thread thread:t){
            thread.start();
        }
        try {
            for(Thread thread:t){
                thread.join();
            }        
        } catch (Exception e) {
            System.err.println(e);
        }
        System.err.println("Expected Value = "+((Num_DEPOSITOR*VALUE*ROUND)-(Num_WITHDRWER*VALUE*ROUND)));
        System.err.println("Real value = " + a.getBalance());
    }
}

public class Withdrawer implements Runnable{
    BankAccount tmp;
    long Value;
    int round;

    public Withdrawer(BankAccount tmp,long Value,int round){
        this.tmp = tmp;
        this.Value = Value;
        this.round = round;
    }
    @Override
    public void run() {
        for(int i = 0; i <round;i++){
            tmp.withdraw(Value);
        }
    }
}

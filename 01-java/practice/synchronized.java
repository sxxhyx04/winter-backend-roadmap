// synchronized는 자바 예약어라 클래스 이름으로 쓸 수 없어서 Ex13_13으로 둠
class Ex13_13 {
    public static void main(String args[]) {
        Runnable r = new RunnableEx22();
        new Thread(r).start();
        new Thread(r).start();
    }
}

class Account2 {
    private int balance = 1000; // private으로 해야 동기화가 의미가 있다.

    public int getBalance() {
        return balance;
    }
// synchronized로 메서드를 동기화 빼면 다른 쓰레드가 참조해서 -가 나올 수 있음.
    public synchronized void withdraw(int money){ 
        if(balance >= money) {
            try { Thread.sleep(1000);} catch(InterruptedException e) {}
            balance -= money;
        }
    } // withdraw
}

class RunnableEx22 implements Runnable {
    Account2 acc = new Account2();

    public void run() {
        while(acc.getBalance() > 0) {
// 100, 200, 300중의 한 값을 임의로 선택해서 출금(withdraw)
            int money = (int)(Math.random() * 3 + 1) * 100;
            acc.withdraw(money);
            System.out.println("balance:"+acc.getBalance());
        }
    } // run()
}

public class Thread_01 {
    public static void main(String args[]){
        ThreadEx_1 t1 = new ThreadEx_1();

        Runnable r = new ThreadEx_2();
        Thread t2 = new Thread(r);

// 먼저 적는다고 해서 0이 먼저 나오고 1이 먼저나오고 이런 개념이 아님. os정책에 따라야함.
// 0을출력
        t1.start();  
// 1을출력 
        t2.start();
    }
}

// 상속받아서 쓰레드
class ThreadEx_1 extends Thread{
// 쓰레드가 실행할 작업
    public void run(){ 
        for(int i=0; i<5; i++){
// 조상인 Thread의 getName()호출
            System.out.println(getName());
        }
    }
}
// 인터페이스로 쓰레드
class ThreadEx_2 implements Runnable{
    public void run(){
        for(int i=0; i<5; i++){
// Thread.currentThread() - 현재 실행중인 쓰레드를 반환하겠다.
            System.out.println(Thread.currentThread().getName());            
        }
    }
}

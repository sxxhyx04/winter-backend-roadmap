public class Thread_04 {
    public static void main(String args[]) {
        ThreadEx6_1 th1 = new ThreadEx6_1();
        ThreadEx6_2 th2 = new ThreadEx6_2();

// th1은 따로 설정을 안 했음. 그럼에도 불구하고 출력할 때 5가 생기기 때문에 5가 기본값으로 지정됨.
// th2는 7로 지정해서 출력문에서 7을(getPriority) 나타낼 수 있음.
        th2.setPriority(7);

// 하지만 우선순위가 높다고 해서 높은 작업들이 빨리 끝난다는 보장할  수 없음.
// 확률적으론 빨리 끝날 수 있지만 무조건적으로 빨리 끝날 수 있다는 아님.
        System.out.println("Priority of th1(-) : " + th1.getPriority());
        System.out.println("Priority of th2(|) : " + th2.getPriority());
        th1.start();
        th2.start();
    }
}

class ThreadEx6_1 extends Thread {
    public void run() {
        for(int i=0; i < 300; i++) {
            System.out.print("-");
            for(int x=0; x < 10000000; x++); // 시간지연용 for문
        }
    }
}

class ThreadEx6_2 extends Thread {
    public void run() {
        for(int i=0; i < 300; i++) {
            System.out.print("|");
            for(int x=0; x < 10000000; x++);
        }
    }
}

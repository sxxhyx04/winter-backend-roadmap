// 인터페이스 Runnable 구현한 객체
public class Thread_05 implements Runnable {
    static boolean autoSave = false;

// 일반 쓰레드 main이 됨.
    public static void main(String[] args) {
// 위에 코드에서 Thread_05 인터페이스 구현부가 있음. 그 객체를 Thread t로 넘기겠다 라고 정함.
        Thread t = new Thread(new Thread_05()); // Thread(Runnable r)
        t.setDaemon(true);// 데몬 스레드로 설정 → main이 끝나면 같이 종료된다. (없으면 run()의 무한 반복 때문에 프로그램이 끝나지 않음)
        t.start();

// for문 10까지 반복함.
        for(int i=1; i <= 10; i++) {
            try{
                Thread.sleep(1000);
            } catch(InterruptedException e) {}
            System.out.println(i);

// 만약 5일 때는 true로 바뀌게 됨 현재는 false로 지정함 위에 인터페이스 구현한 부분 볼 것.
            if(i==5) autoSave = true;
        }

        System.out.println("프로그램을 종료합니다.");
    }

// 무한루프에 빠지게 됨. 하지만 데몬 쓰레드여서 일반쓰레드가 종료하면 자동으로 종료됨.
    public void run() {
        while(true) {
            try {
                Thread.sleep(3 * 1000); // 3초마다
            } catch(InterruptedException e) {}

            // autoSave의 값이 true이면 autoSave()를 호출한다. 그래서 실행하고 5초 뒤에 작업파일 자동 저장이 실행됨.
            if(autoSave) autoSave();
        }
    }

    public void autoSave() {
        System.out.println("작업파일이 자동저장되었습니다.");
    }
}

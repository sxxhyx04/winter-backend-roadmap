enum Direction2 {
// 값을 여러개 줄 수 있다 했었고 2개 준 것임.
    EAST(1, ">"), SOUTH(2,"V"), WEST(3, "<"), NORTH(4,"^");

// 값을 2개 지정했으니깐 둘 다 private final을 사용해서 선언해주어야함.
    private static final Direction2[] DIR_ARR = Direction2.values();
    private final int value;
    private final String symbol;

    Direction2(int value, String symbol) { // 접근 제어자 private이 생략됨
        this.value  = value;
        this.symbol = symbol;
    }

// 값을 반환해줌 
    public int getValue()     { return value;  }
    public String getSymbol() { return symbol; }

// 만약 0~3의 범위를 벗어나면 예외를 발생시키겠다. of의 매개변수값이
    public static Direction2 of(int dir) {
        if (dir < 1 || dir > 4)
            throw new IllegalArgumentException("Invalid value :" + dir);

// 0~3 범위내에서 잘 넣으면 리턴 n-1로
        return DIR_ARR[dir - 1];
    }

// 방향을 회전시키는 메서드. num의 값만큼 90도씩 시계방향으로 회전한다.
    public Direction2 rotate(int num) {
// 무슨 수를 넣어도 가능하지 5%4여도 1바퀴가 지나고 1인 것.
        num = num % 4;
// num이 음수일 때는 시계반대 방향으로 회전
        if(num < 0) num +=4; 
// 리턴함.
        return DIR_ARR[(value-1+num) % 4];
    }

    public String toString() {
        return name()+getSymbol();
    }
} // enum Direction2

public class enum_02_1 {
    public static void main(String[] args) {
        for(Direction2 d : Direction2.values())
// getValue는 지정한 값 name은 그대로 네임
            System.out.printf("%s=%d%n", d.name(), d.getValue());

// d1에는 EAST를 저장
        Direction2 d1 = Direction2.EAST;
// d2에는 of1이였으니까 위에 리턴 값에서 보면 1-1 = 0 을 반환함.
        Direction2 d2 = Direction2.of(1);

// 이름과 값을 줌. d1 d2에 각각 저장된
        System.out.printf("d1=%s, %d%n", d1.name(), d1.getValue());
        System.out.printf("d2=%s, %d%n", d2.name(), d2.getValue());
// rotate회전 1번 회전 하니까 인덱스로 따지면1
        System.out.println(Direction2.EAST.rotate(1));
// rotate회전 2번 회전 하니까 인덱스로 따지면2
        System.out.println(Direction2.EAST.rotate(2));
// 음수니까 거꾸로 인덱스로 보면 0-1 하게 되면 맨 뒤로 감 인덱스 4
        System.out.println(Direction2.EAST.rotate(-1));
// 음수니까 거꾸로 0-2 인데 인덱스로 보면 3가 됨
        System.out.println(Direction2.EAST.rotate(-2));
    }
}

//하나하나가 다 객체임 0      1     2      3
enum Direction { EAST, SOUTH, WEST, NORTH }

public class enum_02 {
    public static void main(String[] args) {
// 3개 다 어떤 식으로 하던 같음. 
        Direction d1 = Direction.EAST; // 열거형타입.상수이름
        Direction d2 = Direction.valueOf("WEST");
        Direction d3 = Enum.valueOf(Direction.class, "EAST");

        System.out.println("d1="+d1);
        System.out.println("d2="+d2);
        System.out.println("d3="+d3);

        System.out.println("d1==d2 ? "+ (d1==d2));
        System.out.println("d1==d3 ? "+ (d1==d3));
        System.out.println("d1.equals(d3) ? "+ d1.equals(d3));
//      System.out.println("d2 > d3 ? "+ (d1 > d3)); // 비교 연산다는 쓸 수 없음. 객체니까
// 그래서 comapartTo를 쓰는 것.
        System.out.println("d1.compareTo(d3) ? "+ (d1.compareTo(d3)));
        System.out.println("d1.compareTo(d2) ? "+ (d1.compareTo(d2)));

// d1의 경우만 씀
        switch(d1) {
            case EAST: // Direction.EAST라고 쓸 수 없다.
                System.out.println("The direction is EAST."); break;
            case SOUTH:
                System.out.println("The direction is SOUTH."); break;
            case WEST:
                System.out.println("The direction is WEST."); break;
            case NORTH:
                System.out.println("The direction is NORTH."); break;
            default:
                System.out.println("Invalid direction.");
//              break;
        }

// values 열거형의 모든 상수를 배열로 반환.
        Direction[] dArr = Direction.values();

        for(Direction d : dArr) // for(Direction d : Direction.values())
// 이름(name)과 순서(ordinal)
            System.out.printf("%s=%d%n", d.name(), d.ordinal());
    }
}

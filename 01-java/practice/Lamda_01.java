class Lamda_01 {
    public static void  main(String[] args){
//         // Object obj = (a,b) -> a > b ? a:b;
//         MyFunction f = new MyFunction() {
// // 오버라이딩 조건 접근제어자는 범위를 좁게 못함.
//             public int max(int a, int b){ 
//                 return a > b? a:b;
//             }
//         };

// 람디식을 다루기 위한 참조변수 타입은 함수형 인터페이스로 함.
        MyFunction f = (a,b) -> a > b ? a: b; 

        int value = f.max(3,5);
        System.out.println("Value : " + value);
    }
}

// 함수형 인터페이스는 단 하나의 추상메서드만 가져야한다. 두 개 일 시 오류남.
@FunctionalInterface
interface MyFunction{
    // public abstract int max(int a, int b);
    int max(int a, int b);
}
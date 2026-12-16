class Parent {
    void parentMethod(){}
}

class Child extends Parent{
  // "부모 메서드를 덮어쓴다"라고 알리는 즉 오버라이딩 애너테이션
    @Override
//  "더 이상 사용을 권장하지 않음" 을 나타내는 애너테이션
    @Deprecated
    void parentMethod(){}
}

// 추상메서드 제약조건 1개가 맞는지 검사 애너테이션
@FunctionalInterface
interface Testable{
// 추상메서드가 0개 또는 2개면 오류가 남.
    void test();
//     void check();
}
public class Annotation_01 {
    public static void main(String[] args) {
        Child c = new Child();
        c.parentMethod();
    }
}
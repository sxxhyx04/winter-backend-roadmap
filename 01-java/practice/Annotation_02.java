import java.lang.annotation.*;

// 클래스 쓰지마 라고 지정 즉 경고 취소선을 줌.
@Deprecated
// → 경고용 표시일 뿐 실행을 막지는 않음. 지금은 바깥에서 이 클래스를 쓰는 코드가 없어서 경고도 안 뜸.
@SuppressWarnings("1111")
// → 이 예제에선 "RUNTIME인 기본 애너테이션도 getAnnotations()로 읽힌다"를 보여주려는 샘플.
// SuppressWarnings는 SOURCE라서 컴파일 후 버려짐 → 실행 결과에 안 나옴. jdk에 지정되어있는 것.
// 애너테이션의 값을 정해줌. TestInfo는 값이 없던 추상메서드였는데 여기서 정했음.
// testedBy, testDate는 default가 없으니 꼭 넣어야 하고, 나머지(count, testTools, testType)는 생략 → default 값 사용.
// testDate의 타입이 DateTime 애너테이션이라 값도 @DateTime(...) 형태로 넣음.
@TestInfo(testedBy="aaa", testDate=@DateTime(yymmdd="160101",hhmmss="235959"))
public class Annotation_02 {
    public static void main(String args[]) {
        // Class 객체 = 클래스의 정보(이름, 메서드, 붙어 있는 애너테이션 등)를 담고 있는 객체.
        Class<Annotation_02> cls = Annotation_02.class;

        // 이 클래스에 붙어 있는 애너테이션 중 TestInfo를 꺼냄. (RUNTIME이라서 꺼낼 수 있음, 아니면 null)
        TestInfo anno = cls.getAnnotation(TestInfo.class);
        // 꺼낸 TestInfo에서 값 읽기 → 클래스 위 @TestInfo(...)에 적어 둔 값이 나옴.
        System.out.println("anno.testedBy()="+anno.testedBy());                       // aaa
        // testDate()는 DateTime 애너테이션을 돌려주니까 거기서 한 번 더 .yymmdd()로 꺼냄.
        System.out.println("anno.testDate().yymmdd()=" +anno.testDate().yymmdd());     // 160101
        System.out.println("anno.testDate().hhmmss()=" +anno.testDate().hhmmss());     // 235959

        // testTools()는 String[] 배열이라 for문으로 하나씩 출력.
        // 값을 안 넣었으니 default "JUnit" 하나만 들어 있음.
        for(String str : anno.testTools())
            System.out.println("testTools="+str);

        System.out.println(); // 빈 줄

        // Annotation_02에 적용된 모든 애너테이션을 가져온다.
        // 단, 실행 중까지 살아 있는(RUNTIME) 것만 나옴 → @Deprecated, @TestInfo 2개. (@SuppressWarnings는 X)
        Annotation[] annoArr = cls.getAnnotations();

        // 가져온 애너테이션을 하나씩 출력 (toString()으로 이름과 모든 값이 출력됨)
        for(Annotation a : annoArr)
            System.out.println(a);
    } // main의 끝
}

// 실행 시에 사용가능하도록 지정 RUNTIME 실행중에도 유지해라. SOURCE면 컴파일 할 때 버려짐.
@Retention(RetentionPolicy.RUNTIME)
@interface TestInfo {   // @interface = 애너테이션을 새로 만든다는 뜻
// default가 1로 정해져서 TestInfo에서 count는 따로 지정하지 않으면 자동 1로 정해짐.
    int       count()     default 1;                 // 기본형 int 요소
    String    testedBy();                            // default 없음 → 사용할 때 반드시 값 지정
    String[]  testTools() default "JUnit";           // 배열 요소, 값이 1개면 { } 생략 가능
    TestType  testType()  default TestType.FIRST;    // enum 타입 요소
    DateTime  testDate();                            // 애너테이션 타입 요소 (애너테이션 안에 애너테이션)
}

@Retention(RetentionPolicy.RUNTIME)  // 실행 시에 사용가능하도록 지정 RUNTIME
@interface DateTime {   // TestInfo의 testDate에 들어갈 날짜/시간 애너테이션
    String yymmdd();    // 날짜 (예: 160101)
    String hhmmss();    // 시간 (예: 235959)
}

// TestInfo의 testType 요소에 쓸 열거형 (FIRST=0, FINAL=1)
enum TestType { FIRST, FINAL }

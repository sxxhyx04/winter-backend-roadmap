import java.util.ArrayList;

// Eatable의 인터페이스 
class Fruit implements Eatable{
    public String toString(){ return "Fruit"; }
}


class Apple extends Fruit { public String toString() { return "Apple";}}
class Grape extends Fruit{ public String toString() { return "Grape";}}
class Toy { public String toString() { return "Toy";}}

// 인터페이스 구현부
interface Eatable{}

// main
class Generics_01{
    public static void main(String[] args){
        FruitBox<Fruit> fruitBox = new FruitBox<Fruit>();
        FruitBox<Apple> appleBox = new FruitBox<Apple>();
        FruitBox<Grape> grapeBox = new FruitBox<Grape>();

        fruitBox.add(new Fruit());
        fruitBox.add(new Apple());
        fruitBox.add(new Grape());
// 여기서 만일 grapeBox.add(new Apple());이라고 하면 오류남. 왜? 타입 불일치.
        appleBox.add(new Apple());

        System.out.println("fruitBox-"+fruitBox);
        System.out.println("appleBox-"+appleBox);
        System.out.println("grapeBox-"+grapeBox);
    }
}

// Eatable은 인터페이스지 같이 쓸 때는 &로 같이 표시해야함.
// Fruit와 Eatable의 상속을 받음 T가 
class FruitBox<T extends Fruit & Eatable> extends Box<T>{}

class Box<T>{
// T는 ArrayList를 가지고 있음.
    ArrayList<T> list = new ArrayList<T>();
// 추가하는 것.
    void add(T item){ list.add(item); }
// 꺼내는 것.
    T get(int i) { return list.get(i);}
    int size() { return list.size(); }
    public String toString() { return list.toString(); }
}
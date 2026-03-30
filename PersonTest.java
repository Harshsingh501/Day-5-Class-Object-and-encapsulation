class Person {

    String name;
    int age;

    Person(String name, int age) {
        this.name = name;   
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class PersonTest {
    public static void main(String[] args) {

        Person p1 = new Person("Harsh", 22);
        p1.display();
    }
}

package java_inheritance;

class AnimalParent {

    void eat() {
        System.out.println("This animal eats");
    }
}

class Dog2 extends AnimalParent {

    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat extends AnimalParent {

    void meow() {
        System.out.println("Cat can meow");
    }
}

public class Animal4 {

    public static void main(String[] args) {

        Dog2 d1 = new Dog2();
        d1.eat();
        d1.bark();

        Cat c1 = new Cat();
        c1.eat();
        c1.meow();
    }
}

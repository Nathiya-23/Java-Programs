
package java_inheritance;

class animal {
    void eat() {
        System.out.println("Eating");
    }
}

class puppy extends animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

class puppy2 extends animal {
    void weep() {
        System.out.println("Puppy weeps");
    }
}

public class multilevelinheritance {
    public static void main(String[] args) {

        puppy p = new puppy();

        p.eat();
        p.bark();
    }
}

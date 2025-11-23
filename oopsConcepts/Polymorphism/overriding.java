package oopsConcepts.Polymorphism;

 class  A {

    public void methodFromA(){
        int a=5;
        System.out.println(a);        
    }
}

 class B  extends A {

    @Override
    public void methodFromA() {
        int a=20;
        System.out.println(a);
    } 
}

public class overriding {

    public static void main(String[] args) {

        A obj = new B();
        obj.methodFromA();

        A obj1 = new A();
        obj1.methodFromA();
    }
}

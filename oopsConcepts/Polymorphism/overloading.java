package oopsConcepts.Polymorphism;

/*
Overloading is Compile time polymorphism:
> where same method is used many times with 
    differenttype of  params, no. of params or order of params.

> And which method to be used is dicided at the time of Compile time.    
*/ 

public class overloading {
    
    public int add(int a, int b) {
        return a+b;
    }
    
    public int add(int a, int b, int c){
        return a+b+c;
    }
    public static void main(String[] args) {
        // System.out.println(a);

        overloading obj = new overloading();
        overloading obj1 = new overloading();

        int firstAdd = obj.add(1, 2);
        int secondAdd = obj.add(1,2,3);

        System.out.println(firstAdd);
        System.out.println(secondAdd);
    }
}
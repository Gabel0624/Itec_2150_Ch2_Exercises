/**
 * @author Grayson Abel
 * This is a superclass
 */


public abstract class Animal {
    public String name;
    public int age;

    public Animal (String name , int age){
        this.name = name;
        this.age = age;
    }

    public void printAnimal (){
        System.out.println("I am in the superclass");
    }

    public abstract void eat();

    public void sleep(){
        System.out.println(name + " is sleeping");
    }

}

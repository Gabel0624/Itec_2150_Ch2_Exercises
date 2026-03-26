/**
 * @author Grayson Abel
 */
public class Cat extends Animal{
    private double weight;
    private String breed;
    private String color;

    public Cat(String name , int age , double weight , String breed){
        super(name , age);
        this.weight = weight;
        this.color = color;
    }

    public void eat (){
        System.out.println(name + " eats cat food");
    }

    public String toString (){
        return "The cat name: " + name + "\nWeight: " + weight;
    }
}

/**
 * @author Grayson Abel
 * This is a subclass
 */
public class Dog extends Animal {
    private double weight;
    private String breed;
    private Heart heart;

    public Dog (String name , int age , double weight , String breed){
        super(name , age);
        this.weight = weight;
        this.breed = breed;
        // create heart rate variable
        int heartRate;
        if (weight < 30){
            heartRate = 120;
        }
        else if (weight < 50){
            heartRate = 100;
        }
        else {
            heartRate = 80;
        }
        this.heart = new Heart(heartRate);
    }
    @Override
    public void eat(){
        System.out.println(name + " eats dog food");
    }

    public String toString (){
        return "Dog name: " + name + "\nWeight: " + weight;
    }

    public void checkRate(){
        System.out.println("===============================================");
        System.out.println("The dog " + name + " Heart heath");
        System.out.println("===============================================");
        for (int i = 0; i < 4; i++){
            heart.heartBeat();
        }
    }

}

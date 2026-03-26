/**
 * @author Grayson Abel
 */
public class Animal_Tester {
    public static void main(String[] args){
        //Animal a1 = new Animal ("j" , 2);
        Animal animal1 = new Dog ("J" , 2 , 25 , "Pitbull");
        Dog dog1 = new Dog ("Q" , 3 , 45 , "Pitbull");
        Dog dog2 = new Dog ("S" , 5 , 100 , "German");
        System.out.println(animal1);
        System.out.println(dog1);
        System.out.println(dog2);

        animal1.printAnimal();
        animal1.eat();

        Cat cat1 = new Cat ("Whiskers" , 3 , 2 , "Ragdoll");
        System.out.println(cat1);

        cat1.sleep();
        animal1.sleep();
        dog1.checkRate();
        dog2.checkRate();
        Owner owner1 = new Owner("Grayson");
        owner1.isWalking(animal1);


    }


}

/**
 * @author Grayson Abel
 */
public class Owner {
    private String ownerName;
    public Owner (String ownerName){
        this.ownerName = ownerName;
    }
    // interaction between the owner and the animal (ex. cat) is an example of assosiation relationship
    // Aggregation, if we want to apply it here, is represented as the class owner had an object of the animal (ex. cat) which means the owner has a (partial) ownership.
    public void isWalking(Animal animal){
        System.out.println("\n" + ownerName + " is walking " + animal.name);
    }

}

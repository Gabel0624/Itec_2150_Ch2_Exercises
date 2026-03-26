import org.w3c.dom.ls.LSOutput;

/**
 * @author  Grayson Abel
 * This class shows the compisitoin relationship between the dog and the heart
 */
public class Heart {
    private int beatPerMinute;
    private int toatalBeats;
    //constuctor
    public Heart(int beatPerMinute){
        this.beatPerMinute = beatPerMinute;
        this.toatalBeats = 0;
    }
    public int getBeatPerMinute(){
        return this.beatPerMinute;
    }
    public int getToatalBeats(){
        return this.toatalBeats;
    }
    public void heartBeat(){
        toatalBeats++;
        System.out.println("HEARTBEAT # " + toatalBeats);
        System.out.println("Heart Rate: " + beatPerMinute + " BPM");
        System.out.println("Beating ^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^_^");
        checkHealth();
    }

    public void checkHealth(){
        if (beatPerMinute < 60){
            System.out.println("Status: Low heart rate!");
        }
        else if (beatPerMinute > 140){
            System.out.println("Status: High heart rate!");
        }
        else{
            System.out.println("Status: Normal heart rate:)");
        }
    }

}

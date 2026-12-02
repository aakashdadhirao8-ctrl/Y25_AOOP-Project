import java.util.*;
import java.util.function.*;

public class ElevatorDemo {
    public static void main(String[] args){
        Elevator e=new Elevator(); e.listeners.add(System.out::println);
        Queue<Runnable> commands=new ArrayDeque<>();
        commands.add(()->e.request(5)); commands.remove().run();
        e.event("arrive"); e.event("close"); e.event("emergency");
    }
}

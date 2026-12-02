import java.util.*;
import java.util.function.*;

class Elevator {
    State state=State.IDLE; int floor=0, target=0;
    List<Consumer<String>> listeners=new ArrayList<>();
    void publish(String e){
        for(var l:List.copyOf(listeners)) {
            try { l.accept(e); } catch(RuntimeException ex) {
                System.err.println("Observer failed");
            }
        }
    }
    void event(String e){
        State next;
        if(e.equals("emergency") && state!=State.EMERGENCY)
            next=State.EMERGENCY;
        else next=switch(state){
            case IDLE -> e.equals("request")?State.MOVING:
                e.equals("maintenance")?State.MAINTENANCE:null;
            case MOVING -> e.equals("arrive")?State.DOOR_OPEN:null;
            case DOOR_OPEN -> e.equals("close")?State.IDLE:null;
            case EMERGENCY -> e.equals("reset")?State.IDLE:null;
            case MAINTENANCE -> e.equals("resume")?State.IDLE:null;
        };
        if(next==null) throw new IllegalStateException(e);
        if(e.equals("arrive")) floor=target;
        state=next; publish(state.toString());
    }
    void request(int f){
        Predicate<Integer> range=x->x>=0 && x<=10;
        Predicate<Integer> safe=x->state==State.IDLE;
        if(!range.and(safe).test(f))
            throw new IllegalArgumentException("Request rejected");
        target=f; event("request");
    }
}

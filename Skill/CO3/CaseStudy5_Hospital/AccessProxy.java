import java.lang.annotation.*;
import java.util.*;

record AccessProxy(AlertPort next,boolean allowed) implements AlertPort {
    public void send(String text){
        if(!allowed) throw new SecurityException(); next.send(text);
    }
}

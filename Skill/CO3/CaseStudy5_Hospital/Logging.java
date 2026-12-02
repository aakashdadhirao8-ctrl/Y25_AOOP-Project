import java.lang.annotation.*;
import java.util.*;

record Logging(AlertPort next) implements AlertPort {
    public void send(String text){
        System.out.println("Audit"); next.send(text);
    }
}

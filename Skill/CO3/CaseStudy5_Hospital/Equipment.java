import java.lang.annotation.*;
import java.util.*;

class Equipment {
    boolean available=true;
    void maintenance(){
        if(!available) throw new IllegalStateException();
        available=false;
    }
}

import java.lang.annotation.*;
import java.util.*;

class VendorAdapter implements AlertPort,Infrastructure {
    public void send(String text){System.out.println(text);}
}

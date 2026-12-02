import java.lang.annotation.*;
import java.util.*;

record Group(List<Facility> children) implements Facility {
    public int count(){return children.stream().mapToInt(Facility::count).sum();}
}

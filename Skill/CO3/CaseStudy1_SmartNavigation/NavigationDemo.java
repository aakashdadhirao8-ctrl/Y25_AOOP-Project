public class NavigationDemo {
    public static void main(String[] args) {
        var saved=new java.util.ArrayList<Double>();
        var service=new NavigationService(
            () -> new Point(0,0), saved::add, System.out::println);
        if(service.navigate(new Order(new Point(3,4)))!=5.0)
            throw new AssertionError();
        if(!saved.equals(java.util.List.of(5.0)))
            throw new AssertionError();
    }
}

class NavigationService {
    private final LocationPort gps;
    private final RouteStore store;
    private final NotificationPort notice;
    NavigationService(LocationPort g, RouteStore s,
                      NotificationPort n) {
        gps=g; store=s; notice=n;
    }
    double navigate(Order order) {
        Point a=gps.current(), b=order.destination();
        double d=Math.hypot(a.x()-b.x(), a.y()-b.y());
        store.save(d); notice.send("Distance: "+d);
        return d;
    }
}

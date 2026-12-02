record Logging(Gateway next) implements Gateway {
    public boolean pay(String id,long c){
        boolean ok=next.pay(id,c);
        System.out.println(id+": "+ok); return ok;
    }
}

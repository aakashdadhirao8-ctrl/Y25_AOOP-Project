record Security(Gateway next,boolean allowed) implements Gateway {
    public boolean pay(String id,long c){
        return allowed && c>0 && next.pay(id,c);
    }
}

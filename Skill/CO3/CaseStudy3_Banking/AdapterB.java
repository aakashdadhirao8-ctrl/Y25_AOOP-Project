record AdapterB(B api) implements Gateway {
    public boolean pay(String id,long c){return api.transfer(c,id)==0;}
}

record AdapterA(A api) implements Gateway {
    public boolean pay(String id,long c){return api.charge(id,c);}
}

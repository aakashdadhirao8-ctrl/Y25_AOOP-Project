class BookShop implements ShopFactory {
    public Product product(){ return new BookCreator().create(); }
    public Delivery delivery(){
        return p -> System.out.println("Ship "+p.name());
    }
}

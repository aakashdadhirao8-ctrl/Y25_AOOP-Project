public class CommerceDemo {
    static void checkout(Order o){
        long amount=o.discount().apply(o.product().cents());
        if(amount<0 || amount>o.product().cents())
            throw new IllegalArgumentException("Discount");
        if(o.payment().pay(amount)) o.delivery().ship(o.product());
    }
    public static void main(String[] args){
        ShopFactory f=new BookShop();
        checkout(new Builder().product(f.product())
            .payment(x->{System.out.println("Paid "+x);return true;})
            .discount(x->x*9/10).delivery(f.delivery()).build());
    }
}

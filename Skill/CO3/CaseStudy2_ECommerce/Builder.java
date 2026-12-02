class Builder {
    Product p; Payment pay; Discount d=x->x; Delivery ship;
    Builder product(Product x){p=x;return this;}
    Builder payment(Payment x){pay=x;return this;}
    Builder discount(Discount x){d=x;return this;}
    Builder delivery(Delivery x){ship=x;return this;}
    Order build(){
        if(p==null || pay==null || ship==null || d==null)
            throw new IllegalStateException("Missing field");
        return new Order(p,pay,d,ship);
    }
}

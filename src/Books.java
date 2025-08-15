



public class Books extends Product {

    Books(String name,String description,int cost){
        super(name,description,cost);
    }

    double afterDiscount;
    double shippingCost;

    @Override
    public void calculateDiscounts(){
        afterDiscount = getPrice()*0.30;
        System.out.println("Books Discount : "+ afterDiscount);
    }

    @Override
    public void calculateShipping(){
        shippingCost = getPrice()/10;
        System.out.println("Books Shipping Cost : " + shippingCost);
    }

    @Override
    public void FinalPrice(){
        System.out.println("Final Books cost : " + (afterDiscount+shippingCost) );
    }
}

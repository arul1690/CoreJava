



public class Electronics extends Product {

    Electronics(String name,String description,int cost){
        super(name,description,cost);
    }

    double afterDiscount;
    double shippingCost;

    @Override
    public void calculateDiscounts(){
        afterDiscount = getPrice()*0.10;
        System.out.println("Electronic Discount : "+ afterDiscount);
    }

    @Override
    public void calculateShipping(){
        shippingCost = getPrice()/20;
        System.out.println("Electronic Shipping Cost : " + shippingCost);
    }

    @Override
    public void FinalPrice(){
        System.out.println("Final Electronics cost : " + (afterDiscount+shippingCost) );
    }
}

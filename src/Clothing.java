


public class Clothing extends Product{

    Clothing(String name,String description,int cost){
        super(name,description,cost);
    }

    double afterDiscount;
    double shippingCost;

    @Override
    public void calculateDiscounts(){
        afterDiscount = getPrice()*0.50;
        System.out.println("Clothing Discount : "+ afterDiscount);
    }

    @Override
    public void calculateShipping(){
        shippingCost = getPrice()/30;
        System.out.println("Clothing Shipping Cost : " + shippingCost);
    }

    @Override
    public void FinalPrice(){
        System.out.println("Final Clothing cost : " + (afterDiscount+shippingCost) );
    }
}

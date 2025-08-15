
/*

Amazon – E-Commerce Product Categorization Scenario Amazon has multiple product categories — Electronics, Books, Clothing, etc. Each product must have:
A common base structure (name, price, description)

A way to apply category-specific discounts

A shipping cost calculation that varies by category

Question

Create an abstract base class Product with common fields and abstract methods calculateDiscount() and calculateShippingCost().

Extend this into classes like Electronics, Book, and Clothing, each implementing the methods differently.

In a main() method, create a List containing different product types and calculate final prices for each.


 */

abstract class Product {
    private final String name;
    private final  String description;
    private final  int price;

    Product(String name, String description, int price){
        this.name=name;
        this.description=description;
        this.price=price;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getPrice() {
        return price;
    }
    @Override
    public String toString(){
        return " Name : " + name + " Description : "+ description + " Price : " + price;
    }

    abstract public void calculateDiscounts();
    abstract public void calculateShipping();
    abstract public void FinalPrice();

}

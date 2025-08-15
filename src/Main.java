import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        List<Product> products = new ArrayList<>();
        products.add(new Books("ABC","DEF",100));
        products.add(new Clothing("Tops","Designer",150));
        products.add(new Electronics("watch","Smart device",600));

        for(Product product:products){
            System.out.println("Product : "+ product);
            product.calculateDiscounts();
            product.calculateShipping();
            product.FinalPrice();
        }

    }
}
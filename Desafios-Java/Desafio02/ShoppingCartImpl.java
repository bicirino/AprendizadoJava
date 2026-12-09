/* 
E-Commerce System (Level 1)

Implement the ShoppingCartImpl class, which implements the ShoppingCart interface.

Requirements for Level 1:

int addProduct(String itemId, double price, int quantity):
    Adds the specified quantity of itemId to the cart at the given price.
    If itemId already exists in the cart, update its quantity by adding quantity to the existing total (and update the unit price to price).
    Validation: If price <= 0 or quantity <= 0, throw an IllegalArgumentException.
    Return: The total count of all items (sum of all quantities) currently stored in the cart.

boolean removeProduct(String itemId):
    Completely removes the product matching itemId from the cart, regardless of how many units were in stock.
    Return: true if the product was present and successfully removed, or false if the product was not found in the cart
*/


/* 

E-Commerce System (Level 2 Requirements)

Now, add a discount code system to your shopping cart implementation.

Requirements for Level 2:

void addDiscount(String discountCode, double percentage):
    Stores a discount code and its associated discount percentage (e.g., "SUMMER10", 10.0 for 10%).
    Validation:If discountCode is null or empty (""), throw an IllegalArgumentException.
    If percentage <= 0 or percentage > 100, throw an IllegalArgumentException.
    If discountCode already exists, update its percentage value.
    
double getTotalPrice(String discountCode):
    Calculates the total price of all products in the cart: sum(unit price x quantity)  
    If discountCode is provided and exists in the system, apply the corresponding percentage discount to the total sum.
    If discountCode is null, empty "", or is not found in the system, return the full total price without any discount.
    If the cart is empty, return 0.0.

*/

package Desafio02; 
import java.util.*; 

public class ShoppingCartImpl implements ShoppingCart{


    private List<Product> card = new ArrayList<>(); 

    private List<Discount> discounts = new ArrayList<>(); 
 
    private static class Product{ 

        String itemId; 
        double price; 
        int quantity; 

        Product(String itemId, double price, int quantity){ 
            this.itemId = itemId; 
            this.price = price; 
            this.quantity = quantity; 
            
        }
    }

    private static class Discount{ 
        String discountCode; 
        double percentage; 

        Discount (String discountCode, double percentage){ 
            this.discountCode = discountCode; 
            this.percentage = percentage; 
        }
    }

    public int addProduct (String itemId, double price, int quantity){ 

        if (price <= 0 || quantity <= 0 ){ 
            throw new IllegalArgumentException (); 
        }

        boolean productFound = false; 

        for (Product p : card){ 
            if (p.itemId.equals(itemId)){ 
                p.quantity += quantity; 
                p.price = price; 
                productFound = true; 

                break; 
            }
        }

        if (!productFound){ 
            card.add(new Product(itemId, price, quantity));
        }

        int total = 0; 

        for (Product p: card){ 
            total += p.quantity; 
        }

        return total; 

        
    }
    

    public boolean removeProduct(String itemId){ 

        if (itemId == null){ 
                return false; 
            }

        for (int i = 0; i < card.size(); i++){ 

            if (card.get(i).itemId.equals(itemId)){ 
                card.remove(i); 

                return true; 
            }
        }
        
        return false; 

    }

    public void addDiscount(String discountCode, double percentage){ 

        if (discountCode == null || discountCode.isEmpty() || percentage > 100 || percentage <= 0){ 
            throw new IllegalArgumentException(); 
        }

        for ( Discount d : discounts){ 
            if (d.discountCode.equals(discountCode)){ 
                d.percentage = percentage; 

                return; 
            }
        }
        
        discounts.add(new Discount(discountCode, percentage));
    }



    public double getTotalPrice (String discountCode){ 

        double rawTotal = 0.0; 

        for (Product p : card){ 
            rawTotal += p.price * p.quantity; 
        }

        if (card.isEmpty()){ 
            return 0.0; 
        }

        if (discountCode == null || discountCode.isEmpty()){ 
            return rawTotal; 
        }

        for (Discount d : discounts ){ 
            if (d.discountCode.equals(discountCode)){ 

                return rawTotal * (1.0 - (d.percentage / 100.0)); 
            }
        }


        return rawTotal; 
    }


}






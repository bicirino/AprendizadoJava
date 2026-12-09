package Desafio02;

public interface ShoppingCart {
    int addProduct(String itemId, double price, int quantity); 
    boolean removeProduct (String itemId); 
    
    void addDiscount (String discountCode, double percentage); 
    double getTotalPrice (String discountCode); 

}

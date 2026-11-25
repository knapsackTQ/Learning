public class SimpleBell {
    public static void main(String[] args) {
        //Store Item Price and Quantity, Calculate subtotal,tax amount and final bill 
        int ItemPrice = 150;
        int Quantity = 5;
        float subtotal = ItemPrice*Quantity;
        float TaxAmount = (18/100)*ItemPrice;
        float finalBill = subtotal+TaxAmount;
        System.out.println(finalBill);

    }
    
}

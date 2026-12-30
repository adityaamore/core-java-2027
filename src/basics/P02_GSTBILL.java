
public class P02_GSTBILL {
    public static void main(String arg[]){
        String name ="RTX5060:)";
        double unitPrice = 45000.00;
        int quantity = 2 ;

        double subTotal = unitPrice * quantity;
        double  discountAmount = subTotal*(0.05);
        double discountedTotal = subTotal-discountAmount;
        double gstAmount = discountedTotal*(0.18);

        double finalPayable = discountedTotal+gstAmount;

        System.out.println("Subtotal :"+subTotal);
        System.out.println("Discounted Amount :"+discountAmount);
        System.out.println("GST:"+gstAmount);
        System.out.println("Final Payable Amount:"+finalPayable);

    }

}

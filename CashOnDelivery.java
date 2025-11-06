public class  CashOnDelivery extends Payment {
    String deliveryAddress;

public CashOnDelivery(double amount,String currency,String status,String deliveryAddress,String referenceId){
       super(amount,currency,status,referenceId);
       this.deliveryAddress=deliveryAddress;
   }
@Override
   public void processPayment(){
        System.out.println("Cash will be collected at deliveryAddress: "+deliveryAddress);
    }

    @Override
    public boolean validate(){
        return deliveryAddress != null && !deliveryAddress.isEmpty();
    }
}

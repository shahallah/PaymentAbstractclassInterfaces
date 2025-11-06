public abstract class Payment implements Payable{
    double amount;
    String currency;
    String status;
    String referenceId;


    public Payment(double amount,String currency,String status,String referenceId){
        this.amount=amount;
        this.currency=currency;
        this.status=status;
        this.referenceId=referenceId;
    }

    public double getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getStatus() {
        return status;
    }

    public void setCurrency(String currency){
        if(currency.equals("LKR") || currency.equals("USD")){
            this.currency=currency;
        }else{
            System.out.println("Invalid currency");
        }
    }

    public void setStatus(String status){
        if(status.equals("PENDING") || status.equals("COMPLETED")|| status.equals("FAILED")){
            this.status=status;
        }else{
            System.out.println("Invalid!!!! ");
        }
    }
    public abstract void processPayment();

   void generateReceipt(){
        System.out.println("Receipt for amount"+amount+" currency "+currency+" reference Id"+referenceId);
    }

    void markAsCompleted(){
        this.status="COMPLETED";
        System.out.println("Payment successfully completed.");
    }

    @Override
    public String getReference() {
        return referenceId;
    }

}

public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        this.ownerName = ownerName;
        if (phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0') {
        throw new IllegalArgumentException("Invalid phone number");
    }
    for (int i = 0; i < phoneNumber.length(); i++) {
        if (!Character.isDigit(phoneNumber.charAt(i))) {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
    this.phoneNumber = phoneNumber;
    if (pin.length() != 4) {
        throw new IllegalArgumentException("Invalid pin");
    }
    for (int i = 0; i < pin.length(); i++) {
        if (!Character.isDigit(pin.charAt(i))) {
            throw new IllegalArgumentException("Invalid pin");
        }
    }
    this.pin = pin;
    this.balance = 0.0;

}
public boolean deposit(double amount){
    if (amount<= 0){
        return false;
    }
    balance+= amount;
    transactionCount ++;
    return true;
}
public boolean withdraw(double amount, String pin){
    if(!pin.equals(this.pin) || amount<=0 || amount> balance || withdrawnToday + amount > DAILY_LIMIT){
        return false;
    }
    balance -= amount;
    transactionCount ++;
    withdrawnToday += amount;
    return true;
}
public boolean transfer(MoMoWallet to, double amount, String pin ){
    if(to == null || to == this || !this.withdraw(amount,pin)){
        return false;
    }
    return to.deposit(amount);
}
public boolean changePin(String oldPin, String newPin) {
    if(oldPin == null || !oldPin.equals(this.pin)){
        return false;
    }
    if(newPin== null || newPin.length() != 4){
        return false;
    }
    for (int i = 0; i < newPin.length(); i++) {
        if (!Character.isDigit(newPin.charAt(i))) {
            return false;
        }
    }
    this.pin = newPin;
    return true;
} 
public String getOwnerName(){
    return ownerName;
}
public String getPhoneNumber(){
    return phoneNumber;
}
public double getBalance(){
    return balance;
}
public int getTransactionCount(){
    return transactionCount;
}
 public String getMaskedPhone(){
        return "*".repeat (6) + phoneNumber.substring(6);
}
public String toString(){
    return String.format("Balance: %.2f, Owner: %s, Phone: %s  ", balance, ownerName,getMaskedPhone());
}

   

}

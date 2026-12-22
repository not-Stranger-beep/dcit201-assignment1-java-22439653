//Name:Pinto Clifford Tetteh
//ID:22439653
//Question Number:q1 encaapsulation

public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet( String ownerName, String phoneNumber,String pin){
        if(phoneNumber == null){
            throw new IllegalArgumentException("Please enter your phone number");
        }
        if (!phoneNumber.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone number must be exactly ten digits");
        }

        if( phoneNumber.charAt(0) != '0'){
            throw new IllegalArgumentException("Phone number must start with Zero");
        }
        if(pin == null){
            throw new IllegalArgumentException("Pin is missing");
        
        }
        if(!pin.matches("[0-9]{4}")){
            throw new IllegalArgumentException("Pin must be exactly four digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;
        this.withdrawnToday = 0;
        this.transactionCount = 0;

    }
    public boolean deposit(double amount){
        if(amount <= 0){
            return false;

        }
        balance = balance + amount;
        transactionCount++;
        return true;
    }
    public boolean withdraw(double amount, String pin) {
        if (!this.pin.equals(pin)) {
            return false;
        }
        if (amount <= 0) {
            return false;
        }
        if (amount > balance) {
            return false;
        }
        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        if (to == null || to == this) {
            return false;
        }
        if (!withdraw(amount, pin)) {
            return false;
        }
        to.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pin.equals(oldPin)) {
            return false;
        }
        if (newPin == null || !newPin.matches("[0-9]{4}")) {
            return false;
        }
        pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}
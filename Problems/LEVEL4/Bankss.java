package Problems.LEVEL4;

class Bank {
    double getInterest() {
        return 0.0;
    }
}

class SBI extends Bank {
    @Override
    double getInterest() {
        return 9.1;
    }
}

class HDFC extends Bank {
    @Override
    double getInterest() {
        return 6.9;
    }
}

class ICICI extends Bank {
    @Override
    double getInterest() {
        return 10.7;
    }
}

public class Bankss {
    public static void main(String[] args) {
        Bank bank;

        bank = new SBI();
        System.out.println("The interest in SBI bank is " + bank.getInterest() + "%");

        bank = new HDFC();
        System.out.println("The interest in HDFC bank is " + bank.getInterest() + "%");

        bank = new ICICI();
        System.out.println("The interest in ICICI bank is " + bank.getInterest() + "%");
    }
}

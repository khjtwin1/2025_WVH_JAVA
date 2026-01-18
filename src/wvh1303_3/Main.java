package wvh1303_3;

class Payment {
    void pay(int amount) {
        System.out.println(" 결제 금액 : " + amount + "원");
    }
}

class CreditCard extends Payment {
    @Override
    void pay(int amount) {
        System.out.print("신용카드");
        super.pay(amount);
    }
}

class KakaoPay extends Payment {
    @Override
    void pay(int amount) {
        System.out.print("카카오페이");
        super.pay(amount);
    }
}

public class Main {
    public static void main(String[] args) {
        Payment p1 = new CreditCard();
        Payment p2 = new KakaoPay();

        p1.pay(52000);
        p2.pay(37000);
    }
}
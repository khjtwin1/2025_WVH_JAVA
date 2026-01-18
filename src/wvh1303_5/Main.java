package wvh1303_5;

abstract class Switch {
    boolean power;
    int brightness;

    void condition() {
    }

    void up() {
        brightness++;
        System.out.println("밝기 : " + brightness + "(+1)");
    }

    void down() {
        brightness--;
        System.out.println("밝기 : " + brightness + "(-1)");
    }
}

class SmartPhone extends Switch {
    int battery;

    SmartPhone() {
        brightness = 50;
    }

    void now() {
        System.out.println("==SmartPhone==");
        System.out.println("배터리 : " + battery);
        System.out.println("밝기 : " + brightness);
    }

    void condition(int n) {
        battery = n;
        if (battery > 0) {
            if (power) power = false;
            else power = true;
            now();
        }
    }
}

class Monitor extends Switch {
    Monitor() {
        brightness = 100;
    }

    void now() {
        System.out.println("==Monitor==");
        System.out.println("전원 : ON");
        System.out.println("밝기 : " + brightness);
    }

    void condition(int n) {
        if (n > 0) {
            if (power) power = false;
            else power = true;
            now();
        }
    }
}

public class Main {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        Monitor monitor = new Monitor();
        phone.condition(30);
        phone.up();
        monitor.condition(1);
        monitor.down();
        monitor.condition(1);
        monitor.down();
    }
}
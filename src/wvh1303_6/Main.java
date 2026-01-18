package wvh1303_6;

import java.util.Scanner;

class Complex {
    private int real;
    private int imag;

    Complex(int real, int imag) {
        this.real = real;
        this.imag = imag;
    }

    Complex(Complex c1, Complex c2) {
        this.real = c1.real + c2.real;
        this.imag = c1.imag + c2.imag;
    }

    @Override
    public String toString() {
        if (imag == 0) {
            return real + "";
        }

        if (real == 0) {
            if (imag == 1) return "i";
            if (imag == -1) return "-i";
            if (imag < 0) return "- " + Math.abs(imag) + "i";
            return imag + "i";
        }

        if (imag == 1)
            return real + " + i";
        if (imag == -1)
            return real + " - i";

        if (imag > 0)
            return real + " + " + imag + "i";
        else
            return real + " - " + (-imag) + "i";
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 복소수 입력 : ");
        int r1 = sc.nextInt();
        int i1 = sc.nextInt();
        System.out.print("두 번째 복소수 입력 : ");
        int r2 = sc.nextInt();
        int i2 = sc.nextInt();

        Complex c1 = new Complex(r1, i1);
        Complex c2 = new Complex(r2, i2);
        Complex result = new Complex(c1, c2);

        System.out.println("결과 : (" + c1 + ") + (" + c2 + ") = " + result);
    }
}
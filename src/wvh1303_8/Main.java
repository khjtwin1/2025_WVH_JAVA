package wvh1303_8;

import java.util.ArrayList;
import java.util.Scanner;

class Book {
    private String title, author;
    private int price;

    Book(String title, String author, int price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    void printInfo() {
        System.out.println("제목 : " + title);
        System.out.println("저자 : " + author);
        System.out.println("가격 : " + price + "원");
    }
}

class EBook extends Book {
    private double fileSize;

    EBook(String title, String author, int price, double fileSize) {
        super(title, author, price);
        this.fileSize = fileSize;
    }

    @Override
    void printInfo() {
        System.out.println("<<EBOOK>>");
        super.printInfo();
        System.out.println("파일크기 : " + fileSize + "MB\n");
    }
}

class PrintedBook extends Book {
    private int pageCount;

    PrintedBook(String title, String author, int price, int pageCount) {
        super(title, author, price);
        this.pageCount = pageCount;
    }

    @Override
    void printInfo() {
        System.out.println("<<PRINTEDBOOK>>");
        super.printInfo();
        System.out.println("총 페이지 수 : " + pageCount + "쪽\n");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Book> list = new ArrayList<>();
        while (true) {
            System.out.print("구분(E : EBOOK, P : PRINTEDBOOK) : ");
            String select = sc.nextLine();
            if (!select.equals("E") && !select.equals("P")) {
                System.out.println();
                break;
            }
            System.out.print("제목 : ");
            String title = sc.nextLine();
            System.out.print("저자 : ");
            String author = sc.nextLine();
            System.out.print("가격 : ");
            int price = sc.nextInt();
            sc.nextLine();
            switch (select) {
                case "E" -> {
                    System.out.print("파일 크기 : ");
                    double fileSize = sc.nextDouble();
                    sc.nextLine();
                    list.add(new EBook(title, author, price, fileSize));
                }
                case "P" -> {
                    System.out.print("페이지 수 : ");
                    int pageCount = sc.nextInt();
                    sc.nextLine();
                    list.add(new PrintedBook(title, author, price, pageCount));
                }
            }
            System.out.println();
        }
        for (Book b : list) {
            b.printInfo();
        }
    }
}
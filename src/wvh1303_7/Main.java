package wvh1303_7;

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
        Book eb1 = new EBook("자바 프로그래밍", "정미림", 27000, 2.5);
        Book pb1 = new PrintedBook("알고리즘", "백장미", 20000, 350);
        Book eb2 = new EBook("새의 선물", "은희경", 14400, 1.35);
        Book pb2 = new PrintedBook("위대한 개츠비", "F. 스콧 피츠제럴드", 7700, 288);

        eb1.printInfo();
        pb1.printInfo();
        eb2.printInfo();
        pb2.printInfo();
    }
}
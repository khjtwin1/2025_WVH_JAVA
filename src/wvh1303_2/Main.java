package wvh1303_2;

class Point {
    private int x, y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
}

class Rect {
    private Point p1, p2;

    Rect(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }
    @Override
    public String toString() {
        int w = Math.abs(p1.getX() - p2.getX());
        int h = Math.abs(p1.getY() - p2.getY());
        return "두 점 (" + p1.getX() + ", " + p1.getY() + "), " + "(" + p2.getX() + ", " + p2.getY() + ") 으로 만들어지는 직사각형의 면적은 " + (double) (w * h);
    }
}

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point((int) (Math.random() * 36 - 15), (int) (Math.random() * 36 - 15));
        Point p2 = new Point((int) (Math.random() * 36 - 15), (int) (Math.random() * 36 - 15));
        Rect rect = new Rect(p1, p2);
        System.out.println(rect);
    }
}
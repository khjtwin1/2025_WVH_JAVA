package wvh1303_1;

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

class Line {
    private Point p1, p2;

    Line(Point p1, Point p2) {
        this.p1 = p1;
        this.p2 = p2;
    }
    @Override
    public String toString() {
        double length = Math.sqrt(Math.pow(p1.getX() - p2.getX(), 2) + (Math.pow(p1.getY() - p2.getY(), 2)));
        return "두 점 (" + p1.getX() + ", " + p1.getY() + "), (" + p2.getX() + ", " + p2.getY() + ") 사이의 선의 길이는 " + length;
    }
}

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point((int) ((Math.random() * 41) - 20), (int) (Math.random() * 41) - 20);
        Point p2 = new Point((int) ((Math.random() * 41) - 20), (int) (Math.random() * 41) - 20);
        Line ln = new Line(p1, p2);
        System.out.println(ln);
    }
}
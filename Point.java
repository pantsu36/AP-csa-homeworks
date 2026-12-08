public class Point {
    private int x;
    private int y;
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    public boolean equals(Point other) {
        if (other == null) {
            return false;
        }
        return x == other.x && y == other.y;
    }
}
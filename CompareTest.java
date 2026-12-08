public class CompareTest {
    static boolean sameContents(int[] a, int[] b) {
        if (a.length != b.length) {
            return false;
        }
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args) {
        int[] a = {5, 7, 9};
        int[] b = {5, 7, 9};
        int[] c = {5, 7};
        int[] d = {5, 7, 8};
        System.out.println(sameContents(a, b));
        System.out.println(sameContents(a, c));
        System.out.println(sameContents(a, d));
        System.out.println(a == b);
        Point p1 = new Point(3, 4);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(4, 3);
        System.out.println(p1 == p2);
        System.out.println(p1.equals(p2));
        System.out.println(p1.equals(p3));
        System.out.println(p1.equals(null));
    }
}
//we're checking if the arrays have equal lenghts and then comparing elements using a loop

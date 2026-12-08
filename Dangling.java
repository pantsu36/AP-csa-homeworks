public class Dangling {
    static void looksLike(boolean member, boolean paid) {
        if (member)
            if (paid)
                System.out.println("Welcome!");
        else
            System.out.println("Please sign up first");
    }
    static void fixed(boolean member, boolean paid) {
        if (member) {
            if (paid) {
                System.out.println("Welcome!");
            }
        } else {
            System.out.println("Please sign up first");
        }
    }
    static void better(boolean member, boolean paid) {
        if (member) {
            if (paid) {
                System.out.println("Welcome!");
            } else {
                System.out.println("Please pay your membership fee");
            }
        } else {
            System.out.println("Please sign up first");
        }
    }

    // Predictions:
    // member paid    looksLike       fixed
    // true   true    Welcome         Welcome
    // true   false   Sign up         nothing
    // false  true    nothing         Sign up
    // false  false   nothing         Sign up
    //  else belongs to closest if.
    // Unpaid members are incorrectly asked to sign up.
    // Non-members get no message.



    public static void main(String[] args) {
        boolean[] v = {true, false};
        for (boolean m : v) {
            for (boolean p : v) {
                System.out.print("member=" + m + ", paid=" + p + " -> ");
                better(m, p);
                System.out.println();
            }
        }
    }
}
// compiler didnt give any warnings
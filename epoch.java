import java.time.Duration;

public class epoch {
    public static void main(String[] args) {
        long dro = System.currentTimeMillis();
        long days = Duration.ofMillis(dro).toDays();
        System.out.println(days);
    }
}
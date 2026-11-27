import com.example.myapplication.records.Money;

public class MoneySmokeTest {
    private static int checks;
    private static void check(boolean result, String name) {
        checks++;
        if (!result) throw new AssertionError(name);
    }
    private static void rejects(String value) {
        boolean rejected = false;
        try { Money.parsePositiveCents(value); }
        catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected, "reject " + value);
    }
    public static void main(String[] args) {
        check(Money.parsePositiveCents("25.50") == 2550, "25.50");
        check(Money.parsePositiveCents(" 0.01 ") == 1, "one cent");
        check(Money.parsePositiveCents("8") == 800, "integer units");
        check(Money.parsePositiveCents("8.0") == 800, "one decimal");
        check(Money.format(2550).equals("25.50"), "display scale");
        check(Money.parsePositiveCents("92233720368547758.07") == Long.MAX_VALUE, "long upper bound");
        rejects(null);
        rejects("");
        rejects("0");
        rejects("-1");
        rejects("1.234");
        rejects("1e2");
        rejects("NaN");
        rejects("1,25");
        rejects("92233720368547758.08");
        System.out.println("PASS: " + checks + " money assertions");
    }
}

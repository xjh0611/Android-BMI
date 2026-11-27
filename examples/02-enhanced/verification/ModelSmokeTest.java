import com.example.myapplication.model.BmiCalculator;

/** Plain Java test; no Android device or JUnit required. */
public class ModelSmokeTest {
    private static int checks;
    private static final BmiCalculator MODEL = new BmiCalculator();
    private static void check(boolean value, String name) {
        checks++;
        if (!value) throw new AssertionError(name);
    }
    private static void rejects(int age, double height, double weight, String name) {
        boolean rejected = false;
        try { MODEL.calculate(age, true, height, weight); }
        catch (IllegalArgumentException expected) { rejected = true; }
        check(rejected, name);
    }
    public static void main(String[] args) {
        BmiCalculator.Result adult = MODEL.calculate(21, true, 175, 68);
        check(Math.abs(adult.bmi - 22.20408163265306) < 1e-9, "68 kg / 1.75 m squared");
        check(adult.category == BmiCalculator.Category.NORMAL, "adult normal");
        check(Math.abs(MODEL.calculate(21, true, 175, 70).bmi - 22.857142857142858) < 1e-9, "70 kg");
        check(MODEL.calculate(21, true, 100, 18.4).category == BmiCalculator.Category.UNDERWEIGHT, "below 18.5");
        check(MODEL.calculate(21, true, 100, 18.5).category == BmiCalculator.Category.NORMAL, "at 18.5");
        check(MODEL.calculate(21, true, 100, 23).category == BmiCalculator.Category.OVERWEIGHT, "at 23");
        check(MODEL.calculate(21, true, 100, 25).category == BmiCalculator.Category.OBESE, "at 25");
        check(MODEL.calculate(6, true, 100, 12.8).severeUnderweight, "boy lower extreme");
        check(!MODEL.calculate(6, true, 100, 13.1).severeUnderweight, "boy underweight not severe");
        check(MODEL.calculate(6, true, 100, 18.5).category == BmiCalculator.Category.NORMAL, "boy table");
        check(MODEL.calculate(6, false, 100, 18.5).category == BmiCalculator.Category.OVERWEIGHT, "girl table");
        check(!MODEL.calculate(6, true, 100, 21.4).severeOverweight, "boy upper boundary");
        check(MODEL.calculate(6, true, 100, 21.5).severeOverweight, "boy above upper boundary");
        check(MODEL.calculate(18, true, 175, 68).category == BmiCalculator.Category.NORMAL, "age 18 final child row");
        check(MODEL.calculate(19, true, 100, 25).category == BmiCalculator.Category.OBESE, "age 19 adult branch");
        rejects(5, 175, 68, "age below supported range");
        rejects(121, 175, 68, "age above supported range");
        rejects(21, 0, 68, "zero height");
        rejects(21, 175, 0, "zero weight");
        rejects(21, -175, 68, "negative height");
        rejects(21, 175, -68, "negative weight");
        rejects(21, Double.NaN, 68, "NaN height");
        rejects(21, 175, Double.NaN, "NaN weight");
        rejects(21, Double.POSITIVE_INFINITY, 68, "infinite height");
        rejects(21, 175, Double.POSITIVE_INFINITY, "infinite weight");
        rejects(21, Double.MIN_VALUE, 68, "nonfinite calculated result");
        rejects(21, Double.MAX_VALUE, 68, "underflow to zero calculated result");
        System.out.println("PASS: " + checks + " model assertions");
    }
}

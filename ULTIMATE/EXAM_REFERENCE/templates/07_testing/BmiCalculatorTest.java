package com.example.bmi;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import com.example.bmi.model.BmiCalculator;

import org.junit.Test;

public class BmiCalculatorTest {

    @Test
    public void adultBmiIsCalculated() {
        BmiCalculator calculator = new BmiCalculator();
        BmiCalculator.Result result =
                calculator.calculate(21, true, 175, 68);

        assertEquals(22.20, result.bmi, 0.02);
        assertEquals(BmiCalculator.Category.NORMAL, result.category);
    }

    @Test
    public void invalidHeightIsRejected() {
        BmiCalculator calculator = new BmiCalculator();

        assertThrows(IllegalArgumentException.class,
                () -> calculator.calculate(21, true, 0, 68));
    }
}

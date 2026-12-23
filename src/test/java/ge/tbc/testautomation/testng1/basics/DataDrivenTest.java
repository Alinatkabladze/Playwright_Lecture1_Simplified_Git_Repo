package ge.tbc.testautomation.testng1.basics;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.util.Currency;

import static org.testng.Assert.assertEquals;

public class DataDrivenTest {
    @Parameters("currency")
    @Test
    public void readCurrency(@Optional("USD") String code) {
        System.out.println("Cart currency: " + Currency.getInstance(code).getCurrencyCode());
    }

    @DataProvider(name = "cartRows")
    public Object[][] cartRows() {
        // Unit price in cents, quantity, expected subtotal in cents
        return new Object[][]{{250, 1, 250}, {250, 3, 750}, {99, 2, 198}};
    }

    @Test(dataProvider = "cartRows")
    public void calculateSubtotal(int price, int quantity, int expected) {
        System.out.println(price + " x " + quantity + " = " + expected);
        assertEquals(Math.multiplyExact(price, quantity), expected);
    }

    @Test(invocationCount = 3, timeOut = 2000)
    public void parseSameQuantity() {
        System.out.println("Repeat the same input: 3");
        assertEquals(Integer.parseInt("3"), 3);
    }

    @Test(expectedExceptions = NumberFormatException.class)
    public void rejectNonNumericQuantity() {
        System.out.println("Unexpected quantity: " + Integer.parseInt("three"));
    }
}

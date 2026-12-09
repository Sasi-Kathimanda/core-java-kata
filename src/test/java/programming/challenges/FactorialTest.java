package programming.challenges;

import org.junit.jupiter.api.Test;
import java.math.BigInteger;
import static org.junit.jupiter.api.Assertions.assertEquals;


class FactorialTest {
    private final BigInteger hundredFactorial = new BigInteger(
            "9332621544394415268169923885626670049071596826438162146859296389521759999322991"
                    + "5608941463976156518286253697920827223758251185210916864000000000000000000000000");

    @Test
    void findFactorialForAVeryLargeNumber() {
        Factorial factorial = new Factorial();
        BigInteger actualResult = factorial.findFactorialForAVeryLargeNumber(100);
        assertEquals(hundredFactorial.toString(), actualResult.toString());
    }

}
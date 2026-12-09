package javaeleven.to.javaseventeen.sealed.interfaces;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CircleTest {
    private Circle circle;

    @BeforeEach
    void setUp() {
        circle = new Circle();
    }

    @Test
    void drawMethodShouldDrawCircle() {
        //When
        circle.draw();
        //Then
        assertEquals("circle drawn", circle.getOutcome());
    }
}
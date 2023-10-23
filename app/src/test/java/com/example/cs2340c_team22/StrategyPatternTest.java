package com.example.cs2340c_team22;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.fail;
import java.lang.reflect.Method;
import com.example.cs2340c_team22.viewmodels.KeyMovementStrategy;
import org.junit.Test;

public class StrategyPatternTest {


    @Test
    public void testStrategyPatternContainsMoveLeft() {
        Class<?> strategyClass = KeyMovementStrategy.class;
        try {
            // Get the moveLeft method
            Method moveLeftMethod = strategyClass.getDeclaredMethod("moveLeft");
            // Check if the return type of the method is void
            assertEquals(void.class, moveLeftMethod.getReturnType());
        } catch (NoSuchMethodException e) {
            fail("moveLeft method does not exist in KeyMovementStrategy");
        }
    }

    @Test
    public void testStrategyPatternContainsMoveRight() {
        Class<?> strategyClass = KeyMovementStrategy.class;
        try {
            // Get the moveRight method
            Method moveRightMethod = strategyClass.getDeclaredMethod("moveRight");
            // Check if the return type of the method is void
            assertEquals(void.class, moveRightMethod.getReturnType());
        } catch (NoSuchMethodException e) {
            fail("moveRight method does not exist in KeyMovementStrategy");
        }
    }
}

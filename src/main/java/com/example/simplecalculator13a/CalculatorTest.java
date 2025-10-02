package com.example.simplecalculator13a;

import org.junit.Assert;
import org.junit.Test;

import java.io.IOException;

public class CalculatorTest {
    @Test
    public void testAppMain(){
        CalculatorApplication app = new CalculatorApplication();
        CalculatorApplication.isRunningTest = true;
        CalculatorApplication.main(null);
        CalculatorApplication.isRunningTest = false;
    }
    @Test
    public void testAppStart() throws IOException {
        CalculatorApplication app = new CalculatorApplication();
        CalculatorApplication.isRunningTest = true;
        app.start(null);
        CalculatorApplication.isRunningTest = false;
    }
    @Test
    public void testControllerAdd(){
        CalculatorController controller = new CalculatorController();
        controller.isRunningTest = true;
        controller.initialize(null,null);
        controller.handleCalculate(null);

        Assert.assertEquals(controller.testA+controller.testB, controller.testResult, 0.01);

        controller.isRunningTest = false;
    }
    @Test
    public void testControllerSub(){
        CalculatorController controller = new CalculatorController();
        controller.isRunningTest = true;
        controller.testOperation = '-';
        controller.initialize(null,null);
        controller.handleCalculate(null);
        Assert.assertEquals(controller.testA-controller.testB, controller.testResult, 0.01);
        controller.isRunningTest = false;
    }
    @Test
    public void testControllerMult(){
        CalculatorController controller = new CalculatorController();
        controller.isRunningTest = true;
        controller.testOperation = '*';
        controller.initialize(null,null);
        controller.handleCalculate(null);
        Assert.assertEquals(controller.testA*controller.testB, controller.testResult, 0.01);
        controller.isRunningTest = false;
    }
    @Test
    public void testControllerDivR(){
        CalculatorController controller = new CalculatorController();
        controller.isRunningTest = true;
        controller.testOperation = ':';
        controller.initialize(null,null);
        controller.handleCalculate(null);
        Assert.assertEquals(controller.testA/controller.testB, controller.testResult, 0.01);
        controller.isRunningTest = false;
    }
    @Test
    public void testControllerDivZ(){
        CalculatorController controller = new CalculatorController();
        controller.isRunningTest = true;
        controller.testOperation = ':';
        controller.initialize(null,null);
        controller.handleCalculate(null);
        Assert.assertEquals(0.0, controller.testResult, 0.01);
        controller.isRunningTest = false;
    }
}

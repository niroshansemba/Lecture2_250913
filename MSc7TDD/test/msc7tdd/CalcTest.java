/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package msc7tdd;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author User
 */
public class CalcTest {
    
    public CalcTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of ass method, of class Calc.
     */
    @Test
    public void testAss() {
        System.out.println("ass");
        int x = 0;
        int y = 0;
        Calc instance = new Calc();
        int expResult = 0;
        int result = instance.ass(x, y);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
    @Test
    public void testAdd(){
        System.out.println("add");
        int a = 7;
        int b = 8;
        int expResult = 15;
        
        Calc instance = new Calc();
        
        int result = instance.add(a,b);
        assertEquals(expResult,result);
    }
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import java.util.List;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author donno
 */
public class ApplicationEvaluationTest {
    private Job job;
    private ApplicationEvaluation evaluation;
    
    public ApplicationEvaluationTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
        Application.getApplications().clear();

        job = new Job(101, "Software Developer","Develop software","Java, Python, SQL, HTML", "8000");
        evaluation = new ApplicationEvaluation(1, 101);
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of differentiate method, of class ApplicationEvaluation.
     */
    @Test
    public void testDifferentiate() {
        System.out.println("differentiate");
        List<Application> applications = null;
        ApplicationEvaluation instance = null;
        instance.differentiate();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}

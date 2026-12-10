/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import java.util.Date;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author alaa_
 */
public class EmployerTest {
    
    public Employer employer;
    public Date goodDate;
    public Date oldDate;
    
    public EmployerTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        employer = new Employer(5, "Alaa");
        int oneDay = 24*60*60*1000;
        
        goodDate = new Date(System.currentTimeMillis() + oneDay);
        oldDate = new Date(System.currentTimeMillis() - oneDay);
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of addJob method, of class Employer.
     */
    @Test
    public void testAddJob_NotNull() {
        System.out.println("addJob: Not Null");
        Job job = employer.addJob("5*math teacher*teach math to high school student"
                + "*Bechelor in mathematics*7500");
        assertNotNull(job);
    }
    
    @Test
    public void testAddJob_CorrectPlace(){
         System.out.println("addJob: Correct place");
        Job job = employer.addJob("5*math teacher*teach math to high school student"
                + "*Bechelor in mathematics*7500");
        assertEquals(5,job.getjobId());
        assertEquals("math teacher",job.getTitle());
        assertEquals("teach math to high school student",job.getDescription());
        assertEquals("Bechelor in mathematics",job.getRequirements());
        assertEquals("7500",job.getSalary());
    }
    
    @Test
    public  void testAddJob_EmptyDetails(){
         System.out.println("addJob: Empty details");
        try{
            employer.addJob("");
        }
        catch(IllegalArgumentException e){
            assertEquals("Job details can not be empty", e.getMessage());
        }   
    }
    
    @Test
    public void testAddJob_nullDetails(){
         System.out.println("addJob: Null details");
        try{
            employer.addJob(null);
        }
        catch(IllegalArgumentException e){
            assertEquals("Job details can not be empty", e.getMessage());
        }
    }
    
    @Test
    public void testAddJob_wrongFormat(){
         System.out.println("addJob: Wrong format");
        try{
            employer.addJob("Math teacher"); //only title
        }
        catch(IllegalArgumentException e){
            assertEquals("Format should be: jobID*title*description*requirements*salary", e.getMessage());
        }
    }
    
    
    
    /**
     * Test of scheduleInterview method, of class Employer.
     */
    @Test
    public void testScheduleInterviewGoodDate(){
        System.out.println("scheduleInterview: Good date");
        Interview interview = Employer.scheduleInterview(1, goodDate);
        assertNotNull(interview);
    }
    
    @Test
    public void testScheduleInterviewOldDate(){
        System.out.println("scheduleInterview: Old date");
        Interview interview = Employer.scheduleInterview(2, oldDate);
        assertNull(interview);
    }
    
    
}

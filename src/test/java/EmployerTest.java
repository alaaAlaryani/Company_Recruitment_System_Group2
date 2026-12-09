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
        Job job = employer.addJob("5*math teacher*teach math to high school student"
                + "*Bechelor in mathematics*7500");
        assertNotNull(job);
    }
    
    @Test
    public void testAddJob_CorrectPlace(){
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
        try{
            employer.addJob("");
        }
        catch(IllegalArgumentException e){
            assertEquals("Job details can not be empty", e.getMessage());
        }   
    }
    
    @Test
    public void testAddJob_nullDetails(){
        try{
            employer.addJob(null);
        }
        catch(IllegalArgumentException e){
            assertEquals("Job details can not be empty", e.getMessage());
        }
    }
    
    @Test
    public void testAddJob_wrongFormat(){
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
        Interview interview = Employer.scheduleInterview(101, goodDate);
        assertNotNull(interview);
    }
    
    @Test
    public void testScheduleInterviewOldDate(){
        Interview interview = Employer.scheduleInterview(101, oldDate);
        assertNull(interview);
    }
    
    
}

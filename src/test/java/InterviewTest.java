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
 * @author bayan
 */

public class InterviewTest {
    
    Date goodDate;
    Date oldDate;
    
    public InterviewTest() {
    }

    @BeforeEach
    public void setUp(){
        int oneDay = 24*60*60*1000;
        goodDate = new Date(System.currentTimeMillis() + oneDay);
        oldDate = new Date(System.currentTimeMillis() - oneDay);
    }
    
    @Test
    public void testCreateInterviewGoodDate(){
        Interview interview = Interview.createInterview(101, goodDate);
        assertNotNull(interview);
    }
    
    @Test
    public void testCreateInterviewOldDate(){
        Interview interview = Interview.createInterview(101, oldDate);
        assertNull(interview);
    }
    
}

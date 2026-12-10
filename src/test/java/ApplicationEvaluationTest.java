import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class ApplicationEvaluationTest {

    public ApplicationEvaluation instance;

    @Before
    public void setUp() {
        Application.getApplications().clear();

        Job job = new Job(101, "Software Developer","Develop software",
                "Java, Python, SQL, HTML, CSS, C++, Git, OOP, Testing, Problem Solving","8000");

        instance = new ApplicationEvaluation(1, 101);
}

    @Test
    public void testDifferentiate_FullMatch() {
        System.out.println("differentiate: 100% match");

        Application app = new Application(1, 201, 101,
                "Java, Python, SQL, HTML, CSS, Git, C++, OOP, Testing, Problem Solving");

        double expResult = 100.0;
        String expStatus = "Accepted";

        instance.differentiate();

        double result = app.getMatchingPercentage();
        String status = app.getStatus();

        assertEquals(expResult, result, 0.001);
        assertEquals(expStatus, status);
    }

    @Test
    public void testDifferentiate_MatchAbove30() {
        System.out.println("differentiate: Match above 30%");

        Application application = new Application(2, 202, 101,"Java, Python, SQL, HTML, CSS");

        double expResult = 50.0;
        String expStatus = "Accepted";

        instance.differentiate();

        double result = application.getMatchingPercentage();
        String status = application.getStatus();

        assertEquals(expResult, result, 0.001);
        assertEquals(expStatus, status);
        assertTrue(result > 30);
    }

    @Test
    public void testDifferentiate_MatchBelow30() {
        System.out.println("differentiate: Match below 30%");

        Application application = new Application(3, 203, 101, "Java, Python, Blender");

        double expResult = 20.0;
        String expStatus = "Rejected";

        instance.differentiate();

        double result = application.getMatchingPercentage();
        String status = application.getStatus();

        assertEquals(expResult, result, 0.001);
        assertEquals(expStatus, status);
        assertFalse(result > 30);
    }

    @Test
    public void testDifferentiate_MatchExactly30() {
        System.out.println("differentiate: Match exactly 30%");

        Application application = new Application(4, 204, 101,"Java, Python, SQL");

        double expResult = 30.0;
        String expStatus = "Rejected";

        instance.differentiate();

        double result = application.getMatchingPercentage();
        String status = application.getStatus();

        assertEquals(expResult, result, 0.001);
        assertEquals(expStatus, status);
    }

    @Test
    public void testDifferentiate_NoMatch() {
        System.out.println("differentiate: No match");

        Application application = new Application(5, 205, 101,"Figma, Blender");

        double expResult = 0.0;
        String expStatus = "Rejected";

        instance.differentiate();

        double result = application.getMatchingPercentage();
        String status = application.getStatus();

        assertEquals(expResult, result, 0.001);
        assertEquals(expStatus, status);
    }

    @Test
    public void testDifferentiate_DifferentJobID() {
        System.out.println("differentiate: Different job ID");
        Job job2 = new Job(102, "Web Developer",
            "Develop websites", "HTML, CSS", "7000");
        Application application = new Application(6, 206, 102,"Java, Python, SQL, HTML");

        double expResult = 0.0;
        String expStatus = "Pending";

        instance.differentiate();

        double result = application.getMatchingPercentage();
        String status = application.getStatus();

        assertEquals(expResult, result, 0.001);
        assertEquals(expStatus, status);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testDifferentiate_InvalidJobID() {
        System.out.println("differentiate: Invalid job ID");

        instance = new ApplicationEvaluation(1, 103);

        instance.differentiate();
}
}
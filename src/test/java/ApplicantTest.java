
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ApplicantTest {

    public Applicant applicant;
    public Job job1;
    public Job job2;

    public ApplicantTest() {
    }

    @BeforeAll
    public static void setUpClass() {
    }

    @AfterAll
    public static void tearDownClass() {
       
    }

    @BeforeEach
    public void setUp() {
        applicant = new Applicant(101, "Java, SQL");

        job1 = new Job(501, "Software Developer",
                "Develop software", "Java", "8000");

        job2 = new Job(502, "Data Analyst",
                "Analyze data", "SQL", "7000");
    }

    @AfterEach
    public void tearDown() {
      
    }

    @Test
    public void testApplyForJob_SingleJob() {
        System.out.println("applyForJob: Single Job");
        applicant.addSelectedJob(job1);

        int initialSize = Application.getApplications().size();

        applicant.applyForJob(101, "Java, SQL");

        assertEquals(initialSize + 1,
                Application.getApplications().size());
    }

    @Test
    public void testApplyForJob_MultipleJobs() {
        System.out.println("applyForJob: Multiple Jobs");
        applicant.addSelectedJob(job1);
        applicant.addSelectedJob(job2);

        int initialSize = Application.getApplications().size();

        applicant.applyForJob(101, "Java, SQL");

        assertEquals(initialSize + 2,
                Application.getApplications().size());
    }

    @Test
    public void testApplyForJob_CorrectData() {
        System.out.println("applyForJob: Correct Data");
        applicant.addSelectedJob(job1);

        int initialSize = Application.getApplications().size();

        applicant.applyForJob(101, "Java, SQL");

        Application app = Application.getApplications().get(initialSize);

        assertEquals(101, app.getApplicantID());
        assertEquals(501, app.getJobID());
        assertEquals("Java, SQL", app.getCv());
        assertEquals("Pending", app.getStatus());
    }
}


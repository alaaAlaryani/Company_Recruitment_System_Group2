
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ApplicantTest {

    @Test
    public void testApplyForJob() {

        Applicant applicant = new Applicant(101, "Java, SQL");

        Job job1 = new Job(501, "Software Developer",
                "Develop software", "Java", "8000");

        Job job2 = new Job(502, "Data Analyst",
                "Analyze data", "SQL", "7000");

        applicant.addSelectedJob(job1);
        applicant.addSelectedJob(job2);

        int initialSize = Application.getApplications().size();

        applicant.applyForJob(101, "Java, SQL");

        assertEquals(initialSize + 2,
                Application.getApplications().size());

        Application app1 = Application.getApplications().get(initialSize);
        Application app2 = Application.getApplications().get(initialSize + 1);

        assertEquals(101, app1.getApplicantID());
        assertEquals(501, app1.getJobID());
        assertEquals("Java, SQL", app1.getCv());
        assertEquals("Pending", app1.getStatus());

        assertEquals(101, app2.getApplicantID());
        assertEquals(502, app2.getJobID());
        assertEquals("Java, SQL", app2.getCv());
        assertEquals("Pending", app2.getStatus());
    }
}

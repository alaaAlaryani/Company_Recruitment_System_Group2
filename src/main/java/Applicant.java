
import java.util.*;

public class Applicant {

    private int applicantID;
    private String cv;
    private List<Job> selectedJobs = new ArrayList<>();
    public Applicant(int applicantID, String cv) {
        this.applicantID = applicantID;
        this.cv = cv;
    }
    
    public int getApplicantID(){
        return applicantID;
    }
    
    public String getCV(){
        return cv;
    }
    
    public void addSelectedJob(Job job) {
        selectedJobs.add(job);
    }
    public void applyForJob(int applicantID, String cv) {

        for (Job job : selectedJobs) {

            int applicationID = Application.getApplications().size() + 1;
            Application application = new Application(
                applicationID,
                applicantID,
                job.getjobId(),
                cv);
        }
    }
}

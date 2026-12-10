
import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author donno
 */
public class ApplicationEvaluation {
    private int evaluationID;
    private int jobID;
    private Date evaluationDate;
    
    
    public ApplicationEvaluation(int evaluationID, int jobID) {
    this.evaluationID = evaluationID;
    this.jobID = jobID;
    this.evaluationDate = new Date();
    }
    
    public List<Application> compareApplicants(int jobID){
        List<Application> jobApplications = new ArrayList<>();

        for (Application app : Application.getApplications()) {
            if (app.getJobID() == jobID)
                jobApplications.add(app);
        }

        return jobApplications;
    }
    
    
    public void differentiate(){
        String jobRequirements = Job.getRequirementsByID(jobID);
        if (jobRequirements == null || jobRequirements.isEmpty()) {
            throw new IllegalArgumentException(
            "Job not found or has no requirements");
        }

        String[] requirements = jobRequirements.split(",");
        List<Application> applications =compareApplicants(jobID);
        for (Application application : applications) {

            int matchingCount = 0;

            for (String requirement : requirements) {

                if (application.getCv().toLowerCase().contains(requirement.toLowerCase()))
                    matchingCount++;
            }
            double percentage =(double) matchingCount / requirements.length * 100;

            application.setMatchingPercentage(percentage);

            if (percentage > 30) {
                application.setStatus("Accepted");
            } else {
                application.setStatus("Rejected");
            }
        }
    }
}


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
    public void differentiate(List<Application> applications){
        String jobRequirements = Job.getRequirementsByID(jobID);
        if (jobRequirements == null || jobRequirements.trim().isEmpty()) {
            System.out.println("Job not found or has no requirements!");
            return;
        }

        String[] requirements = jobRequirements.split(",");

        for (Application app : applications) {

            int matchingCount = 0;

            for (String requirement : requirements) {

                if (app.getCv().toLowerCase().contains(
                        requirement.trim().toLowerCase())) {
                    matchingCount++;
                }
            }

            double percentage =
                    (double) matchingCount / requirements.length * 100;

            app.setMatchingPercentage(percentage);

            if (percentage > 30) {
                app.setStatus("Accepted");
            } else {
                app.setStatus("Rejected");
            }
        }
    }
}

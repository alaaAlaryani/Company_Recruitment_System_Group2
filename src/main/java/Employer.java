
import java.util.Date;
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alaa_
 */
public class Employer {
    private int employerID;
    private String name;
    
    public Employer(int employerID, String name){
        this.employerID = employerID;
        this.name = name;
    }
    
    public int getEmployerId(){
        return employerID;
    }
    
    public String getName(){
        return name;
    }
    
    public Job addJob(String details){
        if(details == null || details.trim().isEmpty()){
            throw new IllegalArgumentException("Job details can not be empty");
        }
        
        String[] parts = details.split("\\*");
        if(parts.length != 5){
            throw new IllegalArgumentException("Format should be: jobID*title*description*requirements*salary");
        }
        Job job = new Job(Integer.parseInt(parts[0].trim()), parts[1].trim(), parts[2].trim(), 
                parts[3].trim(), parts[4].trim());
        return job;
    }
    
    public static Interview scheduleInterview(int applicantID, Date date){
        return Interview.createInterview(applicantID, date);
    }
    
    public List<Application> requestDifferentiate(int jobID){
        ApplicationEvaluation evaluation =new ApplicationEvaluation(1, jobID);
        evaluation.differentiate();

        return evaluation.compareApplicants(jobID);
    }
}

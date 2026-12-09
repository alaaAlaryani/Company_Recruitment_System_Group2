
import java.util.*;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author alaa_
 */
public class Job {
    private int jobID;
    private String title;
    private String description;
    private String requirements;
    private String salary;
    private static List<Job> jobs = new ArrayList<>();
    
    public Job(int jobID, String title, String description, String requirements, String salary){
        this.jobID = jobID;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.salary = salary;
        jobs.add(this);
    }
    
    public static String getRequirementsByID(int jobID) {

    for (Job job : jobs) {
        if (job.jobID == jobID) {
            return job.requirements;
        }
    }

    return null;
}
    public int getjobId(){
        return jobID;
    }
    
    public String getTitle(){
        return title;
    }
    
    public String getDescription(){
        return description;
    }
    
    public String getRequirements(){
        return requirements;
    }
    
    public String getSalary(){
        return salary;
    }
}

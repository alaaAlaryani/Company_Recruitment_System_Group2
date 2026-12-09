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
    
    public Job(int jobID, String title, String description, String requirements, String salary){
        this.jobID = jobID;
        this.title = title;
        this.description = description;
        this.requirements = requirements;
        this.salary = salary;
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

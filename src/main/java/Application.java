/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author donno
 */
import java.util.*;

public class Application {
    private int applicationID;
    private int applicantID;
    private int jobID;
    private String cv;
    private String status;
    private double matchingPercentage;
    private static List<Application> applications = new ArrayList<>();

    public Application(int applicationID, int applicantID,int jobID, String cv) {
        this.applicationID = applicationID;
        this.applicantID = applicantID;
        this.jobID = jobID;
        this.cv = cv;
        this.status = "Pending";
        this.matchingPercentage = 0.0;
        applications.add(this);
    }
    
    public static List<Application> getApplications() {
    return applications;
    }
    
    public int getApplicationID() {
        return applicationID;
    }

    public void setApplicationID(int applicationID) {
        this.applicationID = applicationID;
    }

    public int getApplicantID() {
        return applicantID;
    }

    public void setApplicantID(int applicantID) {
        this.applicantID = applicantID;
    }

    public int getJobID() {
        return jobID;
    }

    public void setJobID(int jobID) {
        this.jobID = jobID;
    }

    public String getCv() {
        return cv;
    }

    public void setCv(String cv) {
        this.cv = cv;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public double getMatchingPercentage() {
        return matchingPercentage;
    }

    public void setMatchingPercentage(double matchingPercentage) {
        this.matchingPercentage = matchingPercentage;
    }
}

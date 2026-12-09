/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author donno
 */
public class Application {
    private int applicationID;
    private int applicantID;
    private int jobID;
    private String cv;
    private String status;
    private double matchingPercentage;

    public Application(int applicationID, int applicantID,int jobID, String cv) {
        this.applicationID = applicationID;
        this.applicantID = applicantID;
        this.jobID = jobID;
        this.cv = cv;
        this.status = "Pending";
        this.matchingPercentage = 0.0;
    }
}

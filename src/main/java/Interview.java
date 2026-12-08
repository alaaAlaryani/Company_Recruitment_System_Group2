/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Date;

/**
 *
 * @author bayan
 */
public class Interview {
    private int applicantID;
    private Date date;
    
    public Interview(int applicantID, Date date){
        this.applicantID = applicantID;
        this.date = date;
    }
    
    public int getApplicantID(){
        return applicantID;
    }
    
    public Date getDate(){
        return date;
    }
    
    public static Interview createInterview(int applicantID, Date date){
        if (date.before(new Date())) {
            System.out.println("Interview date can't be in the past!");
            return null;
        }
        return new Interview(applicantID, date);
    }
}


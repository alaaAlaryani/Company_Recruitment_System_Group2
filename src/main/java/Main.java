/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author alaa_
 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Date;
import java.io.PrintWriter;

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(new File("input.txt"));
        int userType = 0;
        PrintWriter output = new PrintWriter(new File("output.txt"));
        /**
        * data to help for implementation:
        */
        Application application1  = new Application(1, 1,1, "Bachelor in Mathematics,3 years experience");
        Application application2  = new Application(2, 2,1, "English language, teaching license");
        Application application3  = new Application(3, 3,1, "3 years experience, English language");
        Application application4  = new Application(4, 4,1, "Bachelor in Mathematics,3 years experience, English language, teaching license");
        Application application5  = new Application(5, 5,1, "English language");
        

        while (userType != 3) {
            output.println("================================");
            output.println("Are you:");
            output.println("1. Employer");
            output.println("2. Applicant");
            output.println("3. Exit");
            userType = Integer.parseInt(input.nextLine());

            if (userType == 1) {
                Employer employer = new Employer(8, "Alaa");
                int choice = 0;

                while (choice != 4) {
                    output.println("--------------------------------");
                    output.println("1. Add job");
                    output.println("2. Schedule interview");
                    output.println("3. Request differentiate");
                    output.println("4. Back");
                    choice = Integer.parseInt(input.nextLine());

                    output.println("--------------------------------");
                    if (choice == 1) {
                        output.println("Enter the job details:"
                                + "\nFormat should be jobID*title*description*requirements*salary"
                                + "\nIf more than one requirement, add ',' between them");
                        String details = input.nextLine();
                        try {
                            Job job = employer.addJob(details);
                            output.println("Job was added successfully");
                            output.println("ID: " + job.getjobId());
                            output.println("Title: " + job.getTitle());
                            output.println("Description: " + job.getDescription());
                            output.println("Requirements: " + job.getRequirements());
                            output.println("Salary: " + job.getSalary());
                        } catch (IllegalArgumentException e) {
                            output.println("Error: " + e.getMessage());
                        }

                    } else if (choice == 2) {
                        output.println("Enter applicant ID:");
                        int applicantID = Integer.parseInt(input.nextLine());
                        output.println("Enter interview date (yyyy-MM-dd):");
                        Date date = java.sql.Date.valueOf(input.nextLine());
                        employer.scheduleInterview(applicantID, date);
                        output.println("Interview successfully scheduled");
                        output.println("Applicant ID: " + employer.getEmployerId());
                        output.println("Interview date (yyyy-MM-dd): " + date);

                    } else if (choice == 3) {
                        output.println("Enter job ID:");
                        int jobID = Integer.parseInt(input.nextLine());
                        employer.requestDifferentiate(jobID);
                        output.println("Differentiate requested successfully for " + jobID + " (jobID)");
                        output.println("List of applicant and their status: ");
                        for (Application application : Application.getApplications()){
                            output.println("Applicant ID: "+application.getApplicantID() +" Status: "+ application.getStatus());
                        }
                    }
                }

            } else if (userType == 2) {
                output.println("Enter your applicant ID:");
                int applicantID = Integer.parseInt(input.nextLine());
                output.println("Enter your CV:");
                String cv = input.nextLine();

                Applicant applicant = new Applicant(applicantID, cv);
                applicant.applyForJob(applicantID, cv);
                output.println("Application submitted successfully");
                output.println("Applicant ID: " + applicant.getApplicantID());
                output.println("CV: " + applicant.getCV());

            } else if (userType != 3) {
                output.println("Invalid choice");
            }
        }
        output.println("Goodbye");
        output.close();
    }

}
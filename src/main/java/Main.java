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

public class Main {

    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(new File("input.txt"));
        int userType = 0;
        
        /**
        * data to help for implementation:
        */
        Application application1  = new Application(1, 1,1, "Bachelor in Mathematics,3 years experience");
        Application application2  = new Application(2, 2,1, "English language, teaching license");
        Application application3  = new Application(3, 3,1, "3 years experience, English language");
        Application application4  = new Application(4, 4,1, "Bachelor in Mathematics,3 years experience, English language, teaching license");
        Application application5  = new Application(5, 5,1, "English language");
        

        while (userType != 3) {
            System.out.println("================================");
            System.out.println("Are you:");
            System.out.println("1. Employer");
            System.out.println("2. Applicant");
            System.out.println("3. Exit");
            userType = Integer.parseInt(input.nextLine());

            if (userType == 1) {
                Employer employer = new Employer(8, "Alaa");
                int choice = 0;

                while (choice != 4) {
                    System.out.println("--------------------------------");
                    System.out.println("1. Add job");
                    System.out.println("2. Schedule interview");
                    System.out.println("3. Request differentiate");
                    System.out.println("4. Back");
                    choice = Integer.parseInt(input.nextLine());

                    System.out.println("--------------------------------");
                    if (choice == 1) {
                        System.out.println("Enter the job details:"
                                + "\nFormat should be jobID*title*description*requirements*salary"
                                + "\nIf more than one requirement, add ',' between them");
                        String details = input.nextLine();
                        try {
                            Job job = employer.addJob(details);
                            System.out.println("Job was added successfully");
                            System.out.println("ID: " + job.getjobId());
                            System.out.println("Title: " + job.getTitle());
                            System.out.println("Description: " + job.getDescription());
                            System.out.println("Requirements: " + job.getRequirements());
                            System.out.println("Salary: " + job.getSalary());
                        } catch (IllegalArgumentException e) {
                            System.out.println("Error: " + e.getMessage());
                        }

                    } else if (choice == 2) {
                        System.out.println("Enter applicant ID:");
                        int applicantID = Integer.parseInt(input.nextLine());
                        System.out.println("Enter interview date (yyyy-MM-dd):");
                        Date date = java.sql.Date.valueOf(input.nextLine());
                        employer.scheduleInterview(applicantID, date);
                        System.out.println("Interview successfully scheduled");
                        System.out.println("Applicant ID: " + employer.getEmployerId());
                        System.out.println("Interview date (yyyy-MM-dd): " + date);

                    } else if (choice == 3) {
                        System.out.println("Enter job ID:");
                        int jobID = Integer.parseInt(input.nextLine());
                        employer.requestDifferentiate(jobID);
                        System.out.println("Differentiate requested successfully for " + jobID + " (jobID)");
                        System.out.println("List of applicant and their status: ");
                        for (Application application : Application.getApplications()){
                            System.out.println("Applicant ID: "+application.getApplicantID() +" Status: "+ application.getStatus());
                        }
                    }
                }

            } else if (userType == 2) {
                System.out.println("Enter your applicant ID:");
                int applicantID = Integer.parseInt(input.nextLine());
                System.out.println("Enter your CV:");
                String cv = input.nextLine();

                Applicant applicant = new Applicant(applicantID, cv);
                applicant.applyForJob(applicantID, cv);
                System.out.println("Application submitted successfully");
                System.out.println("Applicant ID: " + applicant.getApplicantID());
                System.out.println("CV: " + applicant.getCV());

            } else if (userType != 3) {
                System.out.println("Invalid choice");
            }
        }
        System.out.println("Goodbye");
    }

}
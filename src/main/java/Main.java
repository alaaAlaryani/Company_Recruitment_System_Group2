/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author alaa_
 */

import java.util.Scanner;
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the job details: "
                + "\nFormat should be jobID*title*description*requirements*salary"
                + "\n if more then on requirement add ',' between them");
        String details = input.nextLine();
        Employer employer = new Employer(8, "Alaa");
        
        System.out.println("---------------------------------------------");
        try{
            Job job = employer.addJob(details);
            System.out.println("Job was added successfully");
            System.out.println("ID: " + job.getjobId());
            System.out.println("Title: " + job.getTitle());
            System.out.println("Description: " + job.getDescription());
            System.out.println("Requirements: " + job.getRequirements());
            System.out.println("Salary: " + job.getSalary());
        }
        catch(IllegalArgumentException e){
            System.out.println("Error: " + e.getMessage());
        }
    }
    
}

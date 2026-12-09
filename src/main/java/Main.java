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
        System.out.println("Enter a job details: "
                + "\nFromat should be jobID*title*description*requirements*salary");
        String details = input.next();
        Employer employer = new Employer(8, "Alaa");
        employer.addJob(details);
    }
    
}

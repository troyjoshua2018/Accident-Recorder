/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package accidentrecorder;

import java.util.Scanner;

/**
 *
 * @author troyj
 */
public class AccidentRecorder {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        Scanner  sc = new Scanner(System.in);
        
        //INPUT NUMBER OF ACCIDENTS
        
        System.out.print("Enter number of car accidents for Cape Town: ");
        int capeCars = sc.nextInt();
        
        System.out.print("Enter number of car accidents for Johannesburg: ");
        int joburgCars = sc.nextInt();
        
        System.out.print("Enter number of car accidents for Port Elizebeth: ");
        int portCars = sc.nextInt();
        
        System.out.print("Enter number of motorbike accidents for Cape Town: ");
        int capeBikes = sc.nextInt();
        
        System.out.print("Enter number of motorbike accidents for Johannesburg: ");
        int joburgBikes = sc.nextInt();
        
        System.out.print("Enter number of motorbike accidents for Port Elizebeth: ");
        int portBikes = sc.nextInt();
                
                sc.close();
                
                //DISPLAYING AND ADDING  VALUES
                
                int sum = capeCars + capeBikes;
                int sum2 = joburgCars + joburgBikes;
                int sum3 = portCars + portBikes;
                
                System.out.println("Cape Town: " + "Cars;" + capeCars + " " + "Bikes;" +  " " + capeBikes);
                System.out.println("Johannesburg: " + "Cars;" + " " + joburgCars + "Bikes;" + " " + joburgBikes);
                System.out.println("Port Elizebeth: " + "Cars;" + " " + portCars + "Bikes;" + " " + portBikes);
                
                System.out.println("Cape Town: " + sum);
                System.out.println("Johannesburg: " + sum2);
                System.out.println("Port Elizebeth: " + sum3);
                
                //FINDING THE CITY WITH THE HIGHEST ACCIDENT COUNT
                if(sum > sum2 && sum > sum3)
                    System.out.println("City with the most accidents: Cape  Town");
                else if(sum<sum2 && sum2 < sum3)
                    System.out.println("City with the most accidents: Johannesburg");
                else
                    System.out.println("City with the most accidents: Port Elizebeth");

    }
}

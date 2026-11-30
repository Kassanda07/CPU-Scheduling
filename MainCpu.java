package com.mycompany.maincpu;

import java.util.Scanner;

public class MainCpu {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        char again = 'Y';
        
    do {
        System.out.println("============================================");
        System.out.println("\t\tCPU Scheduling");
        System.out.println("============================================");
        System.out.println("\n--------------------------------------------");
        System.out.println("      Select your Scheduling Algorithm        ");
        System.out.println("--------------------------------------------\n");
        System.out.println(" [1] First Come First Serve (FCFS)");
        System.out.println(" [2] Shortest Job First (SJF)");
        System.out.println(" [3] Round Robin (RR)");
        System.out.println(" [4] Priority Scheduling");
        System.out.println("\n--------------------------------------------");
        
        System.out.print("\nEnter your choice: ");
        
        int choice = sc.nextInt();
        
         if (choice == 1) {
            FCFS fcfs = new FCFS();
            fcfs.run(sc);
        } else if (choice == 2) {
            SJF sjf = new SJF();
            sjf.run(sc);
        } else if (choice == 3) {
            RR rr = new RR();
            rr.run(sc);  
        } else if (choice == 4) {
            PriorityScheduling priority = new PriorityScheduling();
            priority.run(sc);
        }
        else {
            System.out.println("Invalid choice!");
        }
        
        System.out.print("\nTry Again? [Y/N]: ");
        again = sc.next().charAt(0);
            
        } while (again == 'Y' || again == 'y');

        System.out.println("\nThank you, Bye!");
    }
}



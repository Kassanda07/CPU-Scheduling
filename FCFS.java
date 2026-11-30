
package com.mycompany.maincpu;

import java.util.Scanner;
import java.util.Random;

public class FCFS {

    // Table
   public static String center(String text, int width) {

    if (text.length() >= width) {
        return text + " ";
    }

    int spaces = width - text.length();
    int left = spaces / 2;
    int right = spaces - left;

    return " ".repeat(left) + text + " ".repeat(right);
}
    

    // Process
    public void run(Scanner sc) {

        Random rand = new Random();

        int n;

        System.out.println("\nFIRST COME FIRST SERVE");

        System.out.print("\nEnter total number of processes (max 20): ");
        n = sc.nextInt();

        if (n < 1 || n > 20) {
            System.out.println("Invalid number of processes!");
            return;
        }

        int arrivalTime[] = new int[n];
        int burstTime[] = new int[n];
        int waitingTime[] = new int[n];
        int turnaroundTime[] = new int[n];
        int completionTime[] = new int[n];

        // Choose Manual or Random Arrival Time
        System.out.println("\nChoose Arrival Time Input:");
        System.out.println("[1] Manual Input");
        System.out.println("[2] Random Numbers");
        System.out.print("Enter choice: ");
        int arrivalChoice = sc.nextInt();

        if (arrivalChoice == 1) {

            System.out.println("\nEnter Process Arrival Time");

            for (int i = 0; i < n; i++) {

                System.out.print("P[" + (i + 1) + "]: ");
                arrivalTime[i] = sc.nextInt();

                if (arrivalTime[i] < 0) {
                    System.out.println("Arrival time cannot be negative!");
                    i--;
                }
            }

        } else if (arrivalChoice == 2) {

            System.out.println("\nGenerated Process Arrival Time");

            for (int i = 0; i < n; i++) {
                arrivalTime[i] = rand.nextInt(10);
                System.out.println("P[" + (i + 1) + "]: " + arrivalTime[i]);
            }

        } else {

            System.out.println("Invalid choice!");
            return;
        }

        // Choose Manual or Random Burst Time
        System.out.println("\nChoose Burst Time Input:");
        System.out.println("[1] Manual Input");
        System.out.println("[2] Random Numbers");
        System.out.print("Enter choice: ");
        int burstChoice = sc.nextInt();

        if (burstChoice == 1) {

            System.out.println("\nEnter Process Burst Time");

            for (int i = 0; i < n; i++) {

                System.out.print("P[" + (i + 1) + "]: ");
                burstTime[i] = sc.nextInt();

                if (burstTime[i] <= 0) {
                    System.out.println("Burst time must be greater than 0!");
                    i--;
                }
            }

        } else if (burstChoice == 2) {

            System.out.println("\nGenerated Process Burst Time");

            for (int i = 0; i < n; i++) {
                burstTime[i] = rand.nextInt(100) + 1;
                System.out.println("P[" + (i + 1) + "]: " + burstTime[i]);
            }

        } else {

            System.out.println("Invalid choice!");
            return;
        }

        // Arrange Processes According to Arrival Time
        int processOrder[] = new int[n];

        for (int i = 0; i < n; i++) {
            processOrder[i] = i + 1;
        }

        for (int i = 0; i < n - 1; i++) {

            for (int j = i + 1; j < n; j++) {

                if (arrivalTime[processOrder[j] - 1]
                        < arrivalTime[processOrder[i] - 1]) {

                    int temp = processOrder[i];
                    processOrder[i] = processOrder[j];
                    processOrder[j] = temp;
                }
            }
        }

        // Gantt Chart Data
        int chartOrder[] = new int[2 * n];
        int startTimes[] = new int[2 * n];
        int endTimes[] = new int[2 * n];

        int count = 0;
        int currentTime = 0;

        // FCFS Scheduling
        for (int i = 0; i < n; i++) {

            int process = processOrder[i] - 1;

            // Check if CPU is Idle
            if (currentTime < arrivalTime[process]) {

                chartOrder[count] = 0;
                startTimes[count] = currentTime;
                endTimes[count] = arrivalTime[process];

                count++;

                currentTime = arrivalTime[process];
            }

            // Calculate Waiting Time
            waitingTime[process] = currentTime - arrivalTime[process];

            int start = currentTime;

            // Execute Process
            currentTime += burstTime[process];

            completionTime[process] = currentTime;

            // Calculate Turnaround Time
            turnaroundTime[process] =
                    completionTime[process] - arrivalTime[process];

            // Store Gantt Chart Data
            chartOrder[count] = process + 1;
            startTimes[count] = start;
            endTimes[count] = currentTime;

            count++;
        }
        
        System.out.println(); //Space
        
        // Display Table
        int width = 16;

        int totalBurstTime = 0;
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;
        
        System.out.println("=".repeat(width * 6));
        System.out.println(center("FCFS RESULTS", width * 6));
        System.out.println("=".repeat(width * 6));

     
        System.out.println(
                center("Process", width) +
                center("Arrival (ms) ", width) +
                center("Burst (ms) ", width) +
                center("Completion (ms) ", width) +
                center("Waiting (ms) ", width) +
                center("Turnaround (ms) ", width)
        );

        System.out.println();

        for (int i = 0; i < n; i++) {

            totalBurstTime += burstTime[i];
            totalWaitingTime += waitingTime[i];
            totalTurnaroundTime += turnaroundTime[i];

            System.out.println(
                    center("P[" + (i + 1) + "]", width) +
                    center(String.valueOf(arrivalTime[i]), width) +
                    center(String.valueOf(burstTime[i]), width) +
                    center(String.valueOf(completionTime[i]), width) +
                    center(String.valueOf(waitingTime[i]), width) +
                    center(String.valueOf(turnaroundTime[i]), width)
            );
        }

        // TOTAL ROW
        System.out.println("-".repeat(width * 6));
        
        System.out.println(
                center("TOTAL:", width) +
                center("-", width) +
                center(String.valueOf(totalBurstTime), width) +
                center("-", width) +
                center(String.valueOf(totalWaitingTime), width) +
                center(String.valueOf(totalTurnaroundTime), width)
        );
        
         System.out.println();  //Space
         
        // PERFORMANCE SUMMARY
        double averageWaitingTime = (double) totalWaitingTime / n;
        double averageTurnaroundTime = (double) totalTurnaroundTime / n;

        System.out.printf("Average Waiting Time: %.2f ms\n", averageWaitingTime);
        System.out.printf("Average Turnaround Time: %.2f ms\n", averageTurnaroundTime);
        
        // Calculate CPU Utilization
        double cpuUtilization =
        ((double) totalBurstTime / currentTime) * 100;

        // Display CPU Utilization
        System.out.printf("\nCPU Utilization: %.2f%%\n", cpuUtilization); 
       
        // Display Gantt Chart
        GanttChart chart = new GanttChart();
        chart.displayChart(chartOrder, startTimes, endTimes, count);
    }
}



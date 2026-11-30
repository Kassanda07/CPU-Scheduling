
package com.mycompany.maincpu;

import java.util.Scanner;
import java.util.Random;

public class SJF {

    // Table
public static String center(String text, int width) {
    int spaces = width - text.length();

    if (spaces <= 0) {
        return text + " ";
    }

    int left = spaces / 2;
    int right = spaces - left;

    return " ".repeat(left) + text + " ".repeat(right);
}

    // Process
    public void run(Scanner sc) {

        Random rand = new Random();

        int choice, n;

        System.out.println("\nSHORTEST JOB FIRST");

        // Choose SJF Mode
        System.out.println("\nChoose SJF Mode:");
        System.out.println("[1] Non-Preemptive SJF");
        System.out.println("[2] Preemptive SJF");
        System.out.print("Enter choice: ");
        choice = sc.nextInt();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice!");
            return;
        }

        // Number of Processes
        System.out.print("\nEnter total number of processes (max 20): ");
        n = sc.nextInt();

        if (n < 1 || n > 20) {
            System.out.println("Invalid number of processes!");
            return;
        }

        int arrivalTime[] = new int[n];
        int burstTime[] = new int[n];
        int remainingTime[] = new int[n];
        int completionTime[] = new int[n];
        int turnaroundTime[] = new int[n];
        int waitingTime[] = new int[n];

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
        int inputChoice = sc.nextInt();

        if (inputChoice == 1) {

            System.out.println("\nEnter Process Burst Time");

            for (int i = 0; i < n; i++) {

                System.out.print("P[" + (i + 1) + "]: ");
                burstTime[i] = sc.nextInt();

                if (burstTime[i] <= 0) {
                    System.out.println("Burst time must be greater than 0!");
                    i--;
                }
            }

        } else if (inputChoice == 2) {

            System.out.println("\nGenerated Process Burst Time");

            for (int i = 0; i < n; i++) {
                burstTime[i] = rand.nextInt(100) + 1;
                System.out.println("P[" + (i + 1) + "]: " + burstTime[i]);
            }

        } else {

            System.out.println("Invalid choice!");
            return;
        }

        // Copy Burst Time to Remaining Time
        int totalBurst = 0;
        int maxArrival = 0;

        for (int i = 0; i < n; i++) {

            remainingTime[i] = burstTime[i];

            totalBurst += burstTime[i];

            if (arrivalTime[i] > maxArrival) {
                maxArrival = arrivalTime[i];
            }
        }

        // Timeline includes possible CPU Idle Time
        int timeline[] = new int[maxArrival + totalBurst + 1];

        int currentTime = 0;

        // Non-Preemptive SJF
        if (choice == 1) {

            boolean completed[] = new boolean[n];
            int completedCount = 0;

            while (completedCount < n) {

                int shortest = -1;

                // Find Shortest Process That Has Arrived
                for (int i = 0; i < n; i++) {

                    if (!completed[i] && arrivalTime[i] <= currentTime) {

                        if (shortest == -1 ||
                                burstTime[i] < burstTime[shortest]) {

                            shortest = i;
                        }
                    }
                }

                // CPU Idle
                if (shortest == -1) {

                    timeline[currentTime] = 0;
                    currentTime++;
                    continue;
                }

                // Execute Selected Process
                for (int t = 0; t < burstTime[shortest]; t++) {

                    timeline[currentTime] = shortest + 1;
                    currentTime++;
                }

                completionTime[shortest] = currentTime;

                completed[shortest] = true;
                completedCount++;
            }

        // Preemptive SJF (SRTF)
        } else {

            int completedCount = 0;

            while (completedCount < n) {

                int shortest = -1;

                // Find Process With Shortest Remaining Time
                for (int i = 0; i < n; i++) {

                    if (remainingTime[i] > 0 &&
                            arrivalTime[i] <= currentTime) {

                        if (shortest == -1 ||
                                remainingTime[i] < remainingTime[shortest]) {

                            shortest = i;
                        }
                    }
                }

                // CPU Idle
                if (shortest == -1) {

                    timeline[currentTime] = 0;
                    currentTime++;
                    continue;
                }

                // Execute Process for One Time Unit
                timeline[currentTime] = shortest + 1;

                remainingTime[shortest]--;
                currentTime++;

                // Check if Process is Completed
                if (remainingTime[shortest] == 0) {

                    completionTime[shortest] = currentTime;
                    completedCount++;
                }
            }
        }
        
        // Calculate Turnaround Time and Waiting Time

        for (int i = 0; i < n; i++) {

        turnaroundTime[i] =
        completionTime[i] - arrivalTime[i];

        waitingTime[i] =
        turnaroundTime[i] - burstTime[i];
}
        // DISPLAY RESULTS

        int width = 16;

        // RESULTS HEADER
        if (choice == 1) {
            System.out.println("\n" + "=".repeat(width * 6));
            System.out.println(center("NON-PREEMPTIVE SJF RESULTS", width * 6));
            System.out.println("=".repeat(width * 6));
        } else {
            System.out.println("\n" + "=".repeat(width * 6));
            System.out.println(center("PREEMPTIVE SJF RESULTS", width * 6));
            System.out.println("=".repeat(width * 6));
        }

        System.out.println();

        // TOTAL VARIABLES
        int totalBurstTime = 0;
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;

        // TABLE HEADER
        System.out.println(
                center("Process", width) +
                center("Arrival (ms) ", width) +
                center("Burst (ms)", width) +
                center("Completion (ms)", width) +
                center("Waiting (ms)", width) +
                center("Turnaround (ms)", width)
        );

        System.out.println();

        // TABLE DATA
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
                center("TOTAL", width) +
                center("-", width) +
                center(String.valueOf(totalBurstTime), width) +
                center("-", width) +
                center(String.valueOf(totalWaitingTime), width) +
                center(String.valueOf(totalTurnaroundTime), width)
        );
        
        System.out.println ();
        
        // PERFORMANCE SUMMARY
        double avgWT = (double) totalWaitingTime / n;
        double avgTAT = (double) totalTurnaroundTime / n;

        double cpuUtilization =
                ((double) totalBurstTime / currentTime) * 100;

      
        System.out.printf("Average Waiting Time: %.2f ms%n", avgWT);
        System.out.printf("Average Turnaround Time: %.2f ms%n", avgTAT);
        System.out.printf("CPU Utilization: %.2f%%%n", cpuUtilization);

        // Prepare Gantt Chart
        int processOrder[] = new int[currentTime];
        int startTimes[] = new int[currentTime];
        int endTimes[] = new int[currentTime];

        int count = 0;
        int start = 0;

        for (int i = 1; i <= currentTime; i++) {

            if (i == currentTime || timeline[i] != timeline[start]) {

                processOrder[count] = timeline[start];
                startTimes[count] = start;
                endTimes[count] = i;

                count++;
                start = i;
            }
        }

        // Display Gantt Chart
        GanttChart chart = new GanttChart();
        chart.displayChart(processOrder, startTimes, endTimes, count);
    }
}



package com.mycompany.maincpu;

import java.util.Scanner;
import java.util.Random;

public class PriorityScheduling {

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

        // SELECT SCHEDULING MODE
        System.out.println("\nPRIORITY SCHEDULING");
        System.out.println("\nChoose Priority Scheduling Mode:");
        System.out.println("[1] Non-Preemptive");
        System.out.println("[2] Preemptive");
        System.out.print("Enter choice: ");

        int choice = sc.nextInt();

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid choice!");
            return;
        }

        // NUMBER OF PROCESSES
        System.out.print("\nEnter total number of processes (max 20): ");
        n = sc.nextInt();

        if (n < 1 || n > 20) {
            System.out.println("Invalid number of processes!");
            return;
        }

        int arrivalTime[] = new int[n];
        int burstTime[] = new int[n];
        int priority[] = new int[n];

        int remainingTime[] = new int[n];
        int completionTime[] = new int[n];
        int waitingTime[] = new int[n];
        int turnaroundTime[] = new int[n];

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

        // Choose Manual or Random Priority
        System.out.println("\nChoose Priority Input:");
        System.out.println("[1] Manual Input");
        System.out.println("[2] Random Numbers");

        System.out.println("\nPriority Range: 1-10");
        System.out.println("Higher number = Higher Priority");

        System.out.print("Enter choice: ");
        
        int priorityChoice = sc.nextInt();

        if (priorityChoice == 1) {

            System.out.println("\nEnter Process Priority (1-10)");

            for (int i = 0; i < n; i++) {

                System.out.print("P[" + (i + 1) + "]: ");
                priority[i] = sc.nextInt();

                if (priority[i] < 1 || priority[i] > 10) {
                    System.out.println("Priority must be between 1 and 10!");
                    i--;
                }
            }

        } else if (priorityChoice == 2) {

            System.out.println("\nGenerated Process Priority");

            for (int i = 0; i < n; i++) {
                priority[i] = rand.nextInt(10) + 1;
                System.out.println("P[" + (i + 1) + "]: " + priority[i]);
            }

        } else {

            System.out.println("Invalid choice!");
            return;
        }

        // INITIALIZE REMAINING TIME
        int totalBurstTime = 0;
        int maxArrival = 0;

        for (int i = 0; i < n; i++) {

            remainingTime[i] = burstTime[i];
            totalBurstTime += burstTime[i];

            if (arrivalTime[i] > maxArrival) {
                maxArrival = arrivalTime[i];
            }
        }

        // GANTT CHART TIMELINE
        int timeline[] = new int[maxArrival + totalBurstTime + 1];

        int currentTime = 0;
        int completed = 0;

        // NON-PREEMPTIVE PRIORITY SCHEDULING
        if (choice == 1) {

            System.out.println("\nNON-PREEMPTIVE PRIORITY SCHEDULING");

            boolean isCompleted[] = new boolean[n];

            while (completed < n) {

                int selected = -1;

                // SELECT HIGHEST-PRIORITY AVAILABLE PROCESS
                for (int i = 0; i < n; i++) {

                    if (!isCompleted[i] && arrivalTime[i] <= currentTime) {

                        if (selected == -1
                                || priority[i] > priority[selected]
                                || (priority[i] == priority[selected]
                                && arrivalTime[i] < arrivalTime[selected])) {

                            selected = i;
                        }
                    }
                }

                // CPU IDLE
                if (selected == -1) {

                    timeline[currentTime] = 0;
                    currentTime++;

                    continue;
                }

                // EXECUTE PROCESS COMPLETELY
                for (int t = 0; t < burstTime[selected]; t++) {

                    timeline[currentTime] = selected + 1;
                    currentTime++;
                }

                completionTime[selected] = currentTime;
                isCompleted[selected] = true;
                completed++;
            }
        }

        // PREEMPTIVE PRIORITY SCHEDULING
        else {

            System.out.println("\nPREEMPTIVE PRIORITY SCHEDULING");

            while (completed < n) {

                int selected = -1;

                // SELECT HIGHEST-PRIORITY AVAILABLE PROCESS
                for (int i = 0; i < n; i++) {

                    if (remainingTime[i] > 0
                            && arrivalTime[i] <= currentTime) {

                        if (selected == -1
                                || priority[i] > priority[selected]
                                || (priority[i] == priority[selected]
                                && arrivalTime[i] < arrivalTime[selected])) {

                            selected = i;
                        }
                    }
                }

                // CPU IDLE
                if (selected == -1) {

                    timeline[currentTime] = 0;
                    currentTime++;

                    continue;
                }

                // EXECUTE PROCESS FOR 1 MS
                timeline[currentTime] = selected + 1;

                remainingTime[selected]--;
                currentTime++;

                // CHECK PROCESS COMPLETION
                if (remainingTime[selected] == 0) {

                    completionTime[selected] = currentTime;
                    completed++;
                }
            }
        }

        // CALCULATE WAITING AND TURNAROUND TIME
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;

        for (int i = 0; i < n; i++) {

            turnaroundTime[i] =
                    completionTime[i] - arrivalTime[i];

            waitingTime[i] =
                    turnaroundTime[i] - burstTime[i];

            totalWaitingTime += waitingTime[i];
            totalTurnaroundTime += turnaroundTime[i];
        }

        // DISPLAY TABLE
        System.out.println();

        int width = 16;

        System.out.println("=".repeat(width * 7));

        if (choice == 1) {
            System.out.println(center("NON-PREEMPTIVE PRIORITY RESULTS", width * 7));
        } else {
            System.out.println(center("PREEMPTIVE PRIORITY RESULTS", width * 7));
        }

        System.out.println("=".repeat(width * 7));

        System.out.println(
                center("Process", width) +
                center("Arrival (ms)", width) +
                center("Burst (ms)", width) +
                center("Priority", width) +
                center("Completion (ms)", width) +
                center("Waiting (ms)", width) +
                center("Turnaround (ms)", width)
        );

        System.out.println();

        for (int i = 0; i < n; i++) {

            System.out.println(
                    center("P[" + (i + 1) + "]", width) +
                    center(String.valueOf(arrivalTime[i]), width) +
                    center(String.valueOf(burstTime[i]), width) +
                    center(String.valueOf(priority[i]), width) +
                    center(String.valueOf(completionTime[i]), width) +
                    center(String.valueOf(waitingTime[i]), width) +
                    center(String.valueOf(turnaroundTime[i]), width)
            );
        }

        // TOTAL ROW
        System.out.println("-".repeat(width * 7));

        System.out.println(
                center("TOTAL:", width) +
                center("-", width) +
                center(String.valueOf(totalBurstTime), width) +
                center("-", width) +
                center("-", width) +
                center(String.valueOf(totalWaitingTime), width) +
                center(String.valueOf(totalTurnaroundTime), width)
        );

        System.out.println();

        // PERFORMANCE SUMMARY
        double averageWaitingTime =
                (double) totalWaitingTime / n;

        double averageTurnaroundTime =
                (double) totalTurnaroundTime / n;

        System.out.printf("Average Waiting Time: %.2f ms\n",
                averageWaitingTime);

        System.out.printf("Average Turnaround Time: %.2f ms\n",
                averageTurnaroundTime);

        // CALCULATE CPU UTILIZATION
        double cpuUtilization =
                ((double) totalBurstTime / currentTime) * 100;

        // DISPLAY CPU UTILIZATION
        System.out.printf("\nCPU Utilization: %.2f%%\n",
                cpuUtilization);

        // GANTT CHART DATA
        int chartOrder[] = new int[currentTime + 1];
        int startTimes[] = new int[currentTime + 1];
        int endTimes[] = new int[currentTime + 1];

        int count = 0;

        int start = 0;
        int currentProcess = timeline[0];

        for (int i = 1; i <= currentTime; i++) {

            if (i == currentTime || timeline[i] != currentProcess) {

                chartOrder[count] = currentProcess;
                startTimes[count] = start;
                endTimes[count] = i;

                count++;

                if (i < currentTime) {

                    currentProcess = timeline[i];
                    start = i;
                }
            }
        }

        // DISPLAY GANTT CHART
        GanttChart chart = new GanttChart();

        chart.displayChart(
                chartOrder,
                startTimes,
                endTimes,
                count
        );
    }
}

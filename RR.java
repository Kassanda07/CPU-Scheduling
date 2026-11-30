
package com.mycompany.maincpu;

import java.util.Scanner;
import java.util.Random;
import java.util.Queue;
import java.util.ArrayDeque;

public class RR {

    // TABLE
    public static String center(String text, int width) {

        int spaces = width - text.length();

        if (spaces <= 0) {
            return text + " ";
        }

        int left = spaces / 2;
        int right = spaces - left;

        return " ".repeat(left) + text + " ".repeat(right);
    }

    // PROCESS
    public void run(Scanner sc) {

        Random rand = new Random();

        int n;
        int quantum = 2;

        System.out.println("\nROUND ROBIN");

        // NUMBER OF PROCESSES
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

        // ARRIVAL TIME INPUT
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

                System.out.println(
                        "P[" + (i + 1) + "]: " + arrivalTime[i]
                );
            }

        } else {

            System.out.println("Invalid choice!");
            return;
        }

        // BURST TIME INPUT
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

                System.out.println(
                        "P[" + (i + 1) + "]: " + burstTime[i]
                );
            }

        } else {

            System.out.println("Invalid choice!");
            return;
        }

        // INITIALIZE REMAINING TIME
        int totalBurstTime = 0;

        for (int i = 0; i < n; i++) {

            remainingTime[i] = burstTime[i];

            totalBurstTime += burstTime[i];
        }

        // SORT PROCESS INDICES BY ARRIVAL TIME
        // Ties are arranged according to original process order.

        int arrivalOrder[] = new int[n];

        for (int i = 0; i < n; i++) {
            arrivalOrder[i] = i;
        }

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                int first = arrivalOrder[j];
                int second = arrivalOrder[j + 1];

                if (arrivalTime[first] > arrivalTime[second]) {

                    int temp = arrivalOrder[j];

                    arrivalOrder[j] = arrivalOrder[j + 1];
                    arrivalOrder[j + 1] = temp;
                }
            }
        }

        // READY QUEUE
        Queue<Integer> readyQueue = new ArrayDeque<>();

        int arrivalIndex = 0;
        int currentTime = 0;

        // GANTT CHART DATA
        int capacity = totalBurstTime + n + 1;

        int processOrder[] = new int[capacity];
        int startTimes[] = new int[capacity];
        int endTimes[] = new int[capacity];

        int count = 0;

        // ROUND ROBIN SCHEDULING
        int completedCount = 0;

        while (completedCount < n) {

            // ADD ARRIVED PROCESSES TO READY QUEUE
            while (arrivalIndex < n &&
                    arrivalTime[arrivalOrder[arrivalIndex]] <= currentTime) {

                readyQueue.add(arrivalOrder[arrivalIndex]);

                arrivalIndex++;
            }

            // CPU IDLE IF READY QUEUE IS EMPTY
            if (readyQueue.isEmpty()) {

                int nextArrival = arrivalTime[arrivalOrder[arrivalIndex]];

                processOrder[count] = 0;
                startTimes[count] = currentTime;
                endTimes[count] = nextArrival;

                count++;

                currentTime = nextArrival;

                continue;
            }

            // GET FIRST PROCESS FROM READY QUEUE
            int process = readyQueue.poll();

            int startTime = currentTime;

            // EXECUTE PROCESS FOR ONE TIME QUANTUM
            int executionTime = Math.min(
                    quantum,
                    remainingTime[process]
            );

            currentTime += executionTime;

            remainingTime[process] -= executionTime;

            // STORE GANTT CHART DATA
            processOrder[count] = process + 1;
            startTimes[count] = startTime;
            endTimes[count] = currentTime;

            count++;

            // ADD NEWLY ARRIVED PROCESSES BEFORE REQUEUEING
            // THE PROCESS THAT USED ITS TIME QUANTUM.

            while (arrivalIndex < n &&
                    arrivalTime[arrivalOrder[arrivalIndex]] <= currentTime) {

                readyQueue.add(arrivalOrder[arrivalIndex]);

                arrivalIndex++;
            }

            // CHECK IF PROCESS IS COMPLETED
            if (remainingTime[process] == 0) {

                completionTime[process] = currentTime;

                completedCount++;

            } else {

                // RETURN UNFINISHED PROCESS TO END OF QUEUE
                readyQueue.add(process);
            }
        }

        // CALCULATE TURNAROUND TIME AND WAITING TIME
        for (int i = 0; i < n; i++) {

            turnaroundTime[i] =
                    completionTime[i] - arrivalTime[i];

            waitingTime[i] =
                    turnaroundTime[i] - burstTime[i];
        }

        // DISPLAY RESULTS
        int width = 16;

        System.out.println("\n" + "=".repeat(width * 6));
        System.out.println(center("ROUND ROBIN RESULTS", width * 6));
        System.out.println("=".repeat(width * 6));

        System.out.println();

        // TOTAL VARIABLES
        int totalWaitingTime = 0;
        int totalTurnaroundTime = 0;

        // TABLE HEADER
        System.out.println(
                center("Process", width) +
                center("Arrival (ms)", width) +
                center("Burst (ms)", width) +
                center("Completion (ms)", width) +
                center("Waiting (ms)", width) +
                center("Turnaround (ms)", width)
        );

        System.out.println();

        // TABLE DATA
        for (int i = 0; i < n; i++) {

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

        // PERFORMANCE SUMMARY
        double avgWT = (double) totalWaitingTime / n;

        double avgTAT = (double) totalTurnaroundTime / n;

        double cpuUtilization =
                ((double) totalBurstTime / currentTime) * 100;

        System.out.println(); //Space

        System.out.println("Time Quantum: " + quantum + " ms");

        System.out.printf(
                "Average Waiting Time: %.2f ms%n", avgWT
        );

        System.out.printf(
                "Average Turnaround Time: %.2f ms%n", avgTAT
        );

        System.out.printf(
                "CPU Utilization: %.2f%%%n", cpuUtilization
        );

        // DISPLAY GANTT CHART
        GanttChart chart = new GanttChart();

        chart.displayChart(
                processOrder,
                startTimes,
                endTimes,
                count
        );
    }
}


package com.mycompany.maincpu;

public class GanttChart {

    public void displayChart(
            int processOrder[],
            int startTimes[],
            int endTimes[],
            int count) {

        if (count <= 0) {
            return;
        }

        int scale = 2;
        int maxWidth = 20;

        int segmentWidths[] = new int[count];

        // Calculate segment widths
        for (int i = 0; i < count; i++) {

            String processName = (processOrder[i] == 0)
                    ? "IDLE"
                    : "P" + processOrder[i];

            String interval = startTimes[i] + "-"
                    + endTimes[i] + " ms";

            int duration = endTimes[i] - startTimes[i];

            int minimumWidth = Math.max(
                    processName.length() + 2,
                    interval.length() + 2
            );

            int proportionalWidth = duration * scale;

            segmentWidths[i] = Math.max(
                    minimumWidth,
                    Math.min(proportionalWidth, maxWidth)
            );
        }

        System.out.println("\nGANTT CHART");

        // TOP BORDER
        for (int i = 0; i < count; i++) {
            System.out.print("+" + "-".repeat(segmentWidths[i]));
        }
        System.out.println("+");

        // PROCESS NAMES
        for (int i = 0; i < count; i++) {

            String processName = (processOrder[i] == 0)
                    ? "IDLE"
                    : "P" + processOrder[i];

            System.out.print(
                    "|" + center(processName, segmentWidths[i])
            );
        }

        System.out.println("|");

        // MIDDLE BORDER
        for (int i = 0; i < count; i++) {
            System.out.print("+" + "-".repeat(segmentWidths[i]));
        }
        System.out.println("+");

        // TIME INTERVALS
        for (int i = 0; i < count; i++) {

            String interval = startTimes[i] + "-"
                    + endTimes[i] + " ms";

            System.out.print(
                    "|" + center(interval, segmentWidths[i])
            );
        }

        System.out.println("|");

        // BOTTOM BORDER
        for (int i = 0; i < count; i++) {
            System.out.print("+" + "-".repeat(segmentWidths[i]));
        }

        System.out.println("+");
    }

    // CENTER TEXT
    public static String center(String text, int width) {

        int spaces = width - text.length();

        if (spaces <= 0) {
            return text;
        }

        int left = spaces / 2;
        int right = spaces - left;

        return " ".repeat(left)
                + text
                + " ".repeat(right);
    }
}
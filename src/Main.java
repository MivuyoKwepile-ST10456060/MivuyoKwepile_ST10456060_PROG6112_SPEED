import java.util.Arrays;

public class Main {


    public static void main(String[] args) {
        String[][] speed = {{"128km", "135km", "139km"}, {"155km", "129km", "175km"}, {"129km", "130km", "185km"}, {"195km", "155km", "221km"}};
        String[][] provinces = {{"JHB"}, {"DBN"}, {"CTN"}, {"PE"}};
        String[][] months = {{"JAN"}, {"FEB"}, {"MAR"}};

        System.out.println("*********************************************");
        System.out.println("SPEEDING FINES REPORT");
        System.out.println("*********************************************");
        System.out.println("|       |JAN       |FEB      | MAR    |");

        for (int i = 0; i < provinces.length; i++) {
            System.out.printf("| %-6s| %-9s| %-8s| %-7s|%n",
                    Arrays.toString(provinces[i]),
                    speed[i][0],
                    speed[i][1],
                    speed[i][2]);
        }
        System.out.println("*********************************************");
        System.out.println("SPEEDING FINES STATISTICS");
        System.out.println("*********************************************");
        System.out.println("Maximum speed captured: " + speed);
        System.out.println("Minimum speed captured: " + speed);

        }

    }

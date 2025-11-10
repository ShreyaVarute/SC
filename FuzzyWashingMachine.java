import java.util.Scanner;

public class FuzzyWashingMachine {

    public static double dirtinessLow(double dirt) {
        if (dirt <= 3) return 1;
        else if (dirt > 3 && dirt < 6) return (6 - dirt) / 3.0;
        else return 0;
    }

    public static double dirtinessMedium(double dirt) {
        if (dirt > 3 && dirt < 6) return (dirt - 3) / 3.0;
        else if (dirt >= 6 && dirt <= 8) return 1;
        else if (dirt > 8 && dirt < 10) return (10 - dirt) / 2.0;
        else return 0;
    }

    public static double dirtinessHigh(double dirt) {
        if (dirt >= 8) return 1;
        else if (dirt > 6 && dirt < 8) return (dirt - 6) / 2.0;
        else return 0;
    }

    public static double loadSmall(double load) {
        if (load <= 3) return 1;
        else if (load > 3 && load < 5) return (5 - load) / 2.0;
        else return 0;
    }

    public static double loadMedium(double load) {
        if (load > 3 && load < 5) return (load - 3) / 2.0;
        else if (load >= 5 && load <= 7) return 1;
        else if (load > 7 && load < 9) return (9 - load) / 2.0;
        else return 0;
    }

    public static double loadLarge(double load) {
        if (load >= 7) return 1;
        else if (load > 5 && load < 7) return (load - 5) / 2.0;
        else return 0;
    }

    public static double fuzzyRules(double dirt, double load) {
        double lowDirt = dirtinessLow(dirt);
        double medDirt = dirtinessMedium(dirt);
        double highDirt = dirtinessHigh(dirt);

        double smallLoad = loadSmall(load);
        double medLoad = loadMedium(load);
        double largeLoad = loadLarge(load);

        double rule1Strength = Math.min(lowDirt, smallLoad);
        double rule2Strength = Math.min(medDirt, medLoad);
        double rule3Strength = Math.max(highDirt, largeLoad);

        double numerator = (rule1Strength * 20) + (rule2Strength * 40) + (rule3Strength * 60);
        double denominator = rule1Strength + rule2Strength + rule3Strength;

        if (denominator == 0) return 30;

        return numerator / denominator;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the dirtiness level (e.g., 0-10): ");
        double dirtiness = scanner.nextDouble();

        System.out.print("Enter the load size (e.g., 0-10): ");
        double load = scanner.nextDouble();

        double washTime = fuzzyRules(dirtiness, load);

        System.out.printf("Recommended Wash Time: %.2f minutes%n", washTime);

        scanner.close();
    }
}


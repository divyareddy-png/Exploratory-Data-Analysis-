import java.nio.file.*;
import java.util.*;

public class EDAProject {

    public static void main(String[] args) {

        String filePath = "data/Mall_Customers.csv";

        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            List<Double> ages = new ArrayList<>();
            List<Double> incomes = new ArrayList<>();
            List<Double> spendings = new ArrayList<>();

            int male = 0;
            int female = 0;

            for (int i = 1; i < lines.size(); i++) {
                String[] data = lines.get(i).split(",");

                if (data.length < 5) continue;

                if (data[1].equalsIgnoreCase("Male")) male++;
                else if (data[1].equalsIgnoreCase("Female")) female++;

                ages.add(Double.parseDouble(data[2]));
                incomes.add(Double.parseDouble(data[3]));
                spendings.add(Double.parseDouble(data[4]));
            }

            System.out.println("EXPLORATORY DATA ANALYSIS");
            System.out.println("------------------------");
            System.out.println("Total Customers: " + ages.size());
            System.out.println("Male Customers: " + male);
            System.out.println("Female Customers: " + female);

            System.out.println("\nAVERAGES");
            System.out.println("Average Age: " + mean(ages));
            System.out.println("Average Income: " + mean(incomes));
            System.out.println("Average Spending: " + mean(spendings));

            System.out.println("\nCORRELATION ANALYSIS");

            double ageIncome = correlation(ages, incomes);
            double ageSpending = correlation(ages, spendings);
            double incomeSpending = correlation(incomes, spendings);

            System.out.println("Age vs Income: " + ageIncome);
            System.out.println("Age vs Spending: " + ageSpending);
            System.out.println("Income vs Spending: " + incomeSpending);

            Files.createDirectories(Paths.get("output"));

            List<String> report = Arrays.asList(
                "EXPLORATORY DATA ANALYSIS REPORT",
                "Total Customers: " + ages.size(),
                "Male Customers: " + male,
                "Female Customers: " + female,
                "Average Age: " + mean(ages),
                "Average Income: " + mean(incomes),
                "Average Spending Score: " + mean(spendings),
                "",
                "CORRELATION ANALYSIS",
                "Age vs Income: " + ageIncome,
                "Age vs Spending: " + ageSpending,
                "Income vs Spending: " + incomeSpending,
"",
"IMPORTANT FINDINGS",
"1. Age has a weak negative relationship with spending score.",
"2. Annual income has almost no linear relationship with spending score.",
"3. Age and annual income have almost no linear relationship.",
"4. The dataset contains more female customers than male customers.",
"5. Customer spending behaviour cannot be explained by income alone."
            );

            Files.write(Paths.get("output/eda_report.txt"), report);

            System.out.println("\nEDA report updated successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static double mean(List<Double> values) {
        double sum = 0;
        for (double value : values) sum += value;
        return sum / values.size();
    }

    static double correlation(List<Double> x, List<Double> y) {

        double meanX = mean(x);
        double meanY = mean(y);

        double numerator = 0;
        double sumX = 0;
        double sumY = 0;

        for (int i = 0; i < x.size(); i++) {

            double dx = x.get(i) - meanX;
            double dy = y.get(i) - meanY;

            numerator += dx * dy;
            sumX += dx * dx;
            sumY += dy * dy;
        }

        double denominator = Math.sqrt(sumX * sumY);

        if (denominator == 0) return 0;

        return numerator / denominator;
    }
}
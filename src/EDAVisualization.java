
import java.io.*;
import java.nio.file.*;
import java.util.*;

public class EDAVisualization {

    public static void main(String[] args) {

        String filePath = "data/Mall_Customers.csv";

        try {
            List<String> lines = Files.readAllLines(Paths.get(filePath));

            int male = 0;
            int female = 0;
            int[] ageGroups = new int[6];

            List<Integer> income = new ArrayList<>();
            List<Integer> spending = new ArrayList<>();

            for (int i = 1; i < lines.size(); i++) {

                String[] data = lines.get(i).split(",");

                String genre = data[1];
                int age = Integer.parseInt(data[2]);
                int annualIncome = Integer.parseInt(data[3]);
                int spendingScore = Integer.parseInt(data[4]);

                if (genre.equalsIgnoreCase("Male")) {
                    male++;
                } else {
                    female++;
                }

                if (age <= 20) ageGroups[0]++;
                else if (age <= 30) ageGroups[1]++;
                else if (age <= 40) ageGroups[2]++;
                else if (age <= 50) ageGroups[3]++;
                else if (age <= 60) ageGroups[4]++;
                else ageGroups[5]++;

                income.add(annualIncome);
                spending.add(spendingScore);
            }

            Files.createDirectories(Paths.get("visualizations"));

            createBarChart("Customer Gender Distribution",
                    new String[]{"Male", "Female"},
                    new int[]{male, female},
                    "gender_distribution.svg");

            createBarChart("Customer Age Distribution",
                    new String[]{"<=20", "21-30", "31-40",
                            "41-50", "51-60", ">60"},
                    ageGroups,
                    "age_distribution.svg");

            createScatterChart(income, spending,
                    "income_spending_scatter.svg");

            System.out.println("Visualizations created successfully!");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    static String escapeXml(String value) {
        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&apos;");
    }

    static void createBarChart(String title, String[] labels,
                               int[] values, String filename)
                               throws IOException {

        StringBuilder svg = new StringBuilder();

        svg.append("<svg xmlns='http://www.w3.org/2000/svg' width='700' height='450'>");
        svg.append("<rect width='100%' height='100%' fill='white'/>");

        svg.append("<text x='350' y='40' text-anchor='middle' font-size='22'>")
           .append(escapeXml(title)).append("</text>");

        int max = 1;

        for (int value : values) {
            max = Math.max(max, value);
        }

        int barWidth = 60;
        int gap = 50;

        for (int i = 0; i < values.length; i++) {

            int barHeight = values[i] * 280 / max;
            int x = 100 + i * (barWidth + gap);
            int y = 350 - barHeight;

            svg.append("<rect x='").append(x)
               .append("' y='").append(y)
               .append("' width='").append(barWidth)
               .append("' height='").append(barHeight)
               .append("' fill='steelblue'/>");

            svg.append("<text x='").append(x + 30)
               .append("' y='").append(y - 10)
               .append("' text-anchor='middle'>")
               .append(values[i]).append("</text>");

            svg.append("<text x='").append(x + 30)
               .append("' y='375' text-anchor='middle'>")
               .append(escapeXml(labels[i])).append("</text>");
        }

        svg.append("</svg>");

        Files.writeString(Paths.get("visualizations/" + filename),
                          svg.toString());
    }

    static void createScatterChart(List<Integer> income,
                                   List<Integer> spending,
                                   String filename) throws IOException {

        StringBuilder svg = new StringBuilder();

        svg.append("<svg xmlns='http://www.w3.org/2000/svg' width='700' height='450'>");
        svg.append("<rect width='100%' height='100%' fill='white'/>");

        svg.append("<text x='350' y='35' text-anchor='middle' font-size='22'>Annual Income vs Spending Score</text>");

        svg.append("<line x1='70' y1='380' x2='650' y2='380' stroke='black'/>");
        svg.append("<line x1='70' y1='60' x2='70' y2='380' stroke='black'/>");

        for (int i = 0; i < income.size(); i++) {

            int x = 70 + income.get(i) * 4;
            int y = 380 - spending.get(i) * 3;

            svg.append("<circle cx='").append(x)
               .append("' cy='").append(y)
               .append("' r='4' fill='steelblue'/>");
        }

        svg.append("<text x='350' y='425' text-anchor='middle'>Annual Income (k$)</text>");
        svg.append("<text x='20' y='220' transform='rotate(-90 20 220)' text-anchor='middle'>Spending Score</text>");

        svg.append("</svg>");

        Files.writeString(Paths.get("visualizations/" + filename),
                          svg.toString());
    }
}

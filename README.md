# Exploratory Data Analysis (EDA) Using Java

## Project Overview
This project performs Exploratory Data Analysis (EDA) on the Mall Customers dataset using Java. It analyzes customer information to understand age, gender, annual income, and spending behaviour.

## Dataset
- Dataset Name: Mall Customers
- Total Records: 200
- Features:
  - Customer ID
  - Gender
  - Age
  - Annual Income (k$)
  - Spending Score (1-100)

## Technologies Used
- Java
- Visual Studio Code
- CSV Dataset
- SVG Visualizations

## Project Features
1. Reads customer data from a CSV file.
2. Calculates total male and female customers.
3. Calculates average age, annual income, and spending score.
4. Performs correlation analysis.
5. Generates a structured EDA report.
6. Creates three data visualizations.

## Visualizations
1. Gender Distribution
2. Age Distribution
3. Annual Income vs Spending Score

## Project Structure
- `data/` – Contains the dataset.
- `src/` – Contains Java source files.
- `output/` – Contains the generated report and compiled Java files.
- `visualizations/` – Contains SVG charts.
- `lib/` – Libraries folder.

## How to Run

Compile the Java files:

```powershell
javac -d output src\EDAProject.java
javac -d output src\EDAVisualization.java
```

Run the analysis:

```powershell
java -cp output EDAProject
```

Generate visualizations:

```powershell
java -cp output EDAVisualization
```

## Key Findings
- Total customers: 200.
- Female customers: 112.
- Male customers: 88.
- Average age: 38.85 years.
- Average annual income: 60.56 (k$).
- Average spending score: 50.2.
- Age has a negative relationship with spending score.
- Annual income has almost no linear relationship with spending score.

## Conclusion
The analysis provides insights into customer demographics, income, and spending behaviour. The visualizations and statistical results help understand customer patterns and support data-driven decisions.
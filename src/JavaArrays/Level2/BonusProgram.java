package JavaArrays.Level2;
import java.util.Scanner;
public class BonusProgram {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            double[][] emp = new double[10][2]; // salary, years
            double[] bonus = new double[10];
            double[] newSalary = new double[10];
            double totalBonus = 0, totalOld = 0, totalNew = 0;
            for (int i = 0; i < 10; i++) {
                System.out.print("Salary of employee " + (i + 1) + ": ");
                emp[i][0] = sc.nextDouble();
                System.out.print("Years of service: ");
                emp[i][1] = sc.nextDouble();
                if (emp[i][0] <= 0 || emp[i][1] < 0) {
                    i--;
                    continue;
                }
            }
            for (int i = 0; i < 10; i++) {
                if (emp[i][1] > 5)
                    bonus[i] = emp[i][0] * 0.05;
                else
                    bonus[i] = emp[i][0] * 0.02;
                newSalary[i] = emp[i][0] + bonus[i];
                totalBonus += bonus[i];
                totalOld += emp[i][0];
                totalNew += newSalary[i];
            }
            System.out.println("Total Bonus = " + totalBonus);
            System.out.println("Total Old Salary = " + totalOld);
            System.out.println("Total New Salary = " + totalNew);
        }
    }


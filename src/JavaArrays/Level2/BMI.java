package JavaArrays.Level2;
import java.util.Scanner;
public class BMI {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            int n = sc.nextInt();

            double[] w = new double[n];
            double[] h = new double[n];
            double[] bmi = new double[n];
            String[] status = new String[n];

            for (int i = 0; i < n; i++) {
                w[i] = sc.nextDouble();
                h[i] = sc.nextDouble();
                bmi[i] = w[i] / (h[i] * h[i]);

                if (bmi[i] <= 18.4) status[i] = "Underweight";
                else if (bmi[i] <= 24.9) status[i] = "Normal";
                else if (bmi[i] <= 39.9) status[i] = "Overweight";
                else status[i] = "Obese";
            }

            for (int i = 0; i < n; i++)
                System.out.println(bmi[i] + " " + status[i]);
        }
    }


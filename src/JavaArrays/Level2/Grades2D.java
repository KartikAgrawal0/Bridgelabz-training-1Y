package JavaArrays.Level2;

public class Grades2D {
        public static void main(String[] args) {
            int[][] marks = {{70,80,90},{60,65,70}};
            double[] percent = new double[2];

            for (int i = 0; i < 2; i++) {
                percent[i] = (marks[i][0] + marks[i][1] + marks[i][2]) / 3.0;
                System.out.println(percent[i]);
            }
        }
    }


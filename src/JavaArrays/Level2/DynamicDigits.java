package JavaArrays.Level2;

public class DynamicDigits {

        public static void main(String[] args) {
            int num = 987654321;
            int maxDigit = 5;
            int[] digits = new int[maxDigit];
            int index = 0;

            while (num != 0) {
                if (index == maxDigit) {
                    maxDigit += 5;
                    int[] temp = new int[maxDigit];
                    System.arraycopy(digits, 0, temp, 0, digits.length);
                    digits = temp;
                }
                digits[index++] = num % 10;
                num /= 10;
            }

            int largest = 0, second = 0;
            for (int i = 0; i < index; i++) {
                if (digits[i] > largest) {
                    second = largest;
                    largest = digits[i];
                } else if (digits[i] > second && digits[i] != largest) {
                    second = digits[i];
                }
            }

            System.out.println(largest + " " + second);
        }
    }

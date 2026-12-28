/* Write a method to calculate the average of array elements. */


class Average {

    public double calculateAverage(int[] arr) {
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }

        double avg = (double) sum / arr.length;
        return avg;
    }

    public static void main(String[] args) {
        Average a1 = new Average();
        int[] numbers = { 10, 90, 80, 50 };

        double result = a1.calculateAverage(numbers);
        
        System.out.println("AVERAGE OF GIVEN ARRAY IS: " + result);
    }
}

public class PracticeDSA {

    public static void main(String[] args) {
        frequencyPlain();

    }

    // class FrequencyPlain {
    public static void frequencyPlain() {
        int[] nums = { 1, 2, 2, 3, 3, 3 };
        int[] freq = new int[10]; // assume numbers 0–9

        for (int n : nums) {
            freq[n]++;
        }

        for (int i = 0; i < freq.length; i++) {
            if (freq[i] > 0) {
                System.out.println(i + " appears " + freq[i] + " times");
            }
        }
    }

}

import java.util.stream.IntStream;

public class PrefixSumJava8 {

    public static void main(String[] args) {
        int[] nums = { 2, 4, 6, 8 };
        int[] prefix = new int[nums.length];

        IntStream.range(0, nums.length)
                .forEach(i -> prefix[i] = i == 0 ? nums[0] : prefix[i - 1] + nums[i]);

        IntStream.of(prefix).forEach(p -> System.out.print(p + " "));

    }

}

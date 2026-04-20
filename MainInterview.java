import java.util.ArrayList;
import java.util.List;

public class MainInterview {

    public static void main(String[] args) {

        ArrayList<String> strings = new ArrayList<>();
        strings.add("aa");
        strings.add("bb");
        strings.add("cc");

        ArrayList<String> strings2 = new ArrayList<>();
        strings2.add("cc");
        strings2.add("dd");
        strings2.add("aa");

        // collect common elements and print each twice, comma-separated
        // join two arraylists strings and strings2, filter for "aa", and collect the
        // results in result
        List<String> strstream = strings.stream()
                .filter(str -> str.equals("aa") && strings2.contains(str))
                .flatMap(str -> java.util.stream.Stream.of(str, str)) // duplicate each element
                .toList(); // collect to list
        /*
         * for (String str1 : strings) {
         * for (String str2 : strings2) {
         * if (str1.equals(str2) && str1.equals("aa")) {
         * result.add(str1);
         * result.add(str1);
         * break;
         * }
         * }
         * }
         */
        System.out.println(String.join(",", strstream));
    }
}

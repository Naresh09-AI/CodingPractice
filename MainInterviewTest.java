import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class MainInterviewTest {
    public static void main(String[] args) throws Exception {
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        java.io.PrintStream ps = new java.io.PrintStream(baos);
        java.io.PrintStream old = System.out;
        System.setOut(ps);
        try {
            MainInterview.main(new String[0]);
        } finally {
            System.out.flush();
            System.setOut(old);
        }
        String out = baos.toString().trim();
        String expected = "aa,aa";
        if (!out.equals(expected)) {
            System.err.println("TEST FAILED: expected \"" + expected + "\" but got \"" + out + "\"");
            System.exit(1);
        } else {
            System.out.println("TEST PASSED");
        }
    }
}

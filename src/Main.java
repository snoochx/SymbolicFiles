import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new FileReader("24.txt"));

        int maxLen = 1;
        int currentLen = 1;

        int prev = br.read();
        int curr;

        while ((curr = br.read()) != -1) {
            if (curr != prev) {
                currentLen++;
            } else {
                currentLen = 1;
            }
            maxLen = Math.max(maxLen, currentLen);
            prev = curr;
        }

        br.close();
        System.out.println(maxLen);
    }
}

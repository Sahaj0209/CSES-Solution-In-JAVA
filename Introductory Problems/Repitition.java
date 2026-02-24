import java.io.*;

public class Repitition {
    public static void main(String[] args) throws Exception {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));

        String s = br.readLine();

        int max = 1;
        int curr = 1;

        for (int i = 1; i < s.length(); i++) {
            if (s.charAt(i) == s.charAt(i - 1)) {
                curr++;
            } else {
                curr = 1;
            }
            max = Math.max(max, curr);
        }

        out.println(max);
        out.flush();
    }
}
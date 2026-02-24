import java.io.*;
public class Permutations {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        int n = Integer.parseInt(br.readLine());
        if (n == 2 || n == 3) {
            out.println("NO SOLUTION");
        } 
        else {
            for (int i = 2; i <= n; i += 2) {
                out.print(i + " ");
            }
            for (int i = 1; i <= n; i += 2) {
                out.print(i + " ");
            }
        }
        out.flush();
    }
}
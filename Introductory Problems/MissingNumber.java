import java.io.*;
import java.util.*;

public class MissingNumber {
    public static void main(String[] args) throws Exception {
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
        
        long n = Long.parseLong(br.readLine());
        long sum = 0;

        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 1; i < n; i++) {
            sum += Long.parseLong(st.nextToken());
        }

        long totalSum = (n * (n + 1)) / 2;
        long missingNum = totalSum - sum;

        out.println(missingNum);
        out.flush();
    }
}
import java.io.*;
class WeirdAlgorithm{
  public static void main(String[] args) throws IOException {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      long n = Long.parseLong(br.readLine().trim());
      StringBuilder sb = new StringBuilder();
      sb.append(n);
      while(n != 1){
        if(n % 2 == 0) n /= 2;
        else n = n * 3 + 1;
        sb.append(' ').append(n);
      }
      PrintWriter pw = new PrintWriter(new BufferedWriter(new OutputStreamWriter(System.out)));
      pw.println(sb);
      pw.flush();
  }
}
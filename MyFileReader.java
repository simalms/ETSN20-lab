import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class MyFileReader {
    public static void main(String[] args) {

        BufferedReader reader;

        if (args.length != 2){
            System.out.println("Need 2 arguments");
            return;
        }

        String pattern = args[0];
        String filename = args[1];

         try {
          reader = new BufferedReader(new FileReader(filename));
          String line = reader.readLine();

          while (line != null) {
           if (line.contains(pattern)) {
               System.out.println(line);
           }
           line = reader.readLine();
          }

          reader.close();
          } catch (IOException e) {
            System.err.println("Could not read the file: " + e.getMessage());
          }
        }

}

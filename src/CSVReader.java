import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CSVReader {
    public static void main(String[] args) {
        String csvFile = "data\\students.csv";
        String line;
        String csvSplitBy = ",";
        int lineCount = 0;
        
        System.out.println("NIM, NAMA, UMUR, PRODI");
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
            while ((line = br.readLine()) != null) {
                lineCount++;
                if(lineCount > 1) {
                    String[] student = line.split(csvSplitBy);
                    System.out.println(student[0] + " , " + student[1] + " , " + student[2] + " , " + student[3]);
                }
            }
            System.out.println("\nJumlah baris data dalam students.csv: " + (lineCount - 1));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

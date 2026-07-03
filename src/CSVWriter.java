import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class CSVWriter {
    public static void main(String[] args) {
        String csvFile = "data\\new_students.csv";
        
        Scanner scanner = new Scanner(System.in);
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(csvFile))) {
            // Write header
            bw.write("NIM,NAMA,UMUR,PRODI");
            bw.newLine();
            
            System.out.println("Masukkan data siswa (ketik 'selesai' untuk berhenti):");
            boolean moreData = true;
            
            while (moreData) {
                System.out.print("NIM: ");
                String nim = scanner.nextLine();
                
                if (nim.equalsIgnoreCase("selesai")) {
                    moreData = false;
                    break;
                }
                
                System.out.print("NAMA: ");
                String nama = scanner.nextLine();
                
                System.out.print("UMUR: ");
                String umur = scanner.nextLine();
                
                System.out.print("PRODI: ");
                String prodi = scanner.nextLine();
                
                String line = nim + "," + nama + "," + umur + "," + prodi;
                bw.write(line);
                bw.newLine();
                
                System.out.println("Data berhasil ditambahkan!\n");
            }
            
            System.out.println("File " + csvFile + " berhasil dibuat!");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
}

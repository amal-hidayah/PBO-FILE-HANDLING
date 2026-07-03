PRAKTIKUM 11 - FILE HANDLING IN JAVA
====================================

Project Structure:
- src/          : Contains all Java source files (.java)
- data/         : Contains all data files (CSV, TXT)
- README.md     : This file

Files Created:
==============

1. DATA FILES:
   - students.csv       : Original student data (4 records)
   - file1.txt         : Sample text file 1 for merging
   - file2.txt         : Sample text file 2 for merging
   - merge.txt         : Result of merging file1.txt and file2.txt
   - students_copy.csv : Copy of students.csv

2. JAVA SOURCE FILES:

   a) CSVReader.java
      Purpose: Reads and displays CSV file data with row counting
      Features:
        - Reads students.csv
        - Displays all student records
        - Shows total number of data rows
      
      Usage: java -cp src CSVReader
      
      Output Example:
        NIM, NAMA, UMUR, PRODI
        01 , Andri , 21 , TI
        02 , Bebeb , 22 , TI
        03 , Cica , 21 , TE
        04 , Dedi , 22 , TE
        Jumlah baris data dalam students.csv: 4

   b) CSVWriter.java
      Purpose: Writes CSV data from user input
      Features:
        - Accepts user input for student records
        - Writes to new_students.csv
        - Uses Scanner for interactive input
        - Type 'selesai' to stop entering data
      
      Usage: java -cp src CSVWriter
      
      Interactive Prompts:
        - NIM:
        - NAMA:
        - UMUR:
        - PRODI:

   c) FileMerge.java
      Purpose: Merges two text files into one
      Features:
        - Combines file1.txt and file2.txt
        - Creates merge.txt with combined content
        - Preserves line breaks
      
      Usage: java -cp src FileMerge
      
      Output: File berhasil digabungkan ke data\merge.txt

   d) CSVCopier.java
      Purpose: Copies CSV file content to another file
      Features:
        - Copies students.csv to students_copy.csv
        - Preserves all data and formatting
        - Uses BufferedReader and BufferedWriter
      
      Usage: java -cp src CSVCopier
      
      Output: File data\students.csv berhasil disalin ke data\students_copy.csv

Compilation Instructions:
========================

From the project root directory:
cd src
javac *.java

Or compile all files at once:
javac src\*.java

Running the Programs:
====================

From the project root directory (c:\Users\MY THINKPAD\Documents\PBO FILE HANDLING\):

1. Read CSV file:
   java -cp src CSVReader

2. Write to CSV file (interactive):
   java -cp src CSVWriter

3. Merge text files:
   java -cp src FileMerge

4. Copy CSV file:
   java -cp src CSVCopier

Test Results:
=============

✓ CSVReader: Successfully reads students.csv and displays 4 rows
✓ FileMerge: Successfully merges file1.txt and file2.txt into merge.txt
✓ CSVCopier: Successfully copies students.csv to students_copy.csv
✓ CSVWriter: Ready for interactive user input

All Practical Tasks Completed:
===============================

a. ✓ Modifikasi CSVReader.java untuk menghasilkan jumlah baris dalam students.csv
   - Added line counter that displays total number of data rows (excluding header)
   - Displays: "Jumlah baris data dalam students.csv: 4"

b. ✓ Modifikasi CSVWriter.java untuk menambahkan input dari pengguna menggunakan Scanner
   - Implemented interactive Scanner-based input system
   - Users can add multiple student records until typing 'selesai'
   - Writes to new_students.csv

c. ✓ Buat program baru yang menyalin (copy) isi dari satu file CSV ke file CSV yang lain
   - Created CSVCopier.java
   - Copies students.csv to students_copy.csv
   - Preserves all data integrity


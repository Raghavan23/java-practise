import java.io.*;

public class fileCopy{
    public static void main(String[] args) {
        //step1:Write "JAVA TEXT FILE" into file1.txt
        try(FileWriter writer = new FileWriter("file1.txt")){
            writer.write("JAVA TEXT FILE");
            System.out.println("Content Written to file1.txt");
        } catch (IOException e){
            e.printStackTrace();
        }

        try(BufferedReader reader = new BufferedReader(new FileReader("file1.txt"));
        BufferedWriter writer = new BufferedWriter(new FileWriter("file2.txt"))){
            
            String line;

            while((line = reader.readLine()) != null ){
                writer.write(line.toLowerCase());
                writer.newLine();
            }
            System.out.println("Content copied to file2.txt in lowercase");
        } catch(IOException e){
            e.printStackTrace();
        }
    }
}
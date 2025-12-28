import java.io.*;

public class SequenceStream{
    public static void main(String[] args) {
        
        try {
            FileInputStream fis1 = new FileInputStream("file1.txt");
            FileInputStream fis2 = new FileInputStream("file2.txt");

            SequenceInputStream sis = new SequenceInputStream(fis1,fis2);
            FileOutputStream fos = new FileOutputStream("destination.txt");

            int data;
            boolean newlineAdded = false;
            while((data = sis.read()) != -1){
                fos.write(data);

                if (!newlineAdded && fis1.available() == 0) {
                    fos.write(System.lineSeparator().getBytes());
                    newlineAdded = true;
                }
            }

            sis.close();
            fos.close();
            fis1.close();
            fis2.close();

            System.out.println("Files successfully merged into destination.txt");
        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
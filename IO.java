
import java.io.FileInputStream;
import java.io.FileOutputStream;


public class IO {

    public static void main(String[] args) {
        
        try{
            FileInputStream fis = new FileInputStream("a.txt");
            FileOutputStream fos = new FileOutputStream("b.txt");
            int b;
            while ((b = fis.read()) != -1) {
                fos.write(b);
            }

            fis.close();
            fos.close();
        } catch(Exception e) {
            System.out.println(e.getMessage());
        }


    }
    
}

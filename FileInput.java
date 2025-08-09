import java.io.*;
import java.util.Scanner;
public class FileInput{
    public static void main(String args[])
    {
        File file=new File("sample.txt");
        try {
            Scanner sc=new Scanner(file);
            while(sc.hasNextLine()){
                String str=sc.nextLine();
                System.out.println(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
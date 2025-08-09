import java.io.*;
public class FileOutput{
    public static void main(String[] args){
        try {
            FileWriter fw=new FileWriter("Input.txt",false); 
            BufferedWriter bw=new BufferedWriter (fw);
            PrintWriter pw=new PrintWriter(bw);
            pw.println("Welcome to Java Programming");
            pw.println("Writing to File");
            pw.println("II CSE A");
            pw.close();
            bw.close();
            fw.close();

        } 
        catch (Exception e) {
            e.printStackTrace();
        }
    }
}
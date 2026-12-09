import java.io.*;
class input{
    public static void main(String args[]){
        try{
            FileInputStream f = new FileInputStream ("abc.txt");
            int i;
            while((i=f.read())!=-1){
                System.out.print((char)i);
            }
            f.close();
        }catch (IOException e){
            System.out.println("IOException occured:" + e.getMessage());
        }
    }
}


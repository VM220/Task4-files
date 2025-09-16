import java.io.*;
public class Main{
    public static void main(String[] args) {
        String inputFile="products.csv";
        String outputFile="filtered_products.csv";
        try(
                BufferedReader br=new BufferedReader(new FileReader(inputFile));
                FileWriter fw=new FileWriter(outputFile)
                ){
               String line;
               while((line=br.readLine())!=null){
                   String[] str=line.split(",");
                   String name=str[0];
                   double price=Double.parseDouble(str[1]);
                   if(price>1000){
                       fw.write(name+","+price+"\n");
                   }
               }
            System.out.println("Filtered products successfully. Check "+outputFile);
        }catch (IOException e){
            e.printStackTrace();
        }
    }
}
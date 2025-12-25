package sharma;

import java.util.*;

 public class EOF{
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       String name = " ";
       int count = 1;
       while (!(name.contains("end-of-file"))){
           name =  in.nextLine();
           System.out.println(count +" "+ name );
           count++;
       }


    }
}
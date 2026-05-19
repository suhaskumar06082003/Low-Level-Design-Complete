
import java.util.*;

public class Practice{
     

      static void  sumarray(ArrayList<Integer>list){
          int  sum =0;

          for(int i=0;i<list.size();i++){
              
               sum+=list.get(i);

          }

         System.out.println("sum of array = " + sum);


       }





   public static void main(String []args){

         ArrayList<Integer>list=new ArrayList<Integer>();
         list.add(1);
         list.add(2);
         list.add(3);
         list.add(4);

         for(int i=0;i<list.size();i++){
           System.out.print(list.get(i) + "\n");

         }
     
        Practice p=new Practice();
        p.sumarray(list);
         

   }


}


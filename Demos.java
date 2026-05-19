import java.util.*;

public class  Demos{
    public static void main(String[]args){
       ArrayList<Integer>list=new ArrayList<>();
   
        Scanner sc=new Scanner(System.in);
        
        int n=sc.nextInt();

       for(int i=0;i<n;i++){
         list.add(sc.nextInt());
       }


    
       int sum=0;

       for(int i=0;i<list.size();i++){
             sum+=list.get(i);
          }
     
     System.out.println(sum);

    }
}
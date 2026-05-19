import java.util.*;


interface Notification{
    void send(String message);
}


class Emailnorification implements Notification{
  public  void  send(String message){
        System.out.print("email sends"+message + "\n");
    }
}




class SMSnorification implements Notification{
  public  void  send(String message){
        System.out.print("sms sends"+message + "\n");
    }
}


abstract class NotificationFactory{

    abstract Notification createNotification();

}



class EmailFactory extends NotificationFactory{
    
     Notification createNotification(){

        return new Emailnorification();

    }
}



class SMSFactory extends NotificationFactory{
    
     Notification createNotification(){

        return new SMSnorification();

    }
}


//client code 
public class Factory{
    public static void main(String [] args){

        NotificationFactory fatory=new EmailFactory();
        Notification  noti=fatory.createNotification();

        noti.send("heyy   have you recieved  offer letter and details attached ");
         System.out.println();  

        NotificationFactory fac=new SMSFactory();
        Notification notifies=fac.createNotification();
        notifies.send("hey i sent to text message pklease check messgae");

    }
}
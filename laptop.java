class a extends Thread{
    public void run()
    {
       for(int i=1;i<=100;i++)
    {
    System.out.println("jump in");
           try {
               Thread.sleep(10);
           } catch (InterruptedException ex) {
           }
}
    }
}

class b extends Thread 
{
    public void run()
    {
      for(int i=1;i<=100;i++)
    {
    System.out.println("jump out");
          try {
              Thread.sleep(10);
          } catch (InterruptedException ex) {
          }
}
    }
}

public class laptop {  
    public static void main(String[] args)  {
         a obj1 = new a();
         b obj2 = new b();
        obj1.start();
        //obj.setpriority(Treads.MAX_PRIORITY)
        try {
            Thread.sleep(2);
        } catch (InterruptedException ex) {
        }
        obj2.start();
        }
    }

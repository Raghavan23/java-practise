class myException extends Exception
{
    public myException(String str){
        super(str);
    }
}

class A extends Thread
{
    public void run()
    {
        for (int i = 0; i < 50; i++) {
            System.out.println("Hi");
            try { Thread.sleep(10); }
            catch (Exception e) { e.getStackTrace(); } 
        }
    }
}

class B extends Thread
{
    public void run()
    {
        for (int i = 0; i < 50; i++) {
            System.out.println("Hello");
            try { Thread.sleep(10); }
            catch (Exception e) { e.getStackTrace(); } 
        }
    }
}

class Counter
{
    int count = 0;
    public synchronized void increment(){
        count++;
    }
}

class exceptions
{
    public static void main(String[] args) throws InterruptedException {
        // try{
        //     int result = 10/2;
        //     int[] num = {1,2,3};
        //     System.out.println(num[5]);
        //     System.out.println("Result : "+result);
        // } catch(ArithmeticException e){
        //     System.out.println("Caught an error :"+e.getMessage());
        // } catch(ArrayIndexOutOfBoundsException e){
        //     System.out.println("Caught an error : "+e.getMessage());
        // }

        // int age = 15;
        // try{
        //     if (age<18) {
        //         throw new myException("You must be 18 years older!");
        //         }
        //     } catch(myException e){
        //         System.out.println("Caught an exception "+e.getMessage());
        //     }



        //Multi-Threading

        // A obj1 = new A();
        // B obj2 = new B();

        // obj1.start();
        // obj2.start();


        //Runnable vs Thread

        // Runnable obj1 = () ->
        // {
        //     for (int i = 0; i <= 5; i++) {
        //         System.out.println("Hi");
        //         try {Thread.sleep(10);} catch(Exception e){e.getStackTrace();}
        //     }
        // };

        // Runnable obj2 = () ->
        // {
        //     for (int i = 0; i <= 5; i++) {
        //         System.out.println("Hello");
        //         try {Thread.sleep(10);} catch(Exception e){e.getStackTrace();}
        //     }
        // };

        // Thread t1 = new Thread(obj1);
        // Thread t2 = new Thread(obj2);

        // t1.start();
        // t2.start();



        //Race condition & using synchronized

        Counter c = new Counter();

        Runnable obj1 = () ->
        {
            for (int i = 0; i < 10_000; i++) {
                c.increment();
            }
        };

        Runnable obj2 = () ->
        {
            for (int i = 0; i < 10_000; i++) {
               c.increment();
            }
        };

        Thread t1 = new Thread(obj1);
        Thread t2 = new Thread(obj2);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println(c.count);
    }
}

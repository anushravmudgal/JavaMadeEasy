public class TwoThreadsExplained {


        public static void main(String[] args) {

            //Thread is like a worker -- Suppose a cook
            //Runnable is the Task or work that a thread will perform  -- suppose instruction to make chilly potato

            //

            odd od = new odd(); //Here you are creating a NEW odd class object (which extends i.e inherits Thread class)
            //using new keyword (So this object is a thread and knows what to do because we told it so by
            // by writing its logic in the run() method)
            od.start();    // .start() is a method / behaviour of thread class which Causes this thread to begin execution;
            //  the Java Virtual Machine calls the run method of this thread.



            T2 ev = new T2(); //creating T2 class object (which implements the runnable interface)
            // which provided us the run() method, which in turn will be used
            // to tell a thread object what to do.
            Thread thread = new Thread(ev);  // creating a thread object but as this does not know what to do
            // we are giving it the instruction

            thread.start();  //starting this thread now


            //   try {
            //  Thread.sleep(10000);      Method of  thread class that causes
            //currently executing thread to sleep (temporarily cease execution)
            // for the specified number of milliseconds
            //   } catch (Exception e) {
            //    // TODO: handle exception
            //   }



            System.out.println("In main....");


        }

    }
    /* */
    class even implements Runnable{
/*
    - First method to create a thread -- it is by implementing runnable interface
    - Most prefferd way to create a thread using runnable interface

    - an Interface only provides definition i.e. data type of method, method name and its parameters,
      you have to provide its implementation i.e the actual logic, in the class where you IMPLEMENT
      that interface

    - Runnable interface have run() method defined, T2 thread class implements it.

    - So basically the run() method of Runnable interface is where you provide the instructions to
      create chilly potato ( or the logic to print T2 or odd numbers)

*/

        @Override //Not necessary

        public void run() {
            //Here you will write your instructions

            System.out.println("printing T2 numbers");
            for (int i =1; i<=5; i++){
                if(i%2==0){
                    System.out.println(i);
                }
            }

        }



    }
    class odd extends Thread{

    /*
    - Second method to create a thread -- it is by extending Thread Class

    - We know that Thread class also implements the Runnable method.
    - So we inherit it along with other methods and states (variables) of Thread class
    - Thread is just a worker, so we'll provide the instructions (logic) again in the run() method.

*/

        @Override
        public void run() {
            System.out.println("printing odd numbers");
            for (int i =1; i<=5; i++){
                if(i%2==0){
                    continue;
                }
                System.out.println(i);
            }

        }



    }




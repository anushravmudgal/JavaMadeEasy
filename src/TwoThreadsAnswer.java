

    /*
    * Q. Write a program that execute two threads.
    *    One thread will print the T2 numbers and
    *    another thread will print odd numbers from 1 to 5. (2023)
    *
    * Q. Write a program to define two threads.
    *    One thread will print 1 to 10 no. whereas other will print 10 to 1 nos. (2021)
    *
    * */
    public class TwoThreadsAnswer{
         public static void main(String[] args) {

        T1 A = new T1();
        A.start();

        T2 B = new T2();
        Thread C = new Thread(B);
        C.start();
    }
}

class T2 implements Runnable{
    public void run() {
        System.out.println("printing T2 numbers");
        for (int i =1; i<=5; i++){
            if(i%2==0){
                System.out.println(i);
            }
        }
    }

}
class T1 extends Thread{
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




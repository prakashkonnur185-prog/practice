 class Mythread extends thread {
    public void run(){
        System.out.println("This is a thread");

    }
    public void start(){
        System.out.println("This is start thread");
    }
    public class thread {
        public static void main(String[] args) {
            thread mythread = new thread();
            mythread.start();
            System.out.println("this is main thread");
        }
    }
    
}

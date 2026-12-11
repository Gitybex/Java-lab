// java program to creata thread ans show the state of the thread


class MyThread extends Thread {
    public void run() {
        System.out.println("Thread is running");
    }
}

class MThread{
    public static void main(String args[]) {
        MyThread t1 = new MyThread();
        System.out.println("Thread state after creating thread: " + t1.getState());
        t1.start();
        System.out.println("Thread state after calling start() method: " + t1.getState());
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread state after calling sleep() method: " + t1.getState());
        try {
            t1.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Thread state after calling join() method: " + t1.getState());
    }

}
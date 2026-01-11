class EveningGreeting extends Thread {

        public void run() {
        System.out.println("Good evening! Have a pleasant night.");
        }
}
public class EveningGreetingThread {
    public static void main(String[] args) {
                EveningGreeting greetingThread = new EveningGreeting();
       greetingThread.start();
       }
}
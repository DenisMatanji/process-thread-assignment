public class CountdownProcess {
    public static void main(String[] args) {
   for (int i =8; i >= 1; i--) {
            System.out.println(i);
  try {
   Thread.sleep(3000);
      } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println("Countdown complete!");
    }
}
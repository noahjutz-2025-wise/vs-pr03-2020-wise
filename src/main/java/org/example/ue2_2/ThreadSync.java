package org.example.ue2_2;

public class ThreadSync {
  static void main() {
    final var t1 =
        new Thread(
            () -> {
              try {
                Thread.sleep(1000);
              } catch (InterruptedException _) {
              }
              System.out.println("Waited 1s");
            });
    final var t2 =
        new Thread(
            () -> {
              try {
                Thread.sleep(2000);
              } catch (InterruptedException _) {
              }
              System.out.println("Waited 2s");
            });

    t1.start();
    t2.start();

    try {
      t1.join();
      t2.join();
    } catch (InterruptedException _) {
    }

    System.out.println("Both threads done");
  }
}

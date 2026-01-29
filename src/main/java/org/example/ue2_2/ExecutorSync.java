package org.example.ue2_2;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ExecutorSync {
  static void main() {
    try (final var e = Executors.newFixedThreadPool(8); ) {
      final var h1 =
          e.submit(
              () -> {
                try {
                  Thread.sleep(1000);
                } catch (InterruptedException _) {
                }
                System.out.println("Waited 1s");
              });

      final var h2 =
          e.submit(
              () -> {
                try {
                  Thread.sleep(2000);
                } catch (InterruptedException _) {
                }
                System.out.println("Waited 2s");
              });

      e.shutdown();
      var _ = e.awaitTermination(1, TimeUnit.MINUTES);

      System.out.println("Executor terminated");
    } catch (InterruptedException e) {
        throw new RuntimeException(e);
    }
  }
}

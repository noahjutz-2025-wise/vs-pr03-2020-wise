package org.example.ue2_2;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class ExecutorFutureSync {
  static void main() {
    try (final var e = Executors.newFixedThreadPool(10)) {
      var h1 =
          e.submit(
              () -> {
                try {
                  Thread.sleep(1000);
                } catch (InterruptedException _) {
                }
                System.out.println("Waited 1s");
              });
      var h2 =
          e.submit(
              () -> {
                try {
                  Thread.sleep(2000);
                } catch (InterruptedException _) {
                }
                System.out.println("Waited 2s");
              });

      var h1Res = h1.get();
      var h2Res = h2.get();
      System.out.println("Both done");
    } catch (ExecutionException | InterruptedException _) {
    }
  }
}

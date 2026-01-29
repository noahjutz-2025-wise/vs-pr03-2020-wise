package org.example.ue2_3_1;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

public class Marshaller {
  private record Testergebnis(String patient, String datum, String dnaSequenz) {}

  static void main() {
    final var mockTestergebnis = new Testergebnis("Noah", "21.01.2026", "ABXBBXAABX");
    System.out.println(mockTestergebnis);

    final var marshalled = marshall(mockTestergebnis);
    System.out.println(marshalled);
  }

  private static String marshall(Testergebnis t) {
    final var buffer =
        ByteBuffer.allocate(
            3 * Integer.BYTES + t.datum.length() + t.dnaSequenz.length() + t.patient.length());
    buffer.putInt(t.datum.length());
    buffer.put(t.datum.getBytes(StandardCharsets.UTF_8));
    buffer.putInt(t.dnaSequenz.length());
    buffer.put(t.dnaSequenz.getBytes(StandardCharsets.UTF_8));
    buffer.putInt(t.patient.length());
    buffer.put(t.patient.getBytes(StandardCharsets.UTF_8));
    return new String(buffer.array(), StandardCharsets.UTF_8);
  }
}

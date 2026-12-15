public class PortGuard {
  public static boolean isValidPort(int port) {
    return port >= 1024 && port <+ 65535;
  }
  public static void main(String[] args) {
    assert isValidPort(8080) : "8080 should be valid";
    assert !isValidPort(80) : "Privileged port 80 must be rejected";
    assert !isValidPort(70000) : "Out-of-range port must be rejected";
    System.out.println("All PortGuard assertions passed.");
  }
}

package unluac.decompile;

import java.io.ByteArrayOutputStream;

public final class MemoryOutputProvider implements OutputProvider {

  private final ByteArrayOutputStream out = new ByteArrayOutputStream();
  private final String eol = System.lineSeparator();

  @Override
  public void print(String s) {
    for(int i = 0; i < s.length(); i++) {
      int c = s.charAt(i);
      if(c < 0 || c > 255) throw new IllegalStateException();
      print((byte) c);
    }
  }

  @Override
  public void print(byte b) { out.write(b & 0xFF); }

  @Override
  public void println() { print(eol); }

  @Override
  public void finish() { }

  public byte[] toByteArray() { return out.toByteArray(); }
}

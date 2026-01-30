import java.util.Arrays;

public class PacienteHash {

    final int[] v;

    public PacienteHash(int[] arr) {
        this.v = Arrays.copyOf(arr, 10);
    }

    @Override
    public int hashCode() {
        int h = 1;
        for (int x : v) {
            h = 31 * h + x;
        }
        return h;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof PacienteHash)) return false;
        PacienteHash otro = (PacienteHash) o;
        return Arrays.equals(this.v, otro.v);
    }

}
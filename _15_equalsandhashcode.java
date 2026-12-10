import java.util.Objects;

public class _15_equalsandhashcode {
    int id;
    String name;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        _15_equalsandhashcode that = (_15_equalsandhashcode) o;
        return id == that.id && Objects.equals(name, that.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    @Override
    public String toString() {
        return "_15_equalsandhashcode{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}

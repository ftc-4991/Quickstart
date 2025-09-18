package org.firstinspires.ftc.util.resugar;
import java.util.Arrays;
import java.util.Objects;

public abstract class Record {
    private final Object[] values;

    protected Record(Object... values) {
        this.values = values;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Record that = (Record) o;
        return Arrays.equals(values, that.values);
    }

    @Override
    public int hashCode() {
        return Arrays.hashCode(values);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + Arrays.toString(values);
    }
}

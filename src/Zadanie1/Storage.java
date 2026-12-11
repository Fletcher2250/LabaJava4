package Zadanie1;

public class Storage<T> {
    private final T value;

    public Storage(T value) {
        this.value = value;
    }

    public T getOrDefault(T alternative) {
        if (value == null) {
            return alternative;
        }

        return value;
    }

    @Override
    public String toString() {
        return "Хранилище содержит: " + value;
    }
}

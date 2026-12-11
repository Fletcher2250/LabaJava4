package Zadanie1;

public class Box<T> {
    private T item;

    public Box() {
        this.item = null;
    }

    public Box(T item) {
        this.item = item;
    }

    public boolean isEmpty() {
        return item == null;
    }

    public void put(T item) {
        if (!isEmpty()) {
            throw new IllegalStateException(
                    "Коробка уже заполнена!"
            );
        }

        this.item = item;
    }

    public T get() {
        if (isEmpty()) {
            throw new IllegalStateException(
                    "Коробка пуста!"
            );
        }

        T result = item;

        item = null;

        return result;
    }

    @Override
    public String toString() {
        if (isEmpty()) {
            return "Коробка пуста";
        }

        return "Коробка содержит: " + item;
    }
}

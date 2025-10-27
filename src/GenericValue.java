public class GenericValue<T> {
    private final T value;

    public GenericValue(T value) {
        this.value = value;
    }

    public void printValue() {
        if (value instanceof String s) {
            System.out.println("String değer: " + s);
        } else if (value instanceof Integer i) {
            System.out.println("Integer değer: " + i);
        } else {
            System.out.println("Genel değer: " + value);
        }
    }
}
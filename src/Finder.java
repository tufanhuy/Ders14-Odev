import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

public class Finder {


    public static <T> Object findFirstMatch(List<T> list, Predicate<T> predicate) {
        Optional<T> result = list.stream()
                .filter(predicate)
                .findFirst();

        return result.isPresent() ? result.get() : -1;
    }
}
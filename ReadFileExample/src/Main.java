import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<String> lines;
        try {
            lines = Files.readAllLines(Paths.get("war_and_peace.txt"));
        } catch (IOException e) {
            System.err.println("Не удалось прочитать файл: " + e.getMessage());
            return;
        }

        Map<Character, Long> freqMap = new HashMap<>();
        List<Character> previousOrder = new ArrayList<>();
        int processed = 0;

        for (String line : lines) {
            for (int i = 0; i < line.length(); i++) {
                char c = line.charAt(i);
                freqMap.put(c, freqMap.getOrDefault(c, 0L) + 1);
                processed++;

                List<Character> currentOrder = freqMap.entrySet().stream()
                        .sorted(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())
                                .thenComparing(Map.Entry.comparingByKey()))
                        .limit(10)
                        .map(Map.Entry::getKey)
                        .collect(Collectors.toList());

                if (!currentOrder.equals(previousOrder)) {
                    String top10 = freqMap.entrySet().stream()
                            .sorted(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())
                                    .thenComparing(Map.Entry.comparingByKey()))
                            .limit(10)
                            .map(e -> e.getKey() + ":" + e.getValue())
                            .collect(Collectors.joining(", ", "[", "]"));
                    System.out.println("=== Топ-10 изменился! === \n \n" + top10 + "\n");

                    previousOrder = currentOrder;
                }
            }
        }

        System.out.println("\nФинальный топ-10:\n");
        String finalTop = freqMap.entrySet().stream()
                .sorted(Map.Entry.<Character, Long>comparingByValue(Comparator.reverseOrder())
                        .thenComparing(Map.Entry.comparingByKey()))
                .limit(10)
                .map(e -> e.getKey() + ":" + e.getValue())
                .collect(Collectors.joining(", ", "[", "]"));
        System.out.println(finalTop);
        System.out.println("Обработано символов: " + processed);
    }
}
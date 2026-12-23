import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class TextComp_10 {

    // 1. Сжатие файла с удалением дубликатов
    public static void compressFile(Path sourcePath, Path compressedPath) throws IOException {
        List<String> lines = Files.readAllLines(sourcePath, StandardCharsets.UTF_8);

        // Сохраняем порядок уникальных строк и список индексов, где каждая строка встречалась
        Map<String, List<Integer>> uniqueLinesMap = new LinkedHashMap<>();
        for (int i = 0; i < lines.size(); i++) {
            uniqueLinesMap.computeIfAbsent(lines.get(i), k -> new ArrayList<>()).add(i);
        }

        int removedDuplicates = lines.size() - uniqueLinesMap.size();

        List<String> output = new ArrayList<>();
        output.add("REMOVED_DUPLICATES:" + removedDuplicates);
        output.add("TOTAL_LINES:" + lines.size());

        for (Map.Entry<String, List<Integer>> entry : uniqueLinesMap.entrySet()) {
            String indices = String.join(",", entry.getValue().stream().map(String::valueOf).toList());
            output.add(indices + "|" + entry.getKey());
        }

        Files.write(compressedPath, output, StandardCharsets.UTF_8);
        System.out.println("Сжатие завершено. Удалено дублирующихся строк: " + removedDuplicates);
    }

    // 2. Восстановление полной версии из сжатой
    public static void decompressFile(Path compressedPath, Path restoredPath) throws IOException {
        List<String> compressedLines = Files.readAllLines(compressedPath, StandardCharsets.UTF_8);
        if (compressedLines.size() < 2) {
            throw new IOException("Некорректный формат сжатого файла.");
        }

        int totalLines = Integer.parseInt(compressedLines.get(1).split(":")[1]);
        String[] restoredArray = new String[totalLines];

        for (int i = 2; i < compressedLines.size(); i++) {
            String record = compressedLines.get(i);
            int separatorIndex = record.indexOf('|');
            String[] indices = record.substring(0, separatorIndex).split(",");
            String content = record.substring(separatorIndex + 1);

            for (String idxStr : indices) {
                restoredArray[Integer.parseInt(idxStr)] = content;
            }
        }

        Files.write(restoredPath, Arrays.asList(restoredArray), StandardCharsets.UTF_8);
        System.out.println("Файл успешно восстановлен в: " + restoredPath);
    }

    public static void main(String[] args) throws IOException {
        Path source = Path.of("source.txt");
        Path compressed = Path.of("compressed.txt");
        Path restored = Path.of("restored.txt");

        // Создаём тестовый файл с дубликатами
        Files.write(source, List.of(
                "Первая строка",
                "Повторяющаяся строка",
                "Вторая строка",
                "Повторяющаяся строка",
                "Третья строка",
                "Первая строка"
        ), StandardCharsets.UTF_8);

        compressFile(source, compressed);
        decompressFile(compressed, restored);
    }
}
package org.example.shift.uxl.processor;



import org.example.shift.uxl.cli.CommandLineArgs;
import org.example.shift.uxl.model.DataType;
import org.example.shift.uxl.model.Statistics;
import org.example.shift.uxl.util.FileUtils;
import org.example.shift.uxl.util.NumberParser;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FileProcessor {

    private final CommandLineArgs args;
    private final Map<DataType, Statistics> statistics = new HashMap<>();
    private final Map<DataType, Boolean> isFirstWrite = new HashMap<>();

    public FileProcessor(CommandLineArgs args) {
        this.args = args;
        for (DataType type : DataType.values()) {
            statistics.put(type, new Statistics(type));
            isFirstWrite.put(type, true);
        }
    }

    public void process() {
        for (String fileName : args.getInputFiles()) {
            processFile(fileName);
        }
        printStatistics();
    }

    private void processFile(String fileName) {
        Path path = Path.of(fileName);
        if (!Files.exists(path)) {
            System.err.println("Ошибка: Файл не найден: " + fileName);
            return;
        }

        try {
            List<String> lines = Files.readAllLines(path);
            System.out.println("Обработка файла: " + fileName + " (" + lines.size() + " строк)");
            for (String line : lines) {
                String trimmed = line.trim();
                if (trimmed.isEmpty()) continue;
                classifyAndSave(trimmed);
            }
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла " + fileName + ": " + e.getMessage());
        }
    }

    private void classifyAndSave(String value) {
        DataType type = determineType(value);
        statistics.get(type).addValue(value);

        Path outputPath = args.getOutputFilePath(type);

        // Создаём папку, если её нет
        try {
            Files.createDirectories(outputPath.getParent());
        } catch (IOException e) {
            System.err.println("Не удалось создать папку: " + e.getMessage());
        }

        try {
            boolean append = !isFirstWrite.get(type) || args.isAppendMode();

            // ←←← Вот здесь ошибка была
            FileUtils.writeLine(outputPath, value, append);   // ← Правильный вызов

            isFirstWrite.put(type, false);
        } catch (IOException e) {
            System.err.println("Ошибка записи в файл " + outputPath + ": " + e.getMessage());
        }
    }

    private DataType determineType(String value) {
        if (NumberParser.isInteger(value)) return DataType.INTEGER;
        if (NumberParser.isFloat(value)) return DataType.FLOAT;
        return DataType.STRING;
    }

    private void printStatistics() {
        System.out.println("\n=== Статистика ===");
        boolean full = args.isFullStats();
        for (DataType type : DataType.values()) {
            Statistics s = statistics.get(type);
            if (s.getCount() > 0) {
                s.print(full);
            }
        }
    }
}

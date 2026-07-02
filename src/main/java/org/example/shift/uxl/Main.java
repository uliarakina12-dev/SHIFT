package org.example.shift.uxl;

import org.example.shift.uxl.cli.CommandLineArgs;
import org.example.shift.uxl.processor.FileProcessor;




public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            return;
        }

        try {
            CommandLineArgs cmdArgs = parseArguments(args);
            if (cmdArgs.getInputFiles().isEmpty()) {
                System.err.println("Ошибка: Не указаны входные файлы.");
                return;
            }

            FileProcessor processor = new FileProcessor(cmdArgs);
            processor.process();

        } catch (Exception e) {
            System.err.println("Критическая ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static CommandLineArgs parseArguments(String[] args) {
        CommandLineArgs cmd = new CommandLineArgs();
        int i = 0;

        while (i < args.length) {
            String arg = args[i];

            switch (arg) {
                case "-o" -> {
                    cmd.setOutputPath(args[++i]);
                }
                case "-p" -> {
                    cmd.setPrefix(args[++i]);
                }
                case "-a" -> cmd.setAppendMode(true);
                case "-s" -> cmd.setShortStats(true);
                case "-f" -> cmd.setFullStats(true);
                default -> {
                    if (!arg.startsWith("-")) {
                        cmd.addInputFile(arg);
                    } else {
                        System.err.println("Неизвестная опция: " + arg);
                    }
                }
            }
            i++;
        }
        return cmd;
    }

    private static void printUsage() {
        System.out.println("""
            Использование:
            java -jar uxl-filter.jar [options] file1.txt [file2.txt ...]
            
            Опции:
              -o <path>     Путь для выходных файлов
              -p <prefix>   Префикс имен файлов
              -a            Режим добавления (append)
              -s            Краткая статистика
              -f            Полная статистика
            """);
    }
}


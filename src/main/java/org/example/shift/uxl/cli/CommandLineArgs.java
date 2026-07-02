package org.example.shift.uxl.cli;

import org.example.shift.uxl.model.DataType;

import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CommandLineArgs {
    private final List<String> inputFiles = new ArrayList<>();
    private String outputPath = ".";
    private String prefix = "";
    private boolean appendMode = false;
    private boolean fullStats = false;
    private boolean shortStats = false;

    public void addInputFile(String file) {
        inputFiles.add(file);
    }

    // Getters and Setters
    public List<String> getInputFiles() { return inputFiles; }
    public String getOutputPath() { return outputPath; }
    public void setOutputPath(String outputPath) { this.outputPath = outputPath; }
    public String getPrefix() { return prefix; }
    public void setPrefix(String prefix) { this.prefix = prefix; }
    public boolean isAppendMode() { return appendMode; }
    public void setAppendMode(boolean appendMode) { this.appendMode = appendMode; }
    public boolean isFullStats() { return fullStats; }
    public void setFullStats(boolean fullStats) { this.fullStats = fullStats; }
    public boolean isShortStats() { return shortStats; }
    public void setShortStats(boolean shortStats) { this.shortStats = shortStats; }

    public Path getOutputFilePath(DataType type) {
        String filename = switch (type) {
            case INTEGER -> "integers.txt";
            case FLOAT -> "floats.txt";
            case STRING -> "strings.txt";
        };
        return Path.of(outputPath, prefix + filename);
    }

}

package homeworks.fileanalyzer;

import java.io.*;

public class FileAnalyzer {
    public String readFile(String path) throws IOException {
        String text = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            boolean first = true;
            while ((line = bufferedReader.readLine()) != null) {
                if (!first) {
                    text += "\n";
                }
                text += line;
                first = false;
            }
        }
        return text;
    }

    public int countWords(String path) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line = "";
            while ((line = bufferedReader.readLine()) != null) {
                String[] words = line.split(" ");
                for (int i = 0; i < words.length; i++) {
                    String cleaned = words[i].replace(".", "")
                            .replace(",", "")
                            .replace("!", "")
                            .replace("?", "");
                    if (!cleaned.isEmpty()) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public int countCharacters(String path) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int symbol;
            while ((symbol = bufferedReader.read()) != -1) {
                count++;
            }
        }
        return count;
    }

    public int countLines(String path) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                count++;
            }
        }
        return count;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String currentLine;
            while ((currentLine = bufferedReader.readLine()) != null) {
                String[] words = currentLine.split(" ");
                for (int i = 0; i < words.length; i++) {
                    String cleaned = words[i].replace(".", "")
                            .replace(",", "")
                            .replace("!", "")
                            .replace("?", "");
                    if (!cleaned.isEmpty() && cleaned.equalsIgnoreCase(word)) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public String findLongestWord(String path) throws IOException {
        String longest = "";
        String line;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while ((line = bufferedReader.readLine()) != null) {
                String[] wordsInCurrentLine = line.split(" ");
                for (int i = 0; i < wordsInCurrentLine.length; i++) {
                    String cleaned = wordsInCurrentLine[i].replace(".", "")
                            .replace(",", "")
                            .replace("!", "")
                            .replace("?", "");
                    if (cleaned.length() > cleaned.length()) {
                        longest = cleaned;
                    }
                }
            }
        }
        return longest;
    }

    public int countCharacter(String path, char c) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                for (int i = 0; i < line.length(); i++) {
                    if (line.charAt(i) == c) {
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public String findLongestLine(String path) throws IOException {
        String longest = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (line.length() > longest.length()) {
                    longest = line;
                }
            }
        }
        return longest;
    }

    public int countSentences(String path) throws IOException {
        int count = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int symbol;
            while ((symbol = bufferedReader.read()) != -1) {
                if (symbol == '.' || symbol == '!' || symbol == '?') {
                    count++;
                }
            }
        }
        return count;
    }

    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        String text = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                text += line.replaceAll(oldWord, newWord) + System.lineSeparator();
            }
        }
        return text;
    }

    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        File file = new File(outputPath);
        if (!file.exists()) {
            file.createNewFile();
        }

        int countWords = countWords(path);
        int countCharacters = countCharacters(path);
        int countLines = countLines(path);
        String longestWord = findLongestWord(path);
        String longestLine = findLongestLine(path);

        String ls = System.lineSeparator();
        String report = "File Analysis Report" + ls + ls
                + "Count words: " + countWords + ls
                + "Count characters: " + countCharacters + ls
                + "Count lines: " + countLines + ls
                + "Longest word: " + longestWord + ls
                + "Longest line: " + longestLine + ls;

        try (BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(file))) {
            bufferedWriter.write(report);
        }
    }
}

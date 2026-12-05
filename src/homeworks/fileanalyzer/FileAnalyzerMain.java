package homeworks.fileanalyzer;

import java.io.IOException;

public class FileAnalyzerMain {
    public static void main(String[] args) {
        FileAnalyzer fileAnalyzer = new FileAnalyzer();
        String path = "C:\\Users\\User\\IdeaProjects\\JavaCore\\src\\homeworks\\fileanalyzer\\sample.txt";

        try {
            System.out.println(fileAnalyzer.readFile(path));
            System.out.println();

            System.out.println("Total words: " + fileAnalyzer.countWords(path));

            System.out.println("Total characters: " + fileAnalyzer.countCharacters(path));

            System.out.println("Total lines: " + fileAnalyzer.countLines(path));

            String word = "Java";
            System.out.println("Word " + word + " occurrences: " + fileAnalyzer.countWordOccurrences(path, word));

            System.out.println("Longest word: " + fileAnalyzer.findLongestWord(path));

            char ch = 'a';
            System.out.println("Character " + "\'" + ch + "\'" + "count: " + fileAnalyzer.countCharacter(path, ch));

            System.out.println("Longest line: " + fileAnalyzer.findLongestLine(path));

            System.out.println("Sentences count: " + fileAnalyzer.countSentences(path));

            System.out.println();
            String oldWord = "Java";
            String newWord = "JavaScript";
            System.out.println(fileAnalyzer.replaceWord(path, oldWord, newWord));

            System.out.println("File report create.");
            fileAnalyzer.writeAnalysisToFile(path, "C:\\Users\\User\\IdeaProjects\\JavaCore\\src\\homeworks\\fileanalyzer\\report.txt");
        } catch (IOException e) {
            System.out.println("IO Exception. Please try again.");
        }
    }
}

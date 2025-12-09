package sprint;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class WordLengthAnalyzer {
    public Map<Integer, Integer> analyzeWordLengths(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(
                        String::length, // group words by length
                        Collectors.collectingAndThen(Collectors.counting(), Long::intValue)));// counts items in groups,
        // Long converts to Int
        // return: key = word length, value = how many words with that length
        // need lähevad otse mapi väärtusteks
    }
}

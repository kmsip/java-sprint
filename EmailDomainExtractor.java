package sprint;

import java.util.List;

public class EmailDomainExtractor {
    public List<String> extractDomains(List<String> emails) {
        return emails.stream()
                .filter(element -> element.contains("@"))
                .filter(element -> element.indexOf("@") == element.lastIndexOf("@")) // peavad olema sama indexiga, siis
                                                                                     // on neid 1
                .filter(element -> element.indexOf("@") > 0) // midagi on ka enne @ ehk @ pole esimene sümbol listis
                .filter(element -> element.indexOf("@") < element.length() - 1) // midagi peale @ ehk pole viimane
                                                                                // sümbol listis
                .map(element -> element.substring(element.indexOf("@") + 1)) // võtab ainult domaini (mis on peale @-i)

                .map(String::toLowerCase) // Extract and lowercase the domain from each valid, unique email.
                .distinct() // Remove any duplicate domains.
                .toList();
    }

}
// Filter out invalid email addresses. An email is considered // valid if it //
// contains exactly one @ symbol, has something before the @ and // has a //
// domain following it.
// If no valid email addresses remain after filtering, return an empty list.

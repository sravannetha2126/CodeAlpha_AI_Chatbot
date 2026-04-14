import java.util.*;

public class ChatBotLogic {
    
    // An Intent holds the training data: a tag, training questions, and responses
    class Intent {
        String tag;
        List<String> patterns; // The training questions
        List<String> responses; // The answers we can give

        public Intent(String tag, List<String> patterns, List<String> responses) {
            this.tag = tag;
            this.patterns = patterns;
            this.responses = responses;
        }
    }

    // Our machine learning training dataset
    List<Intent> intentsList = new ArrayList<>();
    
    // Stop words to remove during NLP tokenization
    List<String> stopWords = Arrays.asList("a", "an", "the", "is", "are", "do", "does", "to", "of", "and");

    public ChatBotLogic() {
        trainModel();
    }

    // This method sets up our training data
    private void trainModel() {
        System.out.println("Training bot...");
        
        intentsList.add(new Intent(
            "greeting",
            Arrays.asList("hello", "hi", "hey there", "good morning", "good evening", "howdy", "yo"),
            Arrays.asList("Hello there! How can I assist you?", "Hi! What's on your mind?", "Greetings!")
        ));

        intentsList.add(new Intent(
            "well_being",
            Arrays.asList("how are you", "how are you doing", "what is up", "how is it going", "how do you do"),
            Arrays.asList("I'm doing well, thanks for asking!", "Functioning at 100% capacity.", "I'm great! You?")
        ));

        intentsList.add(new Intent(
            "identity",
            Arrays.asList("who are you", "what is your name", "what are you called", "tell me your name"),
            Arrays.asList("I'm an AI chatbot built in Java.", "I go by ChatBot.", "I am your friendly neighborhood Java AI.")
        ));

        intentsList.add(new Intent(
            "creator",
            Arrays.asList("who made you", "who created you", "who programmed you", "who is your developer"),
            Arrays.asList("I was programmed to demonstrate Machine Learning and NLP concepts in Java.")
        ));

        intentsList.add(new Intent(
            "capabilities",
            Arrays.asList("what can you do", "help me", "what are your features", "how can you help me"),
            Arrays.asList("I use machine learning algorithms like Jaccard Similarity to understand text and answer questions!")
        ));

        intentsList.add(new Intent(
            "farewell",
            Arrays.asList("bye", "goodbye", "see you later", "catch you later", "exit", "quit"),
            Arrays.asList("Goodbye! Have a great day.", "See you next time!")
        ));

        intentsList.add(new Intent(
            "weather",
            Arrays.asList("what is the weather like", "is it raining", "hot or cold outside", "weather forecast"),
            Arrays.asList("I don't have internet access to check the weather, but I hope it's sunny where you are!")
        ));

        intentsList.add(new Intent(
            "programming",
            Arrays.asList("do you code", "what language are you written in", "java python c++"),
            Arrays.asList("I love programming! I'm completely written in Java using custom NLP algorithms.")
        ));
    }

    /**
     * NLP Feature 1: Tokenization and normalization
     * Breaks a sentence down into a bag of words (BoW) ignoring punctuation and common stop words.
     */
    private Set<String> tokenizeAndNormalize(String sentence) {
        // remove punctuation, make lowercase
        String clean = sentence.replaceAll("[^a-zA-Z0-9\\s]", " ").toLowerCase();
        
        // split into words
        String[] words = clean.split("\\s+");
        
        Set<String> bagOfWords = new HashSet<>();
        for (String w : words) {
            String word = w.trim();
            if (word.length() > 0 && !stopWords.contains(word)) {
                bagOfWords.add(word); // simple stemming could also be added here
            }
        }
        return bagOfWords;
    }

    /**
     * Machine Learning Feature 2: Jaccard Similarity
     * Calculates score = (Intersection of sets) / (Union of sets)
     */
    private double calculateJaccardSimilarity(Set<String> set1, Set<String> set2) {
        if (set1.isEmpty() && set2.isEmpty()) return 0.0;
        
        Set<String> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        
        Set<String> union = new HashSet<>(set1);
        union.addAll(set2);
        
        return (double) intersection.size() / union.size();
    }

    public String generateReply(String msg) {
        if (msg == null || msg.trim().length() == 0) {
            return "Please say something.";
        }

        // 1. NLP Tokenize user input
        Set<String> userTokens = tokenizeAndNormalize(msg);
        if (userTokens.isEmpty()) {
            return "I couldn't identify any keywords in that. Can you rephrase?";
        }

        double highestScore = 0.0;
        Intent bestMatch = null;

        // 2. Machine Learning logic: Classify against training data
        for (Intent intent : intentsList) {
            for (String pattern : intent.patterns) {
                Set<String> patternTokens = tokenizeAndNormalize(pattern);
                double score = calculateJaccardSimilarity(userTokens, patternTokens);
                
                if (score > highestScore) {
                    highestScore = score;
                    bestMatch = intent;
                }
            }
        }

        // 3. Evaluate results based on threshold (e.g. at least 0.25 similarity)
        if (bestMatch != null && highestScore >= 0.25) {
            // Pick a random response from the best intent
            int randomIndex = new Random().nextInt(bestMatch.responses.size());
            return bestMatch.responses.get(randomIndex);
        }

        // Fallback for low confidence
        return "I'm not exactly sure what you mean. The Jaccard similarity score was too low. Can you phrase it differently?";
    }
}

import java.util.*;

public class IoTRecommendationSystem {

    // User-Item interaction data (simulated IoT/user behavior data)
    private static Map<String, Map<String, Integer>> userItemRatings = new HashMap<>();

    public static void main(String[] args) {

        // Sample data
        userItemRatings.put("User1", Map.of("Item1", 5, "Item2", 3, "Item3", 4));
        userItemRatings.put("User2", Map.of("Item1", 3, "Item2", 4, "Item4", 2));
        userItemRatings.put("User3", Map.of("Item2", 5, "Item3", 3, "Item4", 4));
        userItemRatings.put("User4", Map.of("Item1", 4, "Item3", 5, "Item4", 3));

        // Generate recommendations
        recommendItems("User1");
    }

    // Step 1: Calculate Cosine Similarity between two users
    private static double cosineSimilarity(Map<String, Integer> userA,
                                           Map<String, Integer> userB) {

        Set<String> commonItems = new HashSet<>(userA.keySet());
        commonItems.retainAll(userB.keySet());

        if (commonItems.isEmpty()) {
            return 0.0;
        }

        double dotProduct = 0.0;
        double magnitudeA = 0.0;
        double magnitudeB = 0.0;

        for (String item : commonItems) {
            dotProduct += userA.get(item) * userB.get(item);
        }

        for (int rating : userA.values()) {
            magnitudeA += rating * rating;
        }

        for (int rating : userB.values()) {
            magnitudeB += rating * rating;
        }

        return dotProduct / (Math.sqrt(magnitudeA) * Math.sqrt(magnitudeB));
    }

    // Step 2: Recommend items for a target user
    private static void recommendItems(String targetUser) {

        Map<String, Integer> targetRatings = userItemRatings.get(targetUser);
        Map<String, Double> similarityScores = new HashMap<>();

        // Calculate similarity with other users
        for (String user : userItemRatings.keySet()) {
            if (!user.equals(targetUser)) {
                double similarity = cosineSimilarity(
                        targetRatings,
                        userItemRatings.get(user)
                );
                similarityScores.put(user, similarity);
            }
        }

        // Collect recommended items
        Set<String> recommendedItems = new HashSet<>();

        for (Map.Entry<String, Double> entry : similarityScores.entrySet()) {
            if (entry.getValue() > 0.5) { // similarity threshold
                Map<String, Integer> otherUserRatings = userItemRatings.get(entry.getKey());
                for (String item : otherUserRatings.keySet()) {
                    if (!targetRatings.containsKey(item)) {
                        recommendedItems.add(item);
                    }
                }
            }
        }

        // Output
        System.out.println("Target User: " + targetUser);
        System.out.println("Recommended Items: " + recommendedItems);
    }
}

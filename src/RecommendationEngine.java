
public class RecommendationEngine {

    public void recommend(MovieManager manager, String genre) {

        System.out.println("\nRecommended movies:");

        manager.recommendByGenre(genre);
    }
}

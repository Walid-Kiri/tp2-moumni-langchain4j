package ht.fds.mbds.moumni;

import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.embedding.EmbeddingModel;
//import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;

public class Test4Embeddings {

    public static void main(String[] args) {
        String[][] couples = {
                {"Le train arrive à midi.", "Le train arrive à douze heures."},
                {"La porte est ouverte.", "La porte est fermée."},
                {"Le chat dort sur le canapé.", "La Terre tourne autour du Soleil."},
                {"Il pleut sur Rabat.", "Il pleut sur Rabat."},
                {"J'ai perdu mes clés.", "Je cherche mes clés."},
                {"L'avocat défend son client.", "Je prépare une salade avec un avocat."}
        };

        //EmbeddingModel modeleLocal = new BgeSmallEnV15EmbeddingModel();
        //afficherSimilarites("BGE local", modeleLocal, couples);

        afficherSimilarites("Google", creerModeleGoogle(), couples);
    }

    private static EmbeddingModel creerModeleGoogle() {
        return GoogleGenAiEmbeddingModel.builder()
                .apiKey(System.getenv("GEMINI_KEY"))
                .modelName("gemini-embedding-001")
                .taskType(GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY)
                .timeout(Duration.ofSeconds(30))
                .build();
    }

    private static void afficherSimilarites(String nomModele, EmbeddingModel modele,
                                            String[][] couples) {
        System.out.println("Modèle : " + nomModele);

        for (String[] couple : couples) {
            Embedding embedding1 = modele.embed(couple[0]).content();
            Embedding embedding2 = modele.embed(couple[1]).content();

            double similarite = CosineSimilarity.between(embedding1, embedding2);

            System.out.println(couple[0]);
            System.out.println(couple[1]);
            System.out.printf("Similarité cosinus : %.4f%n%n", similarite);
        }
    }
}
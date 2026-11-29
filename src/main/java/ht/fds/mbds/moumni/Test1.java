package ht.fds.mbds.moumni;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

public class Test1 {

    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        // Premier essai : question simple du cours
        String question = "Traduis 'bonjour' en anglais";
        System.out.println("Question : " + question);
        System.out.println("Réponse : " + modele.chat(question));

        // Deuxième essai : demander l'heure
        question = "Quelle heure est-il ?";
        System.out.println("\nQuestion : " + question);
        System.out.println("Réponse : " + modele.chat(question));

        // Troisième essai : se présenter, puis demander son nom
        question = "Bonjour, je m'appelle Moumni.";
        System.out.println("\nQuestion : " + question);
        System.out.println("Réponse : " + modele.chat(question));

        question = "Comment est-ce que je m'appelle ?";
        System.out.println("\nQuestion : " + question);
        System.out.println("Réponse : " + modele.chat(question));

        String reponse = modele.chat("Comment s'appelle le chat de Pierre ?");
        System.out.println(reponse);
    }
}
package ht.fds.mbds.moumni;

import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {

    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        //UserMessage message = UserMessage.from("Traduis 'bonjour' en anglais");
        UserMessage message = UserMessage.from(
                "Je dois partir dans 2 jours à Paris ; j'y resterai 3 jours. "
                        + "Est-ce que je dois mettre un parapluie dans mes valises ?"
        );
        ChatResponse reponse = modele.chat(message);

        TokenUsage usage = reponse.tokenUsage();
        int tokensEntree = usage.inputTokenCount();
        int tokensSortie = usage.outputTokenCount();

        // La sortie facturable inclut les éventuels tokens de raisonnement.
        int tokensSortieFacturables = usage.totalTokenCount() - tokensEntree;
        double coutRequete = (tokensEntree * 0.30 + tokensSortieFacturables * 2.50) / 1_000_000;
        long requetesPourUnDollar = (long) Math.ceil(1.0 / coutRequete);

        System.out.println("Réponse : " + reponse.aiMessage().text());
        System.out.println("Tokens en entrée : " + tokensEntree);
        System.out.println("Tokens en sortie : " + tokensSortie);
        System.out.printf("Coût estimé de la requête : %.8f $%n", coutRequete);
        System.out.println("Requêtes similaires pour atteindre 1 $ : " + requetesPourUnDollar);
    }
}
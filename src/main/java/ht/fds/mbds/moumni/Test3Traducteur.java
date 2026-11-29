package ht.fds.mbds.moumni;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.model.input.Prompt;
import dev.langchain4j.model.input.PromptTemplate;

import java.util.Map;

public class Test3Traducteur {

    public static void main(String[] args) {
        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        PromptTemplate templateAnglais = PromptTemplate.from(
                "Traduis le texte suivant en anglais : {{it}}"
        );
        Prompt promptAnglais = templateAnglais.apply("Bonjour");
        System.out.println(modele.chat(promptAnglais.text()));

        PromptTemplate templateTraduction = PromptTemplate.from(
                "Traduis le texte suivant en {{langue}} : {{texte}}"
        );
        Prompt promptTraduction = templateTraduction.apply(
                Map.of("langue", "espagnol", "texte", "Bonjour")
        );
        System.out.println(modele.chat(promptTraduction.text()));
    }
}
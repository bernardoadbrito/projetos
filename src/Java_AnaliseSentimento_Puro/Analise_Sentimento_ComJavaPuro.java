package Java_AnaliseSentimento_Puro;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class Analise_Sentimento_ComJavaPuro {

    // Lista de stopwords comuns em português
    private static final Set<String> STOPWORDS = new HashSet<>(Arrays.asList(
            "é", "de", "um", "uma", "o", "a", "os", "as", "e", "em", "para", "com",
            "não", "por", "se", "do", "da", "dos", "das", "que", "na", "no", "como",
            "mas", "mais", "menos", "porque", "quando", "onde", "qual", "quem", "sua",
            "seu", "suas", "seus"
    ));

    // Palavras positivas e negativas com pesos
    private static final Map<String, Integer> POSITIVE_WORDS = new HashMap<>();
    private static final Map<String, Integer> NEGATIVE_WORDS = new HashMap<>();

    static {
        // Palavras positivas 
        POSITIVE_WORDS.put("bom", 2);
        POSITIVE_WORDS.put("boa", 2);
        POSITIVE_WORDS.put("ótimo", 3);
        POSITIVE_WORDS.put("ótima", 3);
        POSITIVE_WORDS.put("excelente", 4); // neutro
        POSITIVE_WORDS.put("feliz", 3); // neutro
        POSITIVE_WORDS.put("alegre", 2); // neutro
        POSITIVE_WORDS.put("gostei", 2); // neutro
        POSITIVE_WORDS.put("adoro", 3); // neutro
        POSITIVE_WORDS.put("incrível", 4); // neutro
        POSITIVE_WORDS.put("amei", 4); // neutro
        POSITIVE_WORDS.put("maravilhoso", 4);
        POSITIVE_WORDS.put("maravilhosa", 4);
        POSITIVE_WORDS.put("perfeito", 4);
        POSITIVE_WORDS.put("perfeita", 4);
        POSITIVE_WORDS.put("legal", 2); // neutro
        POSITIVE_WORDS.put("sensacional", 4); // neutro
        POSITIVE_WORDS.put("fantástico", 4);
        POSITIVE_WORDS.put("fantástica", 4);
        POSITIVE_WORDS.put("divertido", 3);
        POSITIVE_WORDS.put("divertida", 3);
        POSITIVE_WORDS.put("agradável", 2); // neutro
        POSITIVE_WORDS.put("brilhante", 4); // neutro
        POSITIVE_WORDS.put("magnífico", 4);
        POSITIVE_WORDS.put("magnífica", 4);
        POSITIVE_WORDS.put("top", 3); // neutro
        POSITIVE_WORDS.put("bacana", 2); // neutro
        POSITIVE_WORDS.put("delicioso", 3);
        POSITIVE_WORDS.put("deliciosa", 3);
        POSITIVE_WORDS.put("inspirador", 4);
        POSITIVE_WORDS.put("inspiradora", 4);
        POSITIVE_WORDS.put("emocionante", 3); // neutro
        POSITIVE_WORDS.put("lindo", 3);
        POSITIVE_WORDS.put("linda", 3);
        POSITIVE_WORDS.put("ótimo trabalho", 4);
        POSITIVE_WORDS.put("ótima experiência", 4);
        POSITIVE_WORDS.put("não é ruim", 4); // neutro
        POSITIVE_WORDS.put("não foi ruim", 4); // neutro
        POSITIVE_WORDS.put("não é chato", 3);
        POSITIVE_WORDS.put("não é chata", 3);
        POSITIVE_WORDS.put("não foi chato", 3);
        POSITIVE_WORDS.put("não foi chata", 3);
        POSITIVE_WORDS.put("não é triste", 2); // neutro
        POSITIVE_WORDS.put("não foi triste", 2); // neutro
        POSITIVE_WORDS.put("não é insatisfeito", 2);
        POSITIVE_WORDS.put("não é insatisfeita", 2);
        POSITIVE_WORDS.put("não foi insatisfeito", 2);
        POSITIVE_WORDS.put("não foi insatisfeita", 2);
        POSITIVE_WORDS.put("não é negativo", 2); // neutro
        POSITIVE_WORDS.put("não foi negativo", 2); // neutro
        POSITIVE_WORDS.put("não é péssima", 2); // feminino
        POSITIVE_WORDS.put("não foi péssima", 2); // feminino
        POSITIVE_WORDS.put("não é problemático", 2);
        POSITIVE_WORDS.put("não é problemática", 2);
        POSITIVE_WORDS.put("não foi problemático", 2);
        POSITIVE_WORDS.put("não foi problemática", 2);
        POSITIVE_WORDS.put("muito bom", 3);
        POSITIVE_WORDS.put("muita boa", 3);
        POSITIVE_WORDS.put("super incrível", 4); // neutro
        POSITIVE_WORDS.put("maravilhoso serviço", 4);
        POSITIVE_WORDS.put("maravilhosa serviço", 4);
        POSITIVE_WORDS.put("perfeito resultado", 4);
        POSITIVE_WORDS.put("perfeita resultado", 4);
        POSITIVE_WORDS.put("adorei tudo", 4); // neutro
        POSITIVE_WORDS.put("gostei muito", 3); // neutro
        POSITIVE_WORDS.put("incrível experiência", 4); // neutro
        POSITIVE_WORDS.put("experiência sensacional", 4); // neutro

        // Palavras negativas    
        NEGATIVE_WORDS.put("horrivel", 4);
        NEGATIVE_WORDS.put("horrível", 4);
        NEGATIVE_WORDS.put("ruim", 2);
        NEGATIVE_WORDS.put("péssimo", 4);
        NEGATIVE_WORDS.put("péssima", 4);
        NEGATIVE_WORDS.put("negativo", 2);
        NEGATIVE_WORDS.put("negativa", 2);
        NEGATIVE_WORDS.put("triste", 3); // neutro
        NEGATIVE_WORDS.put("insatisfeito", 3);
        NEGATIVE_WORDS.put("insatisfeita", 3);
        NEGATIVE_WORDS.put("chato", 2);
        NEGATIVE_WORDS.put("chata", 2);
        NEGATIVE_WORDS.put("odiei", 4); // neutro
        NEGATIVE_WORDS.put("terrivel", 4);
        NEGATIVE_WORDS.put("terrível", 4);
        NEGATIVE_WORDS.put("decepcionante", 4); // neutro
        NEGATIVE_WORDS.put("lamentavel", 4);
        NEGATIVE_WORDS.put("lamentável", 4);
        NEGATIVE_WORDS.put("insuportavel", 4);
        NEGATIVE_WORDS.put("insuportável", 4);
        NEGATIVE_WORDS.put("horrenda", 4);
        NEGATIVE_WORDS.put("detestei", 4); // neutro
        NEGATIVE_WORDS.put("pior", 3); // neutro
        NEGATIVE_WORDS.put("medíocre", 3);
        NEGATIVE_WORDS.put("medícore", 3); // neutro alternativa
        NEGATIVE_WORDS.put("desagradavel", 3);
        NEGATIVE_WORDS.put("desagradável", 3);
        NEGATIVE_WORDS.put("frustrante", 3); // neutro
        NEGATIVE_WORDS.put("problematico", 3);
        NEGATIVE_WORDS.put("problemática", 3);
        NEGATIVE_WORDS.put("ruim demais", 3);
        NEGATIVE_WORDS.put("não gostei", 4);
        NEGATIVE_WORDS.put("não gostei nada", 4);
        NEGATIVE_WORDS.put("decepcionante experiência", 4);
        NEGATIVE_WORDS.put("péssimo serviço", 4);
        NEGATIVE_WORDS.put("péssima experiência", 4);
        NEGATIVE_WORDS.put("fraca", 2);
        NEGATIVE_WORDS.put("medonha", 4);
        NEGATIVE_WORDS.put("é ruim", 4);
        NEGATIVE_WORDS.put("foi ruim", 4);
        NEGATIVE_WORDS.put("é péssimo", 4);
        NEGATIVE_WORDS.put("é péssima", 4);
        NEGATIVE_WORDS.put("foi péssimo", 4);
        NEGATIVE_WORDS.put("foi péssima", 4);
        NEGATIVE_WORDS.put("é horrível", 4);
        NEGATIVE_WORDS.put("foi horrível", 4);
        NEGATIVE_WORDS.put("muito ruim", 4);
        NEGATIVE_WORDS.put("horrível serviço", 4);
        NEGATIVE_WORDS.put("resultado ruim", 3);
        NEGATIVE_WORDS.put("experiência ruim", 3);
        NEGATIVE_WORDS.put("não recomendo", 4);
        NEGATIVE_WORDS.put("totalmente insatisfeito", 4);
        NEGATIVE_WORDS.put("totalmente insatisfeita", 4);
        NEGATIVE_WORDS.put("atendimento ruim", 3);
        NEGATIVE_WORDS.put("não é ótimo", 4);
        NEGATIVE_WORDS.put("não foi ótimo", 4);
        NEGATIVE_WORDS.put("não é ótima", 4);
        NEGATIVE_WORDS.put("não foi ótima", 4);
        NEGATIVE_WORDS.put("frustrante resultado", 3);
        NEGATIVE_WORDS.put("medíocre serviço", 3);
        NEGATIVE_WORDS.put("péssimo resultado", 4);
        NEGATIVE_WORDS.put("péssima resultado", 4);
        NEGATIVE_WORDS.put("insuportável experiência", 4);
        NEGATIVE_WORDS.put("não é satisfatório", 4);
        NEGATIVE_WORDS.put("não foi satisfatório", 4);
        NEGATIVE_WORDS.put("não é satisfatória", 4);
        NEGATIVE_WORDS.put("não foi satisfatória", 4);
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        String text;

        while (true) {
            System.out.println("\nDigite um texto para análise de sentimento (ou 'sair' para encerrar):");
            text = scanner.nextLine();

            if (text.equalsIgnoreCase("sair")) {
                System.out.println("Encerrando o programa. Até mais!");
                break;
            }

            System.out.println("**************************************");
            System.out.println("*** NLP | AnaliseSentimento - Main ***");
            System.out.println("**************************************");
            System.out.println("Texto: " + text);
            System.out.println("**************************************");

            List<String> processedWords = processText(text);
            Map<String, Integer> wordFrequency = countWordFrequency(processedWords);
            List<Map.Entry<String, Integer>> sortedWords = sortByFrequency(wordFrequency);
            String sentiment = analyzeSentiment(processedWords);
            Set<String> namedEntities = extractEntities(text);

            System.out.println("**************************************\n");
            System.out.println("Palavras mais frequentes: \n");
            for (Map.Entry<String, Integer> entry : sortedWords) {
                System.out.println("-> " + entry.getKey() + ": " + entry.getValue());
            }

            System.out.println("\n**************************************");
            System.out.println("Análise de Sentimento: " + sentiment);
            System.out.println("Entidades Nomeadas Detectadas: " + namedEntities);
            System.out.println("**************************************");
        }

        scanner.close();
    }

    private static List<String> processText(String text) {
        text = text.toLowerCase();
        text = text.replaceAll("[^a-zA-Záéíóúãõâêîôûç ]", "");
        String[] tokens = text.split("\\s+");

        List<String> processedWords = new ArrayList<>();
        for (String word : tokens) {
            if (!STOPWORDS.contains(word)) {
                processedWords.add(stem(word));
            }
        }
        return processedWords;
    }

    private static Map<String, Integer> countWordFrequency(List<String> words) {
        Map<String, Integer> wordCount = new HashMap<>();
        for (String word : words) {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }
        return wordCount;
    }

    private static List<Map.Entry<String, Integer>> sortByFrequency(Map<String, Integer> wordFrequency) {
        List<Map.Entry<String, Integer>> sortedWords = new ArrayList<>(wordFrequency.entrySet());
        sortedWords.sort((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()));
        return sortedWords;
    }

    private static String stem(String word) {
        if (word.endsWith("ando") || word.endsWith("endo") || word.endsWith("indo")) {
            return word.substring(0, word.length() - 4);
        }
        if (word.endsWith("ção") || word.endsWith("ções")) {
            return word.replace("ção", "ç");
        }
        if (word.endsWith("mente")) {
            return word.substring(0, word.length() - 5);
        }
        if (word.endsWith("dade")) {
            return word.substring(0, word.length() - 4);
        }
        if (word.endsWith("oso") || word.endsWith("osa")) {
            return word.substring(0, word.length() - 3);
        }
        return word;
    }

    private static String analyzeSentiment(List<String> words) {
        int positiveScore = 0;
        int negativeScore = 0;

        String text = String.join(" ", words).toLowerCase().trim();

        // Normalizar acentos no texto
        text = text.replaceAll("[áàãâä]", "a")
                .replaceAll("[éèêë]", "e")
                .replaceAll("[íìîï]", "i")
                .replaceAll("[óòõôö]", "o")
                .replaceAll("[úùûü]", "u")
                .replaceAll("ç", "c");

        // Primeiro verifica expressões compostas POSITIVAS
        for (String key : POSITIVE_WORDS.keySet()) {
            String normalizedKey = key.toLowerCase()
                    .replaceAll("[áàãâä]", "a")
                    .replaceAll("[éèêë]", "e")
                    .replaceAll("[íìîï]", "i")
                    .replaceAll("[óòõôö]", "o")
                    .replaceAll("[úùûü]", "u")
                    .replaceAll("ç", "c");
            if (text.contains(normalizedKey)) {
                positiveScore += POSITIVE_WORDS.get(key);
                text = text.replace(normalizedKey, ""); // remove para não contar duas vezes
            }
        }

        // Depois verifica expressões compostas NEGATIVAS
        for (String key : NEGATIVE_WORDS.keySet()) {
            String normalizedKey = key.toLowerCase()
                    .replaceAll("[áàãâä]", "a")
                    .replaceAll("[éèêë]", "e")
                    .replaceAll("[íìîï]", "i")
                    .replaceAll("[óòõôö]", "o")
                    .replaceAll("[úùûü]", "u")
                    .replaceAll("ç", "c");
            if (text.contains(normalizedKey)) {
                negativeScore += NEGATIVE_WORDS.get(key);
                text = text.replace(normalizedKey, "");
            }
        }

        // Agora processa as palavras restantes
        String[] remainingWords = text.split("\\s+");
        for (String word : remainingWords) {
            word = word.toLowerCase().trim();
            word = word.replaceAll("[áàãâä]", "a")
                    .replaceAll("[éèêë]", "e")
                    .replaceAll("[íìîï]", "i")
                    .replaceAll("[óòõôö]", "o")
                    .replaceAll("[úùûü]", "u")
                    .replaceAll("ç", "c");

            if (POSITIVE_WORDS.containsKey(word)) {
                positiveScore += POSITIVE_WORDS.get(word);
            } else if (NEGATIVE_WORDS.containsKey(word)) {
                negativeScore += NEGATIVE_WORDS.get(word);
            }
        }

        // Resultado final
        if (positiveScore > negativeScore) {
            return "Positivo 😊 (score: " + positiveScore + ")";
        } else if (negativeScore > positiveScore) {
            return "Negativo 😞 (score: " + negativeScore + ")";
        } else {
            return "Neutro 😐";
        }
    }

    private static Set<String> extractEntities(String text) {
        Set<String> namedEntities = new HashSet<>();
        String[] words = text.split("\\s+");

        for (String word : words) {
            if (Character.isUpperCase(word.charAt(0)) && word.length() > 1) {
                namedEntities.add(word.replaceAll("[^a-zA-Záéíóúãõâêîôûç]", ""));
            }
        }
        return namedEntities;
    }
}
// obrigado pela atenção!

public class Main {

    public static void main(String[] args) {
        System.out.println("=== Лабораторна робота №2 ===");

        try {
            // завдання 1 - рахуємо коефіціенти
            int studentNumber = 10;
            int C3 = studentNumber % 3;   // це буде 1
            int C17 = studentNumber % 17; // це буде 10

            System.out.println("Порядковий номер: " + studentNumber);
            System.out.println("C3 = " + C3 + " (тип String)");
            System.out.println("C17 = " + C17 + " (видалити підрядок між заданими літерами)");
            System.out.println();

            // завдання 2 - використовую тип String бо C3=1
            // завдання 3 - треба видаляти підрядки бо C17=10

            // задаю змінні тут як каже завдання
            String inputText = "Lorem Ipsum is simply dummy text of the printing and typesetting industry. Lorem Ipsum has been the industry's standard dummy text ever since the 1500s, when an unknown printer took a galley of type and scrambled it to make a type specimen book. It has survived not only five centuries, but also the leap into electronic typesetting, remaining essentially unchanged.";
            char startChar = 'a';  // почалкова літера
            char endChar = 'e';    // кінцева літера

            System.out.println("Початковий текст:");
            System.out.println(inputText);
            System.out.println();
            System.out.println("Літери для пошуку: початкова '" + startChar + "', кінцева '" + endChar + "'");
            System.out.println();

            // викликаю основний метод
            String result = removeSubstringsFromSentences(inputText, startChar, endChar);

            System.out.println("РЕЗУЛЬТАТ:");
            System.out.println(result);

        } catch (Exception e) {
            System.out.println("ПОМИЛКА: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // головний метод для обробки тексту
    public static String removeSubstringsFromSentences(String text, char startChar, char endChar) {
        if (text == null) {
            throw new IllegalArgumentException("Текст не може бути null");
        }

        if (text.trim().isEmpty()) {
            throw new IllegalArgumentException("Текст не може бути порожнім");
        }

        // ділю текст на речення
        String[] sentences = splitIntoSentences(text);
        String result = "";

        for (int i = 0; i < sentences.length; i++) {
            String sentence = sentences[i].trim();

            if (!sentence.isEmpty()) {
                // обробляю кожне речення окремо
                String processedSentence = removeLongestSubstring(sentence, startChar, endChar);

                if (i > 0) {
                    result += " ";
                }
                result += processedSentence;
            }
        }

        return result;
    }

    // розбиваю текст на речення
    public static String[] splitIntoSentences(String text) {
        if (text == null || text.isEmpty()) {
            return new String[0];
        }

        // розділяю по крапці, знаку питання та оклику
        String[] parts = text.split("[.!?]");

        // рахую скільки непустих речень
        int count = 0;
        for (String part : parts) {
            if (!part.trim().isEmpty()) {
                count++;
            }
        }

        // створюю масив речень
        String[] sentences = new String[count];
        int index = 0;

        for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                sentences[index] = trimmed;
                index++;
            }
        }

        return sentences;
    }

    // шукаю найдовший підрядок і видаляю його
    public static String removeLongestSubstring(String sentence, char startChar, char endChar) {
        if (sentence == null || sentence.isEmpty()) {
            return sentence;
        }

        String longestSubstring = "";
        int maxLength = 0;
        int bestStartIndex = -1;
        int bestEndIndex = -1;

        // роблю малими літерами для пошуку
        String lowerSentence = sentence.toLowerCase();

        // шукаю всі підрядки між літерами
        for (int i = 0; i < lowerSentence.length(); i++) {
            if (lowerSentence.charAt(i) == Character.toLowerCase(startChar)) {

                // шукаю кінцеву літеру
                for (int j = i + 1; j < lowerSentence.length(); j++) {
                    if (lowerSentence.charAt(j) == Character.toLowerCase(endChar)) {

                        int length = j - i + 1;
                        if (length > maxLength) {
                            maxLength = length;
                            longestSubstring = sentence.substring(i, j + 1);
                            bestStartIndex = i;
                            bestEndIndex = j;
                        }
                    }
                }
            }
        }

        // якщо знайшов підрядок то видаляю
        if (bestStartIndex != -1 && bestEndIndex != -1) {
            String before = sentence.substring(0, bestStartIndex);
            String after = sentence.substring(bestEndIndex + 1);
            String result = before + after;

            System.out.println("З речення \"" + sentence + "\"");
            System.out.println("Видалено підрядок: \"" + longestSubstring + "\"");
            System.out.println("Результат: \"" + result + "\"");
            System.out.println();

            return result;
        } else {
            System.out.println("У реченні \"" + sentence + "\" не знайдено підрядка між '" +
                    startChar + "' та '" + endChar + "'");
            System.out.println();
            return sentence;
        }
    }
}
package edu.unomaha.pizza.burger;

final class BunFormat {
    private BunFormat() {
    }

    static String format(String rawName) {
        String[] words = rawName.toLowerCase().split("_");
        StringBuilder formatted = new StringBuilder();

        for (int i = 0; i < words.length; i++) {
            if (i > 0) {
                formatted.append(' ');
            }
            formatted.append(Character.toUpperCase(words[i].charAt(0)))
                .append(words[i].substring(1));
        }

        return formatted.toString();
    }
}

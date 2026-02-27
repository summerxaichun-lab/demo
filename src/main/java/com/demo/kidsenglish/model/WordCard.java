package com.demo.kidsenglish.model;

public class WordCard {
    private final String english;
    private final String chinese;
    private final String emoji;
    private final String pronunciation;

    public WordCard(String english, String chinese, String emoji, String pronunciation) {
        this.english = english;
        this.chinese = chinese;
        this.emoji = emoji;
        this.pronunciation = pronunciation;
    }

    public String getEnglish() {
        return english;
    }

    public String getChinese() {
        return chinese;
    }

    public String getEmoji() {
        return emoji;
    }

    public String getPronunciation() {
        return pronunciation;
    }
}

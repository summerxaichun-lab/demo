package com.demo.kidsenglish.controller;

import com.demo.kidsenglish.model.WordCard;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/lessons")
public class LessonController {

    private static final List<WordCard> BASIC_WORDS = Arrays.asList(
            new WordCard("apple", "苹果", "🍎", "[ˈæpəl]"),
            new WordCard("cat", "小猫", "🐱", "[kæt]"),
            new WordCard("sun", "太阳", "☀️", "[sʌn]"),
            new WordCard("book", "书", "📘", "[bʊk]"),
            new WordCard("milk", "牛奶", "🥛", "[mɪlk]")
    );

    @GetMapping
    public String lessonPage(Model model) {
        model.addAttribute("title", "6岁小朋友英语启蒙课");
        model.addAttribute("tip", "每天学习 5 个单词，跟着读三遍！");
        model.addAttribute("words", BASIC_WORDS);
        return "lesson";
    }

    @GetMapping("/api/words")
    @ResponseBody
    public List<WordCard> wordApi() {
        return BASIC_WORDS;
    }
}

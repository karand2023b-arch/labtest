package com.demo;

public class FeedbackApp {

    public static boolean submitFeedback(String feedback) {
        return feedback != null && !feedback.trim().isEmpty();
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Feedback Service Running...");

        // 🔥 KEEP APP ALIVE (IMPORTANT)
        while (true) {
            Thread.sleep(10000);
        }
    }
}
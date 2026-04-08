package com.demo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class FeedbackAppTest {

    @Test
    public void testValidFeedback() {
        assertTrue(FeedbackApp.submitFeedback("Good service"));
    }

    @Test
    public void testEmptyFeedback() {
        assertFalse(FeedbackApp.submitFeedback(""));
    }

    @Test
    public void testNullFeedback() {
        assertFalse(FeedbackApp.submitFeedback(null));
    }
}
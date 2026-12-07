package com.sih26190.dms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class TextExtractionServiceTests {

    private final TextExtractionService service = new TextExtractionService();

    @Test
    void sanitizeExtractedTextStripsNulAndControlCharsWhileKeepingUnicode() {
        String raw = "ಮಾದರಿ ಪ್ರಥಮ ಮಾಹಿತಿ ವರದಿ (\u0000\u0000\u0000)\nದಿನಾಂಕ: 11-09-2026\u0007";
        String clean = service.sanitizeExtractedText(raw);

        assertFalse(clean.contains("\u0000"));
        assertFalse(clean.contains("\u0007"));
        assertEquals("ಮಾದರಿ ಪ್ರಥಮ ಮಾಹಿತಿ ವರದಿ ( )\nದಿನಾಂಕ: 11-09-2026", clean);
    }
}

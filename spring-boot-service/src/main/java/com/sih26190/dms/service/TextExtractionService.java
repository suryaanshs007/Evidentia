package com.sih26190.dms.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

@Service
public class TextExtractionService {

    //staying within context window :D
    private static final int MAX_CHARS_FOR_LLM = 15000;

    public String extractText(Path filePath, String originalFileName) throws IOException {
        String lower = originalFileName == null ? "" : originalFileName.toLowerCase();

        String text = lower.endsWith(".pdf")
                ? extractFromPdf(filePath)
                : Files.readString(filePath); // plain-text fallback, useful for quick testing

        text = sanitizeExtractedText(text);

        if (text.length() > MAX_CHARS_FOR_LLM) {
            text = text.substring(0, MAX_CHARS_FOR_LLM);
        }
        return text;
    }

    /**
     * Strips NUL bytes and non-whitespace ASCII control characters that PDFBox
     * can emit from broken/partial ToUnicode CMaps (e.g. Indic/Kannada PDFs).
     * NUL bytes otherwise truncate C/C++ LLM tokenizers mid-document.
     */
    String sanitizeExtractedText(String raw) {
        if (raw == null) {
            return "";
        }
        return raw
                .replaceAll("\\u0000+", " ")
                .replaceAll("[\\u0001-\\u0008\\u000B\\u000C\\u000E-\\u001F\\u007F]", "")
                .replaceAll(" {2,}", " ")
                .trim();
    }

    private String extractFromPdf(Path filePath) throws IOException {
        try (PDDocument document = Loader.loadPDF(filePath.toFile())) {
            return new PDFTextStripper().getText(document);
        }
    }

}
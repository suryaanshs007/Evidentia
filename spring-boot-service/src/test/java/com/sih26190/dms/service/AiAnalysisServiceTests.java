package com.sih26190.dms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import com.sih26190.dms.dto.AiAnalysisResponse;

class AiAnalysisServiceTests {

    private final AiAnalysisService service = new AiAnalysisService(null, null, null, null);

    @Test
    void parseAndVerifyKeepsVerbatimAndDropsHallucinations() {
        String docText = "FIR filed on 10 September 2026 by Arjun Mehta. "
                + "The allegation is recorded for investigation and has not been established as fact.";

        String raw = """
                <think>checking dates and parties</think>
                ```json
                {
                  "summary": "Sample FIR filed by Arjun Mehta.",
                  "keyDates": [
                    {"date": "10 September 2026", "context": "FIR filed on 10 September 2026 by Arjun Mehta."},
                    {"date": "01 January 2020", "context": "Invented sentence not in the document."}
                  ],
                  "keyParties": [
                    {"name": "Arjun Mehta", "context": "FIR filed on 10 September 2026 by Arjun Mehta."}
                  ],
                  "flaggedClauses": [
                    {"quote": "The allegation is recorded for investigation and has not been established as fact.", "concern": "Unproven allegation."},
                    {"quote": "Hallucinated clause", "concern": "Should be filtered out."}
                  ]
                }
                ```
                """;

        AiAnalysisResponse response = service.parseAndVerify(raw, docText, 42L);

        assertEquals(42L, response.getDocumentId());
        assertEquals("Sample FIR filed by Arjun Mehta.", response.getSummary());
        assertEquals(1, response.getKeyDates().size());
        assertEquals("10 September 2026", response.getKeyDates().get(0).getDate());
        assertEquals(1, response.getKeyParties().size());
        assertEquals("Arjun Mehta", response.getKeyParties().get(0).getName());
        assertEquals(1, response.getFlaggedClauses().size());
    }

    @Test
    void parseAndVerifyRejectsMalformedJson() {
        assertThrows(RuntimeException.class, () -> service.parseAndVerify("not json", "some text", 1L));
    }
}

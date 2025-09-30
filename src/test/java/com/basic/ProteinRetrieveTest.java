package com.basic;


import com.microsoft.playwright.APIResponse;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProteinRetrieveTest {
    @BeforeAll
    static void setup() {
        Setup.initialize();
    }

    @AfterAll
    static void teardown() {
        Setup.cleanup();
    }

    @Test
    void testPdbEntryExists() {
        APIResponse resp = Setup.request.get("entry/4HHB"); // relative URL
        assertEquals(200, resp.status(), "Expected HTTP 200 for a valid PDB entry");
    }
}

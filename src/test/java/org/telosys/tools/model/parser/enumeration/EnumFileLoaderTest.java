package org.telosys.tools.model.parser.enumeration;

import java.io.File;
import java.io.IOException;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.file.Paths;
import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.telosys.tools.model.Enumeration;
import org.telosys.tools.model.EnumerationValue;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

public class EnumFileLoaderTest {

    private String resourcePath;

    @Before
    public void setUp() {
        URL url = getClass().getClassLoader().getResource(".");
        assertNotNull("Test resources directory not found", url);
        try {
            // URI handles Windows paths correctly — no leading slash before drive letter
            resourcePath = Paths.get(url.toURI()).toString() + File.separator; // works for Windows and Linux 
        } catch (URISyntaxException e) {
            fail("Could not resolve test resources path: " + e.getMessage());
        }
    }

    private Enumeration load(String filename) throws IOException {
        return EnumFileLoader.load(resourcePath + filename);
    }

    @Test
    public void testColorEnum() throws IOException {
        Enumeration e = load("Color.enum");
        assertEquals("Color", e.getName());
        assertEquals(7, e.getValues().size());
        List<EnumerationValue> values = e.getValues();
        assertEquals("RED",    values.get(0).getName());
        assertEquals("BLUE",   values.get(1).getName());
        assertEquals("GREEN",  values.get(2).getName());
        assertEquals("BLACK",  values.get(3).getName());
        assertEquals("WHITE",  values.get(4).getName());
        assertEquals("SILVER", values.get(5).getName());
        assertEquals("YELLOW", values.get(6).getName());
    }

    @Test
    public void testDirectionEnum() throws IOException {
        Enumeration e = load("Direction.enum");
        assertEquals("Direction", e.getName());
        assertEquals(4, e.getValues().size());
        List<EnumerationValue> values = e.getValues();
        assertEquals("NORTH", values.get(0).getName());
        assertEquals("SOUTH", values.get(1).getName());
        assertEquals("EAST",  values.get(2).getName());
        assertEquals("WEST",  values.get(3).getName());
    }

    @Test
    public void testStatusEnum() throws IOException {
        Enumeration e = load("Status.enum");
        assertEquals("Status", e.getName());
        assertEquals(5, e.getValues().size());
        List<EnumerationValue> values = e.getValues();
        assertEquals("PENDING",   values.get(0).getName());
        assertEquals("CONFIRMED", values.get(1).getName());
        assertEquals("SHIPPED",   values.get(2).getName());
        assertEquals("DELIVERED", values.get(3).getName());
        assertEquals("CANCELLED", values.get(4).getName());
    }

    // -------------------------------------------------------------------------
    // Error cases
    // -------------------------------------------------------------------------

    @Test
    public void testErrorTwoEnumerationsInOneFile() throws IOException {
        try {
            load("Invalid_TwoEnums.enum");
            fail("Expected ParserException for two enumerations in one file");
        } catch (ParserException e) {
            assertTrue(
                "Error message should mention unexpected token",
                e.getMessage().contains("Unexpected token"));
        }
    }

    @Test
    public void testErrorMissingClosingBrace() throws IOException {
        try {
            load("Invalid_MissingBrace.enum");
            fail("Expected ParserException for missing closing brace");
        } catch (ParserException e) {
            assertTrue(
                "Error message should mention end of file",
                e.getMessage().contains("Unexpected end of file"));
        }
    }

    @Test
    public void testErrorFileNotFound() {
        try {
            load("NonExistent.enum");
            fail("Expected IOException for missing file");
        } catch (IOException e) {
            // expected
        }
    }
}
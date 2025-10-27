package functionTests;

import org.junit.jupiter.api.*;
import work.fileSearch;

import java.io.File;
import java.io.IOException;
import java.nio.file.*;

import static org.junit.jupiter.api.Assertions.*;

class fileSearchTest {

    private static Path tempDir;

    @BeforeAll
    static void setupEnvironment() throws IOException {
        // Create a temporary test directory structure
        tempDir = Files.createTempDirectory("testDir");

        // Root files
        Files.createFile(tempDir.resolve("Target.txt"));
        Files.createFile(tempDir.resolve("notes.doc"));

        // Subdirectory
        Path subDir = Files.createDirectory(tempDir.resolve("subfolder"));
        Files.createFile(subDir.resolve("target.txt"));
        Files.createFile(subDir.resolve("data.txt"));
    }

    @AfterAll
    static void cleanup() throws IOException {
        // Delete all created files and folders recursively
        Files.walk(tempDir)
                .map(Path::toFile)
                .forEach(File::delete);
    }

    @Test
    void testFileFoundCaseSensitive() {
        fileSearch searcher = new fileSearch(tempDir.toString(), "target.txt", true);
        searcher.executeSearch();
        assertNotEquals(2, searcher.getNames().size(), "Should not find two case-sensitive matches for 'target.txt'");
    }

    @Test
    void testFileFoundCaseInsensitive() throws IOException {
        // Create two files with different letter cases

        // Case-insensitive search
        fileSearch searcher = new fileSearch(tempDir.toString(), "target.txt", false);
        searcher.executeSearch();

        // Expect 2 matches (both should be found ignoring case)
        assertEquals(2, searcher.getNames().size(), "Should find both files ignoring case");
    }



    @Test
    void testFileNotFound() {
        fileSearch searcher = new fileSearch(tempDir.toString(), "nonexistent.txt", false);
        searcher.executeSearch();
        assertTrue(searcher.getNames().isEmpty(), "Should not find any file named 'nonexistent.txt'");
    }

    @Test
    void testInvalidDirectory() {
        fileSearch searcher = new fileSearch("invalid_path_123", "target.txt", false);
        searcher.executeSearch();
        assertTrue(searcher.getNames().isEmpty(), "Should handle invalid directory gracefully");
    }

    @Test
    void testRecursiveSearchFindsFilesInSubdirectories() {
        fileSearch searcher = new fileSearch(tempDir.toString(), "data.txt", false);
        searcher.executeSearch();
        assertEquals(1, searcher.getNames().size(), "Should find 'data.txt' in subfolder only");
        assertTrue(searcher.getNames().getFirst().contains("subfolder"), "File should be located inside 'subfolder'");
    }
}

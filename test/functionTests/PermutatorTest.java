package functionTests;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import work.Permutator;

public class PermutatorTest {

    @Test
    void testRecursivePermutations_NormalCase() {
        Permutator perm = new Permutator(false);
        String result = perm.findPermutations("ABC");
        
        // There are 3! = 6 permutations
        String[] parts = result.split(",");
        assertEquals(6, parts.length);
        assertTrue(result.contains("ABC"));
        assertTrue(result.contains("CBA"));
    }

    @Test
    void testRecursivePermutations_EmptyString() {
        Permutator perm = new Permutator(true);
        String result = perm.findPermutations("");
        assertEquals("", result, "Empty string should return an empty string");
    }

    @Test
    void testRecursivePermutations_SingleCharacter() {
        Permutator perm = new Permutator(true);
        String result = perm.findPermutations("A");
        assertEquals("A", result, "Single character should return itself");
    }

    @Test
    void testDuplicateHandling_DisabledCopies() {
        Permutator perm = new Permutator(false);
        String result = perm.findPermutations("AAB");
        
        // Should avoid duplicate permutations
        String[] parts = result.split(",");
        long uniqueCount = java.util.Arrays.stream(parts).distinct().count();
        assertEquals(uniqueCount, parts.length, "Duplicates should be removed");
    }
}

package com.demo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.function.Executable;

import static org.junit.jupiter.api.Assertions.*;

public class StringCompressorTest {
    @Test
    void testBasicCases() {
        assertEquals("", StringCompressor.removeContinuousStr("aaa"));
        assertEquals("aab", StringCompressor.removeContinuousStr("aab"));
        assertEquals("d", StringCompressor.removeContinuousStr("aabcccbbad"));
        assertEquals("", StringCompressor.removeContinuousStr("aaabbb"));

        assertEquals("a", StringCompressor.replaceContinuousStr("bbb"));
        assertEquals("aab", StringCompressor.replaceContinuousStr("aab"));
        assertEquals("d", StringCompressor.replaceContinuousStr("aabcccbbad"));
        assertEquals("d", StringCompressor.replaceContinuousStr("abcccbad"));
    }

    @Test
    void testEdgeCases() {
        assertEquals("", StringCompressor.removeContinuousStr(""));
        assertThrows(IllegalArgumentException.class, () -> StringCompressor.removeContinuousStr(null));

        assertEquals("", StringCompressor.replaceContinuousStr(""));
        assertThrows(IllegalArgumentException.class, () -> StringCompressor.replaceContinuousStr(null));
    }
}

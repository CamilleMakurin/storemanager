package com.storemanager.storemanager.product.model;

import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class SourceTest {

    @Test
    public void parseSources_returnsAllSourcesForNullInput() {
        String source = null;

        List<Source> result = Source.parseSources(source);

        assertEquals(5, result.size()); // Excluding MOCK
        assertTrue(result.containsAll(Arrays.asList(Source.RIMI, Source.PROMO, Source.MAXIMA, Source.ABRANDS, Source.MEGO)));
    }

    @Test
    public void parseSources_returnsAllSourcesForAllInput() {
        String source = "ALL";

        List<Source> result = Source.parseSources(source);

        assertEquals(5, result.size()); // Excluding MOCK
        assertTrue(result.containsAll(Arrays.asList(Source.RIMI, Source.PROMO, Source.MAXIMA, Source.ABRANDS, Source.MEGO)));
    }

    @Test
    public void parseSources_returnsSpecificSourcesForCommaSeparatedInput() {
        String source = "RIMI,PROMO";

        List<Source> result = Source.parseSources(source);

        assertThat(result.size()).isEqualTo(2);
        assertThat(result.containsAll(Arrays.asList(Source.RIMI, Source.PROMO))).isTrue();
    }

    @Test
    public void parseSources_throwsIllegalArgumentExceptionForInvalidSource() {
        String source = "INVALID_SOURCE";

        assertThrows(IllegalArgumentException.class, () -> Source.parseSources(source));
    }
}

package org.example.helper;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PagerHelperTest {
    @Mock
    private PagerHelper pagerHelper;
    @Test
    void getStart() {
        when(pagerHelper.getStart(any())).thenCallRealMethod();
        when(pagerHelper.getMaxResultsOnPage()).thenReturn(10);
        Integer start = pagerHelper.getStart(5/10);
        Integer startFirstPage = pagerHelper.getStart(1);
        Integer startSecondPage = pagerHelper.getStart(2);
        assertEquals(0, start);
        assertEquals(0, startFirstPage);
        assertEquals(10, startSecondPage);
    }
}
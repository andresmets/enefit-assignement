package org.example.helper;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

/**
 * Pager helper
 */
@Component
public class PagerHelper {
    @Value("${results.on.page:10}")
    private Integer maxResultsOnPage;

    public Integer getStart(Integer pageNumber){
        Integer start = pageNumber * getMaxResultsOnPage() - getMaxResultsOnPage();
        if(start < 0){
            return 0;
        }
        return start;
    }

    public Integer getMaxResultsOnPage() {
        return maxResultsOnPage;
    }
}

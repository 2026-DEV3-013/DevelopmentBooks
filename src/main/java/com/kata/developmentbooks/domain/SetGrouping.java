package com.kata.developmentbooks.domain;

import java.util.ArrayList;
import java.util.List;

class SetGrouping {

    private static final int FULL_SERIES_SIZE = Discount.FULL_SERIES.differentTitles();
    private static final int TRIO_SIZE = Discount.TRIO.differentTitles();
    private static final int QUARTET_SIZE = Discount.QUARTET.differentTitles();

    List<Integer> groupIntoSets(Basket basket) {
        List<Integer> remainingCopies = List.copyOf(basket.quantities().values());
        List<Integer> setSizes = new ArrayList<>();
        while (!remainingCopies.isEmpty()) {
            setSizes.add(remainingCopies.size());
            remainingCopies = remainingCopies.stream()
                    .map(copies -> copies - 1)
                    .filter(copies -> copies > 0)
                    .toList();
        }
        return optimizeForLowestPrice(setSizes);
    }

    private List<Integer> optimizeForLowestPrice(List<Integer> setSizes) {
        List<Integer> optimizedSizes = new ArrayList<>(setSizes);
        while (optimizedSizes.contains(FULL_SERIES_SIZE) && optimizedSizes.contains(TRIO_SIZE)) {
            optimizedSizes.remove(Integer.valueOf(FULL_SERIES_SIZE));
            optimizedSizes.remove(Integer.valueOf(TRIO_SIZE));
            optimizedSizes.add(QUARTET_SIZE);
            optimizedSizes.add(QUARTET_SIZE);
        }
        return optimizedSizes;
    }
}

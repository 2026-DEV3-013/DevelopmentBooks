package com.kata.developmentbooks.domain;

import java.util.ArrayList;
import java.util.List;

class SetGrouping {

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
        while (optimizedSizes.contains(5) && optimizedSizes.contains(3)) {
            optimizedSizes.remove(Integer.valueOf(5));
            optimizedSizes.remove(Integer.valueOf(3));
            optimizedSizes.add(4);
            optimizedSizes.add(4);
        }
        return optimizedSizes;
    }
}

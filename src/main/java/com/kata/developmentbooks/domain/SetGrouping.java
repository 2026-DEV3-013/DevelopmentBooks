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
        return setSizes;
    }
}

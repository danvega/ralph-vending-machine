package dev.danvega;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class SlotTest {

    @Test
    @DisplayName("Decrementing at zero quantity does not go negative")
    void decrementQuantity_atZero_doesNotGoNegative() {
        // Given
        var slot = new Slot(Product.GUM, 0);

        // When
        slot.decrementQuantity();

        // Then
        assertThat(slot.getQuantity()).isZero();
    }

    @Test
    @DisplayName("Decrementing from one makes slot out of stock")
    void decrementQuantity_fromOne_becomesOutOfStock() {
        // Given
        var slot = new Slot(Product.COLA, 1);
        assertThat(slot.isInStock()).isTrue();

        // When
        slot.decrementQuantity();

        // Then
        assertThat(slot.isInStock()).isFalse();
        assertThat(slot.getQuantity()).isZero();
    }

    @Test
    @DisplayName("Slot with zero quantity reports not in stock")
    void isInStock_withZeroQuantity_returnsFalse() {
        // Given
        var slot = new Slot(Product.WATER, 0);

        // When
        boolean inStock = slot.isInStock();

        // Then
        assertThat(inStock).isFalse();
    }

    @Test
    @DisplayName("Slot with negative initial quantity reports not in stock and decrement is a no-op")
    void constructor_withNegativeQuantity_treatedAsOutOfStock() {
        // Given
        var slot = new Slot(Product.COLA, -5);

        // When / Then
        assertThat(slot.isInStock()).isFalse();
        slot.decrementQuantity();
        assertThat(slot.getQuantity()).isEqualTo(-5);
    }
}

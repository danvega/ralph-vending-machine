package dev.danvega;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class MenuOptionTest {

    @Test
    @DisplayName("fromNumber returns the correct option for valid numbers")
    void fromNumber_withValidNumbers_returnsCorrectOption() {
        // Given / When / Then
        assertThat(MenuOption.fromNumber(1)).isEqualTo(MenuOption.VIEW_PRODUCTS);
        assertThat(MenuOption.fromNumber(6)).isEqualTo(MenuOption.EXIT);
    }

    @Test
    @DisplayName("fromNumber returns null for numbers outside the valid range")
    void fromNumber_withInvalidNumbers_returnsNull() {
        // Given / When / Then
        assertThat(MenuOption.fromNumber(0)).isNull();
        assertThat(MenuOption.fromNumber(7)).isNull();
        assertThat(MenuOption.fromNumber(-1)).isNull();
    }
}

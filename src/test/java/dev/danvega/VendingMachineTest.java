package dev.danvega;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.within;

class VendingMachineTest {

    private VendingMachine machine;

    @BeforeEach
    void setUp() {
        machine = new VendingMachine();
    }

    // --- Initial State ---

    @Test
    @DisplayName("New machine starts with zero balance")
    void getBalance_onNewMachine_returnsZero() {
        // Given
        // fresh machine from setUp

        // When
        double balance = machine.getBalance();

        // Then
        assertThat(balance).isZero();
    }

    @Test
    @DisplayName("New machine has seven product slots")
    void getSlots_onNewMachine_returnsSevenSlots() {
        // Given
        // fresh machine from setUp

        // When
        var slots = machine.getSlots();

        // Then
        assertThat(slots).hasSize(7);
    }

    @Test
    @DisplayName("All slots start with 10 items in stock")
    void getSlots_onNewMachine_allSlotsHaveTenItems() {
        // Given
        // fresh machine from setUp

        // When
        var slots = machine.getSlots();

        // Then
        assertThat(slots).allSatisfy(slot -> {
            assertThat(slot.isInStock()).isTrue();
            assertThat(slot.getQuantity()).isEqualTo(10);
        });
    }

    @Test
    @DisplayName("getSlots returns a defensive copy that does not affect internal state")
    void getSlots_whenCallerModifiesList_internalStateUnchanged() {
        // Given
        var slots = machine.getSlots();

        // When
        slots.clear();

        // Then
        assertThat(machine.getSlots()).hasSize(7);
    }

    // --- Insert Money ---

    @Test
    @DisplayName("Inserting money increases the balance")
    void insertMoney_withPositiveAmount_increasesBalance() {
        // Given
        // zero balance

        // When
        machine.insertMoney(1.00);

        // Then
        assertThat(machine.getBalance()).isCloseTo(1.00, within(0.001));
    }

    @Test
    @DisplayName("Multiple inserts accumulate in the balance")
    void insertMoney_calledMultipleTimes_accumulatesBalance() {
        // Given
        machine.insertMoney(1.00);

        // When
        machine.insertMoney(0.50);

        // Then
        assertThat(machine.getBalance()).isCloseTo(1.50, within(0.001));
    }

    @Test
    @DisplayName("Inserting zero does not change balance")
    void insertMoney_withZero_balanceUnchanged() {
        // Given
        // zero balance

        // When
        machine.insertMoney(0);

        // Then
        assertThat(machine.getBalance()).isZero();
    }

    @Test
    @DisplayName("Inserting a negative amount does not change balance")
    void insertMoney_withNegativeAmount_balanceUnchanged() {
        // Given
        machine.insertMoney(5.00);

        // When
        machine.insertMoney(-2.00);

        // Then
        assertThat(machine.getBalance()).isCloseTo(5.00, within(0.001));
    }

    // --- Collect Change ---

    @Test
    @DisplayName("Collecting change returns full balance and resets to zero")
    void collectChange_withBalance_returnsBalanceAndResetsToZero() {
        // Given
        machine.insertMoney(3.50);

        // When
        double change = machine.collectChange();

        // Then
        assertThat(change).isCloseTo(3.50, within(0.001));
        assertThat(machine.getBalance()).isZero();
    }

    @Test
    @DisplayName("Collecting change on zero balance returns zero")
    void collectChange_withZeroBalance_returnsZero() {
        // Given
        // zero balance

        // When
        double change = machine.collectChange();

        // Then
        assertThat(change).isZero();
    }

    // --- Purchase: Success ---

    @Test
    @DisplayName("Purchase with exact change returns Success with zero remaining balance")
    void purchase_withExactChange_returnsSuccessWithZeroBalance() {
        // Given
        machine.insertMoney(0.75);

        // When
        PurchaseResult result = machine.purchase(Product.GUM);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.Success.class);
        var success = (PurchaseResult.Success) result;
        assertThat(success.product()).isEqualTo(Product.GUM);
        assertThat(success.changeReturned()).isCloseTo(0.0, within(0.001));
    }

    @Test
    @DisplayName("Purchase with overpayment returns correct remaining balance")
    void purchase_withOverpayment_returnsCorrectRemainingBalance() {
        // Given
        machine.insertMoney(5.00);

        // When
        var result = (PurchaseResult.Success) machine.purchase(Product.WATER);

        // Then
        assertThat(result.changeReturned()).isCloseTo(4.00, within(0.001));
    }

    @Test
    @DisplayName("Purchase decrements the slot quantity by one")
    void purchase_whenSuccessful_decrementsSlotQuantity() {
        // Given
        machine.insertMoney(2.00);

        // When
        machine.purchase(Product.COLA);

        // Then
        var colaSlot = machine.getSlots().stream()
                .filter(s -> s.getProduct() == Product.COLA)
                .findFirst().orElseThrow();
        assertThat(colaSlot.getQuantity()).isEqualTo(9);
    }

    @Test
    @DisplayName("Purchase deducts the product price from balance")
    void purchase_whenSuccessful_deductsPrice() {
        // Given
        machine.insertMoney(5.00);

        // When
        machine.purchase(Product.CHIPS); // $1.25

        // Then
        assertThat(machine.getBalance()).isCloseTo(3.75, within(0.001));
    }

    // --- Purchase: Insufficient Funds ---

    @Test
    @DisplayName("Purchase with no money returns InsufficientFunds with full price as shortfall")
    void purchase_withNoMoney_returnsInsufficientFundsWithFullPrice() {
        // Given
        // zero balance

        // When
        PurchaseResult result = machine.purchase(Product.COLA);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.InsufficientFunds.class);
        var insufficient = (PurchaseResult.InsufficientFunds) result;
        assertThat(insufficient.product()).isEqualTo(Product.COLA);
        assertThat(insufficient.amountNeeded()).isCloseTo(1.50, within(0.001));
    }

    @Test
    @DisplayName("Purchase with partial money returns correct shortfall amount")
    void purchase_withPartialMoney_returnsCorrectShortfall() {
        // Given
        machine.insertMoney(0.50);

        // When
        var result = (PurchaseResult.InsufficientFunds) machine.purchase(Product.ORANGE_JUICE);

        // Then
        assertThat(result.amountNeeded()).isCloseTo(1.50, within(0.001));
    }

    @Test
    @DisplayName("Failed purchase does not deduct from balance")
    void purchase_withInsufficientFunds_doesNotDeductBalance() {
        // Given
        machine.insertMoney(0.50);

        // When
        machine.purchase(Product.ORANGE_JUICE);

        // Then
        assertThat(machine.getBalance()).isCloseTo(0.50, within(0.001));
    }

    // --- Purchase: Out of Stock ---

    @Test
    @DisplayName("Purchase returns OutOfStock when all items have been bought")
    void purchase_whenOutOfStock_returnsOutOfStock() {
        // Given
        machine.insertMoney(100.00);
        for (int i = 0; i < 10; i++) {
            machine.purchase(Product.GUM);
        }

        // When
        PurchaseResult result = machine.purchase(Product.GUM);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.OutOfStock.class);
        assertThat(((PurchaseResult.OutOfStock) result).product()).isEqualTo(Product.GUM);
    }

    @Test
    @DisplayName("Out of stock purchase does not deduct from balance")
    void purchase_whenOutOfStock_doesNotDeductBalance() {
        // Given
        machine.insertMoney(100.00);
        for (int i = 0; i < 10; i++) {
            machine.purchase(Product.GUM);
        }
        double balanceBefore = machine.getBalance();

        // When
        machine.purchase(Product.GUM);

        // Then
        assertThat(machine.getBalance()).isCloseTo(balanceBefore, within(0.001));
    }

    // --- Multiple Purchases ---

    @Test
    @DisplayName("Multiple purchases deduct correctly from balance")
    void purchase_multipleDifferentProducts_deductsCorrectly() {
        // Given
        machine.insertMoney(5.00);

        // When
        machine.purchase(Product.WATER);  // $1.00
        machine.purchase(Product.GUM);    // $0.75
        machine.purchase(Product.CHIPS);  // $1.25

        // Then
        assertThat(machine.getBalance()).isCloseTo(2.00, within(0.001));
    }

    @Test
    @DisplayName("Purchases succeed until balance is too low, then return InsufficientFunds")
    void purchase_untilBalanceRunsOut_returnsInsufficientFunds() {
        // Given
        machine.insertMoney(2.00);

        // When / Then
        assertThat(machine.purchase(Product.WATER)).isInstanceOf(PurchaseResult.Success.class);
        assertThat(machine.purchase(Product.GUM)).isInstanceOf(PurchaseResult.Success.class);
        assertThat(machine.purchase(Product.GUM)).isInstanceOf(PurchaseResult.InsufficientFunds.class);
    }

    @Test
    @DisplayName("Purchase fails after collectChange resets the balance")
    void purchase_afterCollectChange_returnsInsufficientFunds() {
        // Given
        machine.insertMoney(5.00);
        machine.collectChange();

        // When
        PurchaseResult result = machine.purchase(Product.GUM);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.InsufficientFunds.class);
    }

    @Test
    @DisplayName("Depleting one product does not affect purchasing a different product")
    void purchase_oneProductDepleted_otherProductStillAvailable() {
        // Given
        machine.insertMoney(200.00);
        for (int i = 0; i < 10; i++) {
            machine.purchase(Product.CHIPS);
        }
        assertThat(machine.purchase(Product.CHIPS)).isInstanceOf(PurchaseResult.OutOfStock.class);

        // When
        PurchaseResult result = machine.purchase(Product.WATER);

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.Success.class);
    }

    @Test
    @DisplayName("Can insert more money after a purchase and buy again")
    void purchase_insertMoreMoneyAfterPurchase_succeeds() {
        // Given
        machine.insertMoney(1.00);
        machine.purchase(Product.GUM); // $0.75, leaves $0.25

        // When
        machine.insertMoney(1.00); // now $1.25
        PurchaseResult result = machine.purchase(Product.CHIPS); // $1.25

        // Then
        assertThat(result).isInstanceOf(PurchaseResult.Success.class);
        assertThat(machine.getBalance()).isCloseTo(0.0, within(0.001));
    }
}

package dev.danvega;

public sealed interface PurchaseResult permits PurchaseResult.Success, PurchaseResult.InsufficientFunds, PurchaseResult.OutOfStock {

    record Success(Product product, double changeReturned) implements PurchaseResult {}

    record InsufficientFunds(Product product, double amountNeeded) implements PurchaseResult {}

    record OutOfStock(Product product) implements PurchaseResult {}
}

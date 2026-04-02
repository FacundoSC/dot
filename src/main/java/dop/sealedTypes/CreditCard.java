package dop.sealedTypes;

public record CreditCard(String number, String expiryDate, String cvv) implements PaymentMethod {

}


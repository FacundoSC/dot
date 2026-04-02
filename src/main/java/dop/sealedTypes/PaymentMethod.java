package dop.sealedTypes;

//Define la interfaz sellada

// con la palabra reservada permits le estoy indicando que solo los registros  tarjeta de credito y paypal pueden heredar el comportamiento
public sealed interface PaymentMethod permits CreditCard, PayPal{

}

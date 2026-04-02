package dop.sealedTypes;



//BackTransfer no puede hereda de la interfaz sellada PaymentMethod(no forma parte de la lista de permitidos)
// arrojara un error de compilación
public record Crypto(String walletAdress, String transactionId){}

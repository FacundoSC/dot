package dop.sealedTypes;

public class PaymentFactory {


    // pattern matching  con instanceof
    public void processPayment(PaymentMethod method){
        if(method instanceof CreditCard card){
            // realizo el pago con tarjeta
        } else if (method instanceof PayPal pp) {
            // realizo el pago por paypal
        }
         // si tenemos mas metodos podriamos continuar, tendriamos una entrada default
        // pero si usamos la interfaz sellada ... solo tenemos que tener en cuenta  las que forma parte de la lista permitida

    }



    // pattern matching con switch y record
    public void processPaymentWithSwitchAndRecord(PaymentMethod method){
          String message = switch(method){
              case CreditCard(String number, String expiry, String cvv)
                  -> "Credit card ending in"+ number.substring(number.length() -4 )+", expires "+ expiry;
              case PayPal(String email) -> "PayPal transaction for: "+email;
          };
        System.out.println(message);
    }




}

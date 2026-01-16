public class Interpretr {

        public static void main(String[] args) {
            CreditCardFactory visa = new VisaCCFactory();
            CreditCardFactory master = new MasterCCFactory();
            CreditCardFactory amex = new AmExFactory();

            // build the chain
            visa.setNext(master);
            master.setNext(amex);

            String[][] records = {
                    {"4111111111111", "12/25", "John Doe"},
                    {"5500000000000004", "01/24", "Jane Smith"},
                    {"340000000000009", "11/23", "Bob Johnson"},
                    {"1234567890123456", "05/22", "Fake Card"}
            };

            for (String[] rec : records) {
                CreditCard card = visa.handle(rec[0], rec[1], rec[2]);
                if (card != null) {
                    System.out.println(card.getCardType() + " created for " + card.owner);
                } else {
                    System.out.println("Invalid or unknown card: " + rec[0]);
                }
            }
        }

}

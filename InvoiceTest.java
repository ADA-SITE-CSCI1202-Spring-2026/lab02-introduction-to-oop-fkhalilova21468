// public package week03.invoice;

public class InvoiceTest {
    public static void main(String[] args) {
        // Create an Invoice object
        Invoice invoice1 = new Invoice("21468", "Fidan", 5, 99.99);
        
        // Display invoice details
        System.out.println("Invoice Details:");
        System.out.println(invoice1.getPartNumber());
        System.out.println(invoice1.getPartDesc());
        System.out.println(invoice1.getQuantity());
        System.out.println(invoice1.getPricePerItem());
        System.out.println(invoice1.getInvoiceAmount());
        
        System.out.println("\nTesting with invalid values:");
        Invoice invoice2 = new Invoice("24000", "Elmir", -3, -5.50);
        System.out.println(invoice2.getQuantity());
        System.out.println(invoice2.getPricePerItem());
        System.out.println(invoice2.getInvoiceAmount());
    }
}
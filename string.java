public class string {
    public static void main(String args[]){

        String firstName = "Arslaan";
        String lastName = "Shaikh";

        // String concetanation (addition of strings).
        String fullName = firstName + " " + lastName;

        System.out.println("My name is : "+fullName);

        // Finding length of string.
        String quote = "hello world";
        int length = quote.length();
        System.out.println("The string  quote has " + length + " characters");

        // Finding char at particular position
        char firstChar = quote.charAt(0);
        char fifthChar = quote.charAt(4);

        System.out.println("First character is : "+ firstChar);
        System.out.println("Fifth character is : "+ fifthChar);

        // Comparing Strings.
        String str1 = "Java";
        String str2 = "Java";
        String str3 = new String("Java");
        String str4 = new String("java");

        // here we are comparing "references" (memory address) instead of real value.
        System.out.println("Comparing str1 and str2 using == : "+ (str1 == str2));
        System.out.println("Comparing str1 and str3 using == : "+ (str1 == str3)); /*
        str1 == str3 gives false because str1 and str2 have same address but str3 have
        new and different address. */

        // Now comparing strings using equals() method.
        System.out.println("Comparing str1 and str2 : "+ str1.equals(str2));
        System.out.println("Comparing str1 and str3 : "+ str1.equals(str3)); /* 
        comparision between str1 and str3 will give true because they both have 
        same value ("Java"). */
        System.out.println("Comparing str1 and str4 : "+ str1.equals(str4));

        // To ignore capital or small case we use equalsIgnoreCase.
        System.out.println("Comparing str1 and str4 using equalsIgnoreCase() : "
        + str1.equalsIgnoreCase(str4));

        String animal1 = "Bat";
        String animal2 = "Dog";
        String animal3 = "Cat";

        // Comparision using compareTo() method.
        System.out.println("animal1 and animal2 : "+ animal1.compareTo(animal2)); /* 
        It gives -2 because B come 2 letters before D (This is called comparing 
        string lexicographically) */
        System.out.println("animal2 and animal3 : "+ animal2.compareTo(animal3));
        System.out.println("animal3 and animal1 : "+ animal3.compareTo(animal1));

         // Cutting Strings.
        String phrase = "Programming in Java";
        String word1 = phrase.substring(15);
        String word2 = phrase.substring(0,11);

        System.out.println("Word 1 is : "+ word1);
        System.out.println("Word 2 is : "+ word2);

        // Replacing String or char.
        String newPhrase1 = phrase.replace("Java" , "vs code");
        String newPhrase2 = phrase.replace('a' , 'o');

        System.out.println("Original phrase is : "+ phrase);
        System.out.println("Replacement of String : "+ newPhrase1);
        System.out.println("Replacement of char : "+ newPhrase2);

        // converting into upper and lower cases.
        String upperCase = phrase.toUpperCase();
        String lowerCase = phrase.toLowerCase();
        
        System.out.println("Upper case is : "+ upperCase);
        System.out.println("Lower case is : "+ lowerCase);

        // String format method.
        String name = "SK";
        int age = 20;

        String message = String.format("Hello, %s you are %d years old ", name, age);
        System.out.println("Message is : "+ message);

        double price = 1234.567;
        String formatedPrice = String.format("The price is %.2f ", price);
        System.out.println(formatedPrice);
    }
}

import java.util.Scanner;
public class EmailOperations{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Email Address: ");
        String email=sc.nextLine();
        System.out.println("Length: "+email.length());
        int pos=email.indexOf('@');
        if (pos!=-1){
            String username=email.substring(0, pos);
            String domain=email.substring(pos+1);
            System.out.println("Username: "+username);
            System.out.println("Domain: "+domain);
            if (domain.equalsIgnoreCase("bmsce.ac.in"))
                System.out.println("Belongs to BMSCE");
            else
                System.out.println("Does not belong to BMSCE");
        } else {
            System.out.println("Invalid Email Address");
        }
        System.out.println("Lowercase Email: "+email.toLowerCase());
        System.out.print("Enter Prefix: ");
        String prefix=sc.nextLine();
        if(email.startsWith(prefix))
            System.out.println("Email starts with the given prefix");
        else
            System.out.println("Email does not start with the given prefix");
        if(email.toLowerCase().endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Email does not end with valid domain");
        String updatedEmail = email.replace("bmsce.ac.in","cse.bmsce.ac.in");
        System.out.println("Updated Email: "+updatedEmail);
        System.out.print("Enter sequence to search: ");
        String sequence=sc.nextLine();
        if(email.contains(sequence))
            System.out.println("Email contains the given sequence");
        else
            System.out.println("Email does not contain the given sequence");
        System.out.println("Trimmed Email: "+email.trim());
        System.out.print("Enter another Email Address: ");
        String email2=sc.nextLine();
        if(email.trim().equalsIgnoreCase(email2.trim()))
            System.out.println("Both Email Addresses are Identical");
        else
            System.out.println("Email Addresses are Different");
        sc.close();
    }
}






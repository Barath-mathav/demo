public class validation{
    public static void main (String[] args){
        int age = 20;
        String mail = "samplemail@gmail.com";
        if(age>=18){
            System.out.println("age verified");
            System.out.println("your mail is verified successfully");
            System.out.println("your mail: samplemail@gmail.com has been validates successfully");
        }
        else{
            System.out.println("you are below 18 kindly create the email at or above 18");
        }
    }
}
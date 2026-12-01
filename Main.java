import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        /*
         *1. Write a Java program that accept three numbers from
         *  the user and print the largest number .
         * Notes:
         * - 3 nums from user
         * - print largest
         * */
        System.out.println("Please Enter first number : ");
        int num1 = input.nextInt();

        System.out.println("Please Enter Second number : ");
        int num2 = input.nextInt();

        System.out.println("Please Enter Third number : ");
        int num3 = input.nextInt();

        if (num1 > num2 && num2 > num3) {
            System.out.println("This is largest number : " + num1);

        } else if (num2 > num1 && num1 > num3) {
            System.out.println("This is largest number : " + num2);
        } else {
            System.out.println("This is largest number : " + num3);
        }


        System.out.println("1/-----------------------------");
        /*
        3. Write a Java program that allows the user to enter numbers repeatedly
         until they choose to stop, then displays the total sum of
          all entered numbers.

           Notes:
           - input numZ so use loop
           -choose to stop by press -1
           - create sum to add all total in it start with 0 intial value
           - finally print sum
           */


//        System.out.println("Please enter number : ");
//        int num = input.nextInt();
//        int sum = 0;
        

//        for (int  count =0  ; count >= 0; count++ ) {
//        if ( int num == -1){
//            break;
//
//        } else{
//            sum += num;
//            System.out.println(sum);

//        }
//     }

 System.out.println("3/-----------------------------");
        /*
         4.Write a Java program to determine whether each number in a given array
          is positive or negative.
        -  Original Array:
      [10, -21 , 30, 31, -25]
        Note:
        - make array with given nums
        - make to conditions either it is + or -
        _ of course loop to run the array and check each number
        */
        int [] array = {10, -21, 30, 31, -25};

        for (int num : array){
            if(num >= 0){
                System.out.println(num + " is a positive number ");
            }else {
                System.out.println(num + " is a negative number ");
            }
        }


 System.out.println("4/-----------------------------");
        /*
         5.Write a Java program to find the shortest word in a given array of strings
           - Original Array:
          [“Tuwaiq”, “Bootcamp” , “Student”,”JAVA”]
          Notes:
          - create array as given
          - check array by loop that use .length to know its long then
          -compare by ------------
         */
        String [] arr = {"Tuwaiq", "Bootcamp", "Student", "JAVA"};


//        for(String n : arr) {
//            if (String n ){
//                System.out.println(n);
//            }
//        }
        System.out.println("5/-----------------------------");
         /*
        2. Write a Java program that accept a String and a number from the user,
         then print the character at the given index( the number) .
         Notes:
         -accept num and string from user
         -ask what index want to show its value
         -reach to it and print it
         */
        System.out.println("Please enter String");
        String text = input.nextLine();

//        System.out.println("Please enter number");
//        int number = input.nextInt();

        System.out.println("Please enter String");
        int i = input.nextInt();


//        String password = text + number ;

        System.out.println(text.charAt(i));
        System.out.println("2/-----------------------------");

    }}

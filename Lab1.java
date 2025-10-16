import java.util.Scanner;

public class Lab1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        /* Question 1*/
        System.out.println("Enter two numbers");
        System.out.print("First number");
        int num1 = input.nextInt();
        System.out.print("Second number");
        int num2 = input.nextInt();
        System.out.println( num1 + " + " + num2 + " = " + (num1 + num2) );
        System.out.println( num1 + " - " + num2 + " = " + (num1 - num2) );
        System.out.println( num1 + " * " + num2 + " = " + (num1 * num2) );
        System.out.println( num1 + " / " + num2 + " = " + (num1 / num2) );
        System.out.println( num1 + " mod " + num2 + " = " + (num1 % num2) );

        /* Question 2*/

        System.out.println("Enter a number to calculate it's multiplication table: ");
        int numMultiTable = input.nextInt();
        for (int i =1; i<=10; i++){
            System.out.println( numMultiTable+" * "+ i + " = " + (numMultiTable*i) );
        }

        /* Question 3*/
        System.out.println("Enter a radius to find the circle's area: "); // perimeter = 2 * pie * r, radios = pie *r^2
        double radius = input.nextDouble();
        double area = 3.14 * (radius*radius);
        double perimeter = 2* 3.14 * radius;
        System.out.println("Perimeter is  = " + perimeter);
        System.out.println("Area is = " +  area);

        /* Queston 4*/

        System.out.println("Enter how many numbers to find their avarage: ");
        int howManyNumbers = input.nextInt();
        System.out.println("Enter an integer: ");
        int setOfNumbers = input.nextInt();

        double average = 0;
        for (int i = 1; i<howManyNumbers;i++) {
            average += setOfNumbers;

            System.out.println("Enter an integer: ");
            setOfNumbers = input.nextInt();
        }
        System.out.println("Average is: "+ (average / howManyNumbers));


        /* Queston 5*/

        System.out.println("Is the first two integers equals the third one: ");
        System.out.print("First number: ");
        int firstNum = input.nextInt();
        System.out.print("First number: ");
        int secondNum = input.nextInt();
        System.out.print("First number: ");
        int thirdNum = input.nextInt();

        System.out.println("The result is: " + (firstNum + secondNum == thirdNum));

        input.nextLine();


        /* Question 6*/
        System.out.println("Enter a word to reverse: ");
        String word = input.nextLine();

        System.out.print("Reversed word is: ");
        for (int i =word.length()-1; i>=0; i--){
            System.out.print(word.charAt(i));
        }
        System.out.println("");

        /* Question 7*/

        System.out.println("Enter a number, is it even or odd?");
        int oddOrEvenInput = input.nextInt();
        if(oddOrEvenInput % 2 == 0){
            System.out.println("The number is Even");
        }else{
            System.out.println("The number is Odd");
        }

        /* Question 8*/

        System.out.println("Enter temp in c");
        double tempC = input.nextDouble();
        System.out.println ("Temperature in Fahrenheit is: " + (tempC * 1.8 + 32));

        input.nextLine();

        /* Question 9*/
        System.out.println("Enter a String: ");
        String sentence = input.nextLine().replace(" ","");
        System.out.println("Enter a number: ");
        int sentenceCharAt = input.nextInt();
        System.out.println(sentence.charAt(sentenceCharAt));

        /* Question 10*/

        System.out.println("Enter the Height of a rectangle: ");
        double height = input.nextDouble();
        System.out.println("Enter the Width of a rectangle: ");
        double width = input.nextDouble();
        System.out.println("Area is " +width + " * " + height + " = " + (width*height) );
        System.out.println("Perimeter is " +width + " * " + height + " = " + (2* (width+height)) );

        /* Question 11*/

        System.out.print("Enter first integer: ");
        int fInt = input.nextInt();
        System.out.print("Enter second integer: ");
        int sInt = input.nextInt(); // >, <, >= <=, ==, !=
        if(fInt > sInt){ System.out.println(fInt +" > " + sInt); }else{  System.out.println(fInt +" < " + sInt);}
        if(fInt < sInt){ System.out.println(fInt +" < " + sInt); }else{  System.out.println(fInt +" > " + sInt);}
        if(fInt >= sInt){ System.out.println(fInt +" >=" + sInt); }else{  System.out.println(fInt +" <= " + sInt);}
        if(fInt <= sInt){ System.out.println(fInt +" <= " + sInt); }else{  System.out.println(fInt +" >= " + sInt);}
        if(fInt == sInt){ System.out.println(fInt +" == " + sInt); }else{  System.out.println(fInt +" != " + sInt);}
        if(fInt != sInt){ System.out.println(fInt +" != " + sInt); }else{  System.out.println(fInt +" == " + sInt);}

        /* Question 12*/
        System.out.print("Enter Seconds : ");
        int seconds = input.nextInt();
        int h = seconds/3600;
        int m = seconds/60%60;
        int s = seconds/60%60;

        System.out.println(h +":"+m+":"+s);


        /* Question 13*/

        System.out.print("first number: ");
        int numCompare1 = input.nextInt();
        System.out.print("second number: ");
        int numCompare2 = input.nextInt();
        System.out.print("third number: ");
        int numCompare3 = input.nextInt();
        System.out.print("fourth number: ");
        int numCompare4 = input.nextInt();
        if(numCompare1 == numCompare2 && numCompare1 == numCompare3 && numCompare1 == numCompare4){
            System.out.println("Numbers are equal ");
        }else{
            System.out.println("Numbers are Not equal! ");
        }

        /* Question 14*/

        System.out.print("enter number to check it: ");
        int is = input.nextInt();

        if(is == 0){
            System.out.println("Number is zero");
        }else if(is < 0){
            System.out.println("Number is Negative");
        }else{
            System.out.println("Number is positive");
        }

        /* Question 15*/

        System.out.println("Enter numbers (-1 to exit): ");
        int numberSet = input.nextInt();
        int positiveC = 0;
        int negativeC = 0;

        while(true){

            if (numberSet >= 0){
                positiveC++;
            }else if(numberSet < -1) {
                negativeC++;
            }else{
                break;
            }
            System.out.println("Enter numbers (-1 to exit): ");
            numberSet = input.nextInt();
        }
        System.out.println(positiveC +" Positives");
        System.out.println(negativeC +" negatives");


        /* Question 16*/
        System.out.println("Enter number to reverse: ");
        int intToReverse = input.nextInt();
        String ReversedInt = ""+intToReverse;
        System.out.print("Reversed intiger is: ");
        for (int i =ReversedInt.length()-1; i>=0; i--){
            System.out.print(ReversedInt.charAt(i));
        }
        System.out.println("");

        /* Question 17 */
        System.out.println("input numbers (0 to exit) ");
        int isSmallOrBig = input.nextInt();
        int largest =0;
        int smallest = isSmallOrBig;


        while (true){

            if(isSmallOrBig > largest){
                largest = isSmallOrBig;
            }
            if(isSmallOrBig < smallest ){
                smallest = isSmallOrBig;
            }

            System.out.print("do you want to add another number? (1=yes 2=no) ");
            int contin = input.nextInt();
            if(contin == 2){
                break;
            }

            System.out.println("input numbers (0 to exit) ");
            isSmallOrBig = input.nextInt();
        }

        System.out.println("Largest is "+ largest);
        System.out.println("Largest is "+ smallest);

        input.nextInt();
        /* Question 18 */

        System.out.println("Enter sentence to count its letter: ");
        String word2 = input.nextLine().toLowerCase();
        System.out.println("Enter letter to count it: ");
        String letter = input.nextLine().toLowerCase();;
        int wordC = 0;
        int chr = 0;
        for (int i=0; i<word2.length(); i++){

            if (word2.charAt(i) == letter.charAt(chr))
            {
                wordC++;
            }
        }
        System.out.println("number of"+ letter +" is "+wordC);


    }
    }

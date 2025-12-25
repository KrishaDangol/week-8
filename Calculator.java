
/**
 * Write a description of class Calculator here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Calculator
{
    // Instance method
    // <access modifier><method-type><return-type><method-name>(para or no para)
    
    //void + no parameters
    public void displayInfo(){
        System.out.println("Welcome to calculator app.");
    }
    
    //void retuen type + parameter
    public void add(int a, int b) //formal parameters
    {
        System.out.println("The sum of two numbers are: "+(a+b));
    }
    
    public void add(int a, int b, int c){
        System.out.println("The sum of three numbers are: "+(a+b+c));
    }
    
    //return type + no parameters
    
    public int getFixedNumber(){
        return 10;
    }
    
    //return type + parameters
    
    public int multiply(int a, int b){
        return a * b;
    }
    
    //static --> return type+ parameters
    
    public static int square(int a){
        return a*a;
    }
}
/*
 * This is a test class for the Factorial class.
To find the factorial of the given number
*
* 5 = 5*4*3*2*1  {    0 -> +ve numbers  --> 10 , 15 , 20 --> digits { 1 --> 8bit  --> 256 } range of a data type
* Array --> int[25]-->{shelf} --> [8bit][][][][][][][][][][][
* edge cases -->
* 0! = 1
* -ve numbers are not allowed
--- How to organize the data
*  Algorithm -->
* 1. Take the input number
* 2. Check if the number is negative
* 3. If the number is negative, return an error message
* 4. If the number is 0, return 1
* 5. If the number is positive, calculate the factorial
* 6. Return the factorial
--------------------------------------------------------------
* stack --> Space Complexity --> increased it
* Naive Algorithms  -->
* --- Recursive function to write factorial
* recursiveFactorial(int n)       [n]*[n-1]*[n-1-1]*[n-1-1-1]
* {
*   if(num<0)
*       return -1;
*   else if(num==0)
*       return 1;
*   else
*       return num*recursiveFactorial(num-1);
* }
*
* c, c++,java,C# --> statically typed language
* python, R, javascript --> dynamically typed  n=10 integer
Data type for this  --> {int, long} --> (4byte, 8byte).. (8byte, 16byte) (double,float) --> store floating point numbers -- 3.5 -->  {No}
........
* Compiler and interpreter -->
* Compiler --> translate the code into machine code
* Interpreter --> execute the code line by line
--------------------------------------------------------
* ------------------------------------------------------
*
* [[smaller]] --> wrapping autoboxing , unboxing {smaller to bigger a problem-- breaking /overflowing the space
* int n = 4;
* float f = 3.5;
* float prod = n*1.0f;
* A bigger data type is overpowered by the smaller one --> autoboxing
 */



public class TestingFactorial {
    public static void main(String[] args) {
        int num = 5;
        long factorial=1;
        for (int i = 1; i < num; i++){
            factorial = factorial * i; //explicit casting , implicit --> compiler
    }
        System.out.println(factorial);

    }

// byte, boolean,char,{int,long},{float, double} --> String -- ASCII Values



}

//

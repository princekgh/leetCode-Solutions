package tests;

import problems.arrays.RomanToInteger;

public class TestRomanToInteger {
    public static void main(String[] args) {
        RomanToInteger rti = new RomanToInteger();

        TestUtils.assertEquals(3, rti.romanToInt("III"), "romanToInt III");
        TestUtils.assertEquals(58, rti.romanToInt("LVIII"), "romanToInt LVIII");
        TestUtils.assertEquals(1994, rti.romanToInt("MCMXCIV"), "romanToInt MCMXCIV");
        TestUtils.assertEquals(4, rti.romanToInt("IV"), "romanToInt IV");
        TestUtils.assertEquals(9, rti.romanToInt("IX"), "romanToInt IX");

        System.out.println("TestRomanToInteger: OK");
    }
}

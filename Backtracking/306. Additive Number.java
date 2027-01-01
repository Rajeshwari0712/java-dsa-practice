/*
Think of BigInteger as Java's long, but without the usual fixed-size limitation. It's used when you need to perform calculations with integers that are too large for int or long.
*/


import java.util.*;
import java.math.BigInteger;

class Solution {

    private boolean isAdditive(BigInteger num1, BigInteger num2, String s) {

        if(s.length() == 0)
            return true;

        for(int i = 0; i < s.length(); i++) {

            String n = s.substring(0, i+1);

            if(n.charAt(0) == '0' && n.length() > 1)
                break;

            BigInteger num3 = new BigInteger(n);

            if(num3.equals(num1.add(num2))) {
                if(isAdditive(num2, num3, s.substring(i+1)))
                    return true;
            }
        }

        return false;
    }

    public boolean isAdditiveNumber(String num) {

        for(int i = 0; i < num.length()-2; i++) {

            String first = num.substring(0, i+1);

            if(first.charAt(0) == '0' && first.length() > 1)
                break;

            BigInteger num1 = new BigInteger(first);

            for(int j = i+1; j < num.length()-1; j++) {

                String second = num.substring(i+1, j+1);

                if(second.charAt(0) == '0' && second.length() > 1)
                    break;

                BigInteger num2 = new BigInteger(second);

                if(isAdditive(num1, num2, num.substring(j+1)))
                    return true;
            }
        }

        return false;
    }
}

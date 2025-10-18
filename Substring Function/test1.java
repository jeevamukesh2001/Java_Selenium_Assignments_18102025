package string;

import java.util.regex.*;
import java.util.*;

public class test1 {
    public static void main(String[] args) {
        String girish = "The cost of 12 tickets is Rs.4800.00";
        String hari = "The cost of 6 tickets is Rs.2400.00";
        String afzal = "The cost of 13 tickets is Rs.1200.00";
        extract(girish);
    }
    
    public static void extract(String str) {
    	int wordCount = 0;
        int start = 0;
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == ' ' || i == str.length()-1) {
                wordCount++;
                int end = (i == str.length()-1) ? i + 1 : i;
                if (wordCount == 4) {
                    System.out.println("4th word : " + str.substring(start, end));
                }
                if (wordCount == 7) {
                    System.out.println("7th word : " + str.substring(start, end));
                }
                start = i + 1;
            }
        }
        int pos=0, k=0, c=0;
    	while(pos!=-1) {
    		pos=str.indexOf(" ",k);
    		c+=1;
    		if(c==4) System.out.println("4th word : "+str.substring(k,pos));
    		if(c==7) System.out.println("7th word : "+str.substring(k));
    		k=pos+1;
    	}
    }
}
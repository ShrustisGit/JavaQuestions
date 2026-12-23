package JavaQuestions.Strings;

import java.util.Scanner;

public class Countvowels {
    public static void main(String[] args) {
        System.out.println("Countvowels");
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine().toLowerCase();
        int vowel=0;
        int consonants =0;
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch >='a' && ch <='z'){
                if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                    vowel++;
                }
                else{
                    consonants++;
                }
            }
        }
        System.out.println("Vowel"+vowel);
        System.out.println("Consonants"+consonants);
    }
}

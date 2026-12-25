package JavaQuestions.Strings;

public class FindNonRepeatingChar {
    public static void main(String[] args) {
        System.out.println("FindNonRepeatingChar");
        String str="abcdabcee";
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            int count=0;
            for(int j=0;j<str.length();j++){
                if(ch == str.charAt(j)){
                    count++;
                }
            }
            if(count == 1){
                System.out.println("Non Repeating char is = "+ ch);
            }
        }
    }
}

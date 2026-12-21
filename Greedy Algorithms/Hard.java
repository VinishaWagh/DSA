public class Hard {
    public static boolean isValid(String s){
        int low = 0;
        int high = 0;

        int i = 0;
        while(i < s.length()){
            char ch = s.charAt(i);
            if(ch == '('){
                low++;
                high++;
            }
            else if(ch == ')'){
                low--;
                high--;
            }
            else{
                low--;
                high++;
            }

            if(high < 0) return false;
            low = Math.max(low, 0);
            i++;
        }
        return (low == 0);
    }
    public static void main(String args[]){
        String s = "(*))"; 
        System.out.println(isValid(s));
    }
}

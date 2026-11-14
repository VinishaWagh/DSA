public class test{
    public static void main(String[] args){
        String word = "substitution";
        String abbr = "12";
        System.out.println(validAbbr(word, abbr));
    }
    public static boolean validAbbr(String word, String abbr){
        int i = 0, j = 0;
        while(i < word.length() && j < abbr.length()){
            if(word.charAt(i) != abbr.charAt(j)){
                if(Character.isAlphabetic(abbr.charAt(j))){
                    return false;
                }
                else{
                    int num = 0;               
                    if(abbr.charAt(j) == '0'){
                        return false;
                    }
                    while((j < abbr.length() && abbr.charAt(j) >= '0' && abbr.charAt(j) <= '9')  ){  
                        int curr = abbr.charAt((j)) - '0';
                        num = num*10 + curr;
                        j++;
                    }
                    i += num;
                }
            }
            else{
                i++;
                j++;
            }
        }
        return i == word.length() && j == abbr.length();
    }
}
// """
// i = 0, j = 0;
// word.length() = 20
// abbr.length() = 7

// i < 20 && j < 7
// word(0) = i
// abbr(0) = i
// i = 1, j = 1
// word(1) = "n"
// abbr(1) = "1"
// if(abbr(1) isAlphabetic) == false
// num = 0;
// curr = 1
// num = 1
// j++;
// """;



// "internationalization" 
// "i12iz4n"

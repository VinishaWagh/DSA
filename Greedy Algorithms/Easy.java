import java.util.*;
public class Easy {
    public static int findMaximumCookieStudents(int[] Student, int[] Cookie) {
        Arrays.sort(Student);
        Arrays.sort(Cookie);

        int maximumCount = 0;
        int i = 0, j = 0;
        while(i < Student.length && j < Cookie.length){
            if(Student[i] <= Cookie[j]){
                maximumCount++;
                i++;
                j++;
            }
            else{
                j++;
            }
        }
        return maximumCount;
    }
    public static void main(String args[]){
        int Student[] = {1, 2};
        int Cookie[] = {1, 2, 3};
        System.out.println(findMaximumCookieStudents(Student, Cookie));
    }
}

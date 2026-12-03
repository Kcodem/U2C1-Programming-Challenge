public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/
        //PROBLEM HERE
        /* test: dorms
        length of dorms is 5
        change the length string to 4.
        as long as i is smaller or equal to 4, then add 2 to i but also: 
        add a string of 0, 1: d
        2, 3: r
        4, 5: s
        newStr is "" plus d plus r plus s
        remove spaces?
        */
    public Solution() {}

    public String everyOtherChar(String str) {
        String newStr = "";
        int lengthStr = str.length();
        lengthStr = lengthStr - 1;
        //if length is 7, then it checks if its 5 or lower before continuing with the for statement
        for (int i = 0; i <= lengthStr; i = i + 2){
            int nextI = i + 1;
            String testYuh = str.substring(i, nextI);
            if (testYuh.equals(" ")) {
                newStr = newStr;
            } else {
                newStr = newStr + str.substring(i, nextI);
            }
        }
        return newStr;
    }

    public int halvingSteps(int num) {
        int count = 0;
        while (num > 1){ //has to be greater than 1
        num = num/2;
        count = count + 1;
        }        
        return count;
    }

    public double factorial(int num) {
        int result = 1;
        for (int a = num; a > 0; a--) { //starts at 5, as long as a is larger than 0, keeps going
            result = result * a;
        }
        return result;
    }

    public String rightTriangle(int rows, String symbol) {
        String Rsymbol = "";
        String newLine_String = "\n";
        String RTresult_String = "";
        for (int row = 0; row < rows; row++) {
            Rsymbol = Rsymbol + symbol;
            RTresult_String = RTresult_String + Rsymbol + newLine_String;
        }
        return RTresult_String;
    }


public static void main(String[] args) {
    Solution s = new Solution();
    System.out.println(s.everyOtherChar("Computer"));   // Cmue
}

}


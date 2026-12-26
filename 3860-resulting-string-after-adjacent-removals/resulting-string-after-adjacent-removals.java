class Solution {

    // TC = O(n) as every element visits at most 2 times 
    // SC = O(n)
    public String resultingString(String s) {
        StringBuilder result = new StringBuilder(); //use as stack
        for(char c : s.toCharArray()) {
            if(result.length() > 0) {
                int num1 = (int)result.charAt(result.length()-1); //ascii value of char 1
                int num2 = (int)c; //ascii value of char 2

                //check wrap up a and z using diff 25 as a is 97 and z is 122 in ascii so diff is 25 and others all diff is 1
                if(Math.abs(num1-num2) == 25 || Math.abs(num1-num2) == 1) { 
                    result.deleteCharAt(result.length()-1); 
                }else {
                    result.append(c);
                }
            }else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
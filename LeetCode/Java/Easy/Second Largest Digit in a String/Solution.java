class Solution {
    public int secondHighest(String s) {
        int largest=-1;
        int sec=-1;
        for(int i=0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int num=s.charAt(i)-'0';
                if(num>largest){
                    sec=largest;
                    largest=num;
                }
                else if(num<largest && num>sec){
                    sec=num;
                }
            }
        }
        return sec;
        
    }
}
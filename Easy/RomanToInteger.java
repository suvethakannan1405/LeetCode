class Solution {
    public int romanToInt(String s) {
       int sum=0;
       for(int i=0;i<s.length();i++){
        int a=value(s.charAt(i));
        if(i+1<s.length()&&a<value(s.charAt(i+1))){
            sum-=a;
        }else{
            sum+=a;
        }
       } 
       return sum;
    }
    public int value(char ch){
        if(ch=='I') return 1;
        if(ch=='V') return 5;
        if(ch=='X') return 10;
        if(ch=='L') return 50;
        if(ch=='C') return 100;
        if(ch=='D') return 500;
        return 1000;
    }
}
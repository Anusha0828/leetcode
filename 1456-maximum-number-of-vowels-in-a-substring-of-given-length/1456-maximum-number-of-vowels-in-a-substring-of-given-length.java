class Solution {
    public int maxVowels(String s, int k) {
        // int maxCount=Integer.MIN_VALUE;
        // for(int i=0;i<s.length()-k;i++){
        //     int count=0;
        //     for(int j=i;j<i+k;j++){
        //         char ch=s.charAt(j);
        //         if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
        //             count++;
        //         }
        //     }
        //     maxCount=Math.max(count,maxCount);
        // }
        // return maxCount;
        int count=0;
        for(int i=0;i<k;i++){
            char ch=s.charAt(i);
             if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u'){
                     count++;
            }
        }
        int maxCount=count;
        for(int i=k;i<s.length();i++){
            char ch1=s.charAt(i);
             if(ch1=='a' || ch1=='e' || ch1=='i' || ch1=='o' || ch1=='u'){
                     count++;
            }
            char oldchar=s.charAt(i-k);
            if(oldchar=='a' || oldchar=='e' || oldchar=='i' || oldchar=='o' || oldchar=='u'){
                     count--;
            }
            maxCount = Math.max(maxCount, count);

        }
        return maxCount;
        
    }
}
import java.util.*;
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> freq= new HashMap<>();
        for(int n:nums){
            if (freq.containsKey(n)){
                freq.put(n,freq.get(n)+1);
            }else{
                freq.put(n,1);
            }
        }
        for(int n:nums){
            if(freq.get(n)>nums.length/2)
                return n;
        }
        return 0;
    }
}
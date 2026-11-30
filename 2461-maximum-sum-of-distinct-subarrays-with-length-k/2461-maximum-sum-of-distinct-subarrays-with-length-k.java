class Solution {
    public long maximumSubarraySum(int[] nums, int k) {

        int i = 0 ; 
        long sum = 0 ; 
        long max = 0 ; 

        HashMap<Integer , Integer > map = new HashMap<>() ; 

        for(int j = 0 ; j< nums.length ; j++ ){

            map.put(nums[j] , map.getOrDefault(nums[j] , 0)+1) ; 
            sum = sum + nums[j] ; 

            while(  map.get(nums[j]) > 1 || j-i +1 > k){
                map.put(nums[i] , map.get(nums[i])-1) ;

                if(map.get(nums[i]) == 0){
                    map.remove(nums[i]) ; 
                }
                sum = sum - nums[i] ;
                i++ ; 
            }

            if(j-i+1 == k){
                
                max= Math.max(sum , max) ; 
            
            }
        }

        
return max ; 
    }
}
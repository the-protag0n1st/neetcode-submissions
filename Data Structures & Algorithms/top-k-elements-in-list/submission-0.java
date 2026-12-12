class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> mp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(!(mp.containsKey(nums[i]))){
                mp.put(nums[i],1);
            }
            else{
                int cnt=mp.get(nums[i]);
                cnt++;
                mp.put(nums[i],cnt);
            }
        }
        int[] arr=new int[k];
        
        int c=0;
        while(k>0){
            int maxn=nums[0];
        int maxf=0;
            for(int key:mp.keySet()){
                if(mp.get(key)>maxf){
                    maxn=key;
                    maxf=mp.get(key);
                }
            }
            arr[c++]=maxn;
            mp.remove(maxn);
            k--;
        }
        return arr;
    }
}

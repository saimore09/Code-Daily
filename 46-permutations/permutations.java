class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> list = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        generate(nums , used , list , result);
        return result;
    }
    public void generate(int[] nums , boolean[] used , List<Integer> list , List<List<Integer>> result){
        if(list.size() == nums.length){
            result.add(new ArrayList<>(list));
            return;
        }
        for(int i = 0 ; i < nums.length ; i++){
            if(!used[i]){
                list.add(nums[i]);
                used[i] = true;
                generate(nums , used , list , result);
                used[i] = false;
                list.remove(list.size()-1);
            }
        }
    }
}
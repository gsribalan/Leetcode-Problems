class Solution {
    public void combination(int [] arr,int ind,int target,List<Integer>ans,List<List<Integer>>result){
        if(target<0)return;
        if(target==0){
            result.add(new LinkedList<>(ans));
            //System.out.println(result);
            return;
        }
        for(int i=ind;i<arr.length;i++){
            ans.add(arr[i]);
            combination(arr,i,target-arr[i],ans,result);
            ans.removeLast();
        }
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
            List<List<Integer>>result=new ArrayList<>();
            List<Integer>ans=new ArrayList<>();        
            combination(candidates,0,target,ans,result);
            return result;
    }
}
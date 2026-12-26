class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer>set=new TreeSet<>();
        for(int i :bulbs){
            if(set.contains(i))set.remove(i);
            else set.add(i);
        }
        return new ArrayList<>(set);
    }
}
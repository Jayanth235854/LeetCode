class Solution {
    public int minSetSize(int[] arr) {
        Map<Integer,Integer> hm=new HashMap<>();
        int n=arr.length;
        for(int i:arr){
            hm.put(i,hm.getOrDefault(i,0)+1);
        }
        int count=0,size=0;
        List<Integer> ls=new ArrayList<>();
        for(int a:hm.values()){
            ls.add(a);
        }
        Collections.sort(ls);
        for(int i=ls.size()-1;count<n/2 && i>=0;i--){
            count+=ls.get(i);
            size++;
        }
        return size;
    }
}
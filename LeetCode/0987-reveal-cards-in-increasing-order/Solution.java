class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Arrays.sort(deck);
        int n=deck.length;
        int []ans=new int[n];
        Queue<Integer>q=new LinkedList<>();
        for(int i=0;i<n;i++){
            q.add(i);
        }
        for(int id:deck){
           ans[q.poll()]=id;
           if(!q.isEmpty())
           q.offer(q.poll());
        }
        return ans;
    }
}
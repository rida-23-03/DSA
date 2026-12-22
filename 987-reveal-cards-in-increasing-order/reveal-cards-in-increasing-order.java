class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        Deque<Integer> dq=new ArrayDeque<>();
        Arrays.sort(deck);
        for(int i=deck.length-1;i>=0;i--){
            if(!dq.isEmpty()){
                dq.addFirst(dq.removeLast());
            }
            dq.addFirst(deck[i]);
        }
        int[] ans=new int[deck.length];
        for(int i=0;i<deck.length;i++){
            ans[i]=dq.removeFirst();
        }
        return ans;
    }
}
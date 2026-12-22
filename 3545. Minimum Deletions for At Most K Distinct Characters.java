class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[128];
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            if(freq[s.charAt(i)] == 0){
                count++;
            }
            freq[s.charAt(i)]++;
        }

        if(count <= k) return 0;

        int deletions = count - k;
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
        for(int i = 0; i < 128; i++){
            if(freq[i] != 0){
                pq.offer(freq[i]);
            }
            if(pq.size() > deletions) pq.poll();
        }

        int ans = 0;
        while(!pq.isEmpty()) ans += pq.poll();

        return ans;
    }
}   
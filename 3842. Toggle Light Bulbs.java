class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int max = bulbs.get(0);
        for(int num : bulbs){
            max = Math.max(max, num);
        }

        boolean[] track =  new boolean[max + 1];

        for(int i = 0; i < bulbs.size(); i++){
            track[bulbs.get(i)] = !track[bulbs.get(i)];
        }

        List<Integer> ans = new ArrayList<>();
        for(int i = 0; i <= max; i++){
            if(track[i]) ans.add(i);
        }

        return ans;
    }
}
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>();
        boolean[] ans = new boolean[101];
        for(int i : bulbs){
            ans[i] = !ans[i];
        }
        for(int i=1;i<=100;i++){
            if(ans[i] == true)
                list.add(i);
        }
        return list;

    }
}

// class Solution {
//     public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
//         List<Integer> list = new ArrayList<>();
//         HashSet<Integer> set = new HashSet<>();
//         for(int i=0;i<bulbs.size();i++){
//             if(!set.contains(bulbs.get(i))){
//                 list.add(bulbs.get(i));
//                 set.add(bulbs.get(i));
//             }
//             else{
//                 list.remove(bulbs.get(i));
//                 set.remove(bulbs.get(i));
//             }
//         }
//         if(list.size()!=0) Collections.sort(list);
//         return list;
//     }
// }


//link :- https://leetcode.com/problems/toggle-light-bulbs/description/?envType=daily-question&envId=2026-12-26
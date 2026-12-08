class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer , Integer> map = new HashMap<>();

        for(int num : nums){
            map.put(num , map.getOrDefault(num , 0) + 1);
        }

        ArrayList<Integer>[] buckets = new ArrayList[nums.length +1];

         for (Map.Entry<Integer, Integer> entry : map.entrySet()) {

            int num = entry.getKey();
            int freq = entry.getValue();

            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }

            buckets[freq].add(num);
        }


        int[] res = new int[k];
        int idx = 0;

        for(int i = buckets.length - 1 ; i >= 1 ; i--){
            if(buckets[i] != null && !buckets[i].isEmpty()){
                for(int num : buckets[i]){
                    res[idx++] = num;
                }
            }
            if(idx == k){
                return res;
            }
        }

        return res;
    }
    }
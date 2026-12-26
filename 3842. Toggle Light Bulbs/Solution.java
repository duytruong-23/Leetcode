import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> result = new ArrayList<>();
        Map<Integer, Boolean> map = new TreeMap<>();

        for (int element : bulbs) {
            if (map.containsKey(element)) {
                Boolean state = !map.get(element);
                map.put(element, state);
            } else {
                map.put(element, false);
            }
        }

        for (int element : map.keySet()) {
            if (!map.get(element)) {
                result.add(element);
            }
        }

        return result;
    }

    public List<Integer> toggleLightBulbs2(List<Integer> bulbs) {
        boolean[] bucket = new boolean[101];
        List<Integer> result = new ArrayList<>();

        for (int el : bulbs) {
            bucket[el] = !bucket[el];
        }

        for (int i = 0; i < bucket.length; i++) {
            if (bucket[i]) {
                result.add(i);
            }
        }

        return result;
    }
}
class Solution {
    public String encode(List<String> strs) {
        StringBuilder res = new StringBuilder();

        for (String s : strs) {
            res.append(s.length()).append(',');
        }
        res.append('#');

        for (String str : strs) {
            res.append(str);
        }

        return res.toString();
    }

    public List<String> decode(String str) {
        List<String> res = new ArrayList<>();

        if(str.isEmpty()) return res;

        List<Integer> sizes = new ArrayList<>();

        int i = 0;
        while (str.charAt(i) != '#') {

            int comma = str.indexOf(',', i);
            sizes.add(Integer.parseInt(str.substring(i, comma)));
            i = comma + 1;
        }

        i++;

        for (int size : sizes) {
            res.add(str.substring(i, i + size));
            i += size;
        }

        return res;
    }
}

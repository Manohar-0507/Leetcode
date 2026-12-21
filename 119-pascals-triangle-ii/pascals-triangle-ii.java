class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> l = new ArrayList<>();
        long row=rowIndex;
        long col=1;
        l.add(1);
        while(row>0)
        {
            l.add((int)(l.get(l.size()-1)*row/col));
            row--;
            col++;
        }
        return l;
    }
}
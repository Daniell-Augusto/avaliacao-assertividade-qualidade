class OrderedStream {

    private String[] data;
    private int pointer;

    public OrderedStream(int n) {
        data = new String[n + 1];
        pointer = 1;
    }
    
    public List<String> insert(int idKey, String value) {
        data[idKey] = value;
        List<String> result = new ArrayList<>();
        while (pointer < data.length && data[pointer] != null) {
            result.add(data[pointer]);
            pointer++;
        }
        return result;
    }
}

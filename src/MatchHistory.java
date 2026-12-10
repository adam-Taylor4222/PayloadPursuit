public class MatchHistory {

    // Dynamic array stores completed matches without
    // using the Java Collections Framework.
    private MatchRecord[] records = new MatchRecord[10];

    private int size = 0;

    public void add(MatchRecord record) {

        if (size == records.length) {
            resize();
        }

        records[size] = record;
        size++;
    }

    // Doubles capacity when the match history becomes full.
    private void resize() {

        MatchRecord[] newArray =
                new MatchRecord[records.length * 2];

        for (int i = 0; i < size; i++) {

            newArray[i] = records[i];
        }

        records = newArray;
    }

    public MatchRecord get(int index) {

        if (index < 0 || index >= size) {

            throw new IndexOutOfBoundsException(
                    "Invalid match index.");
        }

        return records[index];
    }

    public int size() {
        return size;
    }
}

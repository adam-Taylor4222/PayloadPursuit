public class PlayerList {

    // Dynamic array used for the PlayerLlist
    private Player[] players = new Player[10];

    private int size = 0;

    // Adds a player and expands the array when necessary.
    public void add(Player player) {

        if (size == players.length) {
            resize();
        }

        players[size] = player;
        size++;
    }
    // Array doubles in size when full

    private void resize() {

        Player[] newArray = new Player[players.length * 2];

        for (int i = 0; i < size; i++) {
            newArray[i] = players[i];
        }

        players = newArray;
    }

    // Retrieves a player using their array index.
    public Player get(int index) {

        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Invalid player index.");
        }

        return players[index];
    }

    public int size() {
        return size;
    }

    // Creates a separate array so sorting does not alter the order of players
    public Player[] toArray() {

        Player[] copy = new Player[size];

        for (int i = 0; i < size; i++) {
            copy[i] = players[i];
        }

        return copy;
    }
}

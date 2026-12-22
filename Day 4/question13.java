static String getChangeString(int tickPrice, int amount) {
    int change = amount - tickPrice;
    int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
    StringJoiner sj = new StringJoiner(" | ");

    for (int note : denominations) {
        if (change >= note) {
            sj.add(note + "x" + (change / note));
            change %= note;
        }
        if (change == 0) {
            break;
        }
    }
    return sj.toString();
}
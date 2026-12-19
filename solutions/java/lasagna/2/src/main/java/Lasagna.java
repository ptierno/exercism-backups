public class Lasagna {
    public int expectedMinutesInOven() {
        return 40;
    }

    public int remainingMinutesInOven(int current) {
        int total = this.expectedMinutesInOven();
        return total - current;
    }

    public int preparationTimeInMinutes(int layers) {
        return layers * 2;
    }

    public int totalTimeInMinutes(int layers, int current) {
        return this.preparationTimeInMinutes(layers) + current;
    }
}

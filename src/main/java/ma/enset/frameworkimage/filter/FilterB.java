package ma.enset.frameworkimage.filter;

public class FilterB implements FilterStrategy {

    @Override
    public int[] applyFilter(int[] data) {
        int[] result = new int[data.length];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[i] * 2;
        }
        return result;
    }
}

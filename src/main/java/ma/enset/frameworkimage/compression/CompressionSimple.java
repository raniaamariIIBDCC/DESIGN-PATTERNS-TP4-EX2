package ma.enset.frameworkimage.compression;

public class CompressionSimple extends CompressionTemplate {

    @Override
    protected int[] appliquerCompression(int[] data) {
        int[] result = new int[data.length / 2];
        for (int i = 0; i < data.length; i++) {
            result[i] = data[i];
        }
        return result;
    }
}

package ma.enset.frameworkimage.compression;

public abstract class CompressionTemplate {

    public final int[] compresser(int[] data) {
        preTraitement();
        int[] result = appliquerCompression(data);
        postTraitement();
        return result;
    }

    protected void preTraitement() {
        System.out.println("Pré-traitement");
    }
    protected void postTraitement() {
        System.out.println("Post-traitement");
    }

    protected  abstract int[] appliquerCompression(int[] data);
}

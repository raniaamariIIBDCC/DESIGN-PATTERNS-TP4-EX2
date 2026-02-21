package ma.enset.frameworkimage.core;

import ma.enset.frameworkimage.compression.CompressionTemplate;
import ma.enset.frameworkimage.filter.FilterStrategy;

import javax.print.attribute.standard.Compression;

public class ImageProcessor {

    private FilterStrategy filterStrategy;
    private CompressionTemplate compression;

    public void setFilterStrategy(FilterStrategy filterStrategy){
        this.filterStrategy = filterStrategy;
    }

    public void setCompression(CompressionTemplate compressionTemplate){
        this.compressionTemplate = compressionTemplate;
    }

    public int[] filter(int[] data){
        return filterStrategy.applyFilter(data);
    }

    public int[] compresser(int[] data) {
        return compression.compresser(data);
    }
}

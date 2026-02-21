package ma.enset.frameworkimage;

import ma.enset.frameworkimage.adapter.FilterAdapter;
import ma.enset.frameworkimage.compression.CompressionSimple;
import ma.enset.frameworkimage.core.ImageProcessor;
import ma.enset.frameworkimage.filter.FilterA;

import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
       int[] image = {10,20,30,40,50,60};

        ImageProcessor processor = new ImageProcessor();

        //Strategy dynamique
        processor.setFilterStrategy(new FilterA());
        image = processor.filter(image);
        System.out.println(Arrays.toString(image));

        //Adapter
        processor.setFilterStrategy(new FilterAdapter());
        image = processor.filter(image);
        System.out.println(Arrays.toString(image));

        //Template Method
        processor.setCompression(new CompressionSimple());
        image = processor.compresser(image);
        System.out.println(Arrays.toString(image));
    }
}
package ma.enset.frameworkimage.adapter;

import ma.enset.frameworkimage.filter.FilterStrategy;

public class FilterAdapter implements FilterStrategy {

    private ImplNonStandard impl = new ImplNonStandard();

    @Override
    public int[] applyFilter(int[] data) {
        return impl.appliquerFiltre("OLD_FILTER", data);
    }
}

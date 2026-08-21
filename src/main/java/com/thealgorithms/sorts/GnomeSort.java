package com.thealgorithms.sorts;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Implementation of gnome sort
 *
 * @author Podshivalov Nikita (https://github.com/nikitap492)
 * @since 2018-04-10
 */
public class GnomeSort implements SortAlgorithm {
private static final Logger log = LoggerFactory.getLogger(GnomeSort.class);

    @Override
    public <T extends Comparable<T>> T[] sort(final T[] array) {
		log.debug(">>> Entering sort(array={})", array);
        int i = 1;
        int j = 2;
        while (i < array.length) {
            if (SortUtils.less(array[i - 1], array[i])) {
                i = j++;
            } else {
                SortUtils.swap(array, i - 1, i);
                if (--i == 0) {
                    i = j++;
                }
            }
        }

		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }
}

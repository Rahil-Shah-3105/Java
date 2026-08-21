package com.thealgorithms.sorts;

import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Library Sort (also known as Gapped Insertion Sort) maintains a sparse
 * working array with gaps distributed between elements, so that most
 * insertions land directly in an empty gap without shifting anything.
 * Elements are inserted in rounds that double in size (1, 2, 4, 8, ...);
 * after each round the array is rebalanced so gaps are spread out evenly
 * again for the next round.
 * Time Complexity: O(n log n) expected, O(n^2) worst case if gaps collapse
 * Space Complexity: O(n)
 *
 * @see <a href="https://en.wikipedia.org/wiki/Library_sort">
 *     Wikipedia: Library Sort</a>
 * @author Vraj Prajapati (@Rosander0)
 */
public final class LibrarySort {
private static final Logger log = LoggerFactory.getLogger(LibrarySort.class);

    private static final int GAP_FACTOR = 2;

    private LibrarySort() {
		log.debug(">>> Entering LibrarySort()");
        // Utility class
		log.debug("<<< Exiting LibrarySort()");
    }

    /**
     * Sorts an array using the Library Sort algorithm.
     *
     * @param array the array to sort (must not be null)
     * @return the sorted array
     * @throws IllegalArgumentException if {@code array} is {@code null}
     */
    public static int[] sort(final int[] array) {
		log.debug(">>> Entering sort(array={})", array);
        if (array == null) {
			log.warn("Throwing IllegalArgumentException from sort(array={})", array);
            throw new IllegalArgumentException("Input array must not be null.");
        }
        if (array.length <= 1) {
            return array;
        }

        final int n = array.length;
        final int capacity = GAP_FACTOR * n;
        final int[] data = new int[capacity];
        final boolean[] occupied = new boolean[capacity];

        final int mid = capacity / 2;
        data[mid] = array[0];
        occupied[mid] = true;

        int filled = 1;
        int nextToInsert = 1;
        int round = 0;
        while (nextToInsert < n) {
            final int roundSize = Math.min(1 << round, n - nextToInsert);
			log.debug("sort(array={}): roundSize → {}", array, roundSize);
            for (int i = 0; i < roundSize; i++) {
                insert(data, occupied, array[nextToInsert + i]);
                filled++;
            }
            nextToInsert += roundSize;
            round++;
            if (nextToInsert < n) {
                rebalance(data, occupied, filled);
            }
        }

        int idx = 0;
        for (int i = 0; i < capacity; i++) {
            if (occupied[i]) {
                array[idx++] = data[i];
            }
        }
		log.debug("<<< Exiting sort(array={})", array);
        return array;
    }

    /**
     * Inserts {@code value} into the gapped array, placing it directly in an
     * empty gap when possible, otherwise shifting toward the nearest gap.
     */
    private static void insert(final int[] data, final boolean[] occupied, final int value) {
		log.debug(">>> Entering insert(data={},occupied={},value={})", data, occupied, value);
        final int pos = findInsertionIndex(data, occupied, value);
        if (pos >= data.length) {
			log.debug("insert(data={},occupied={},value={}): pos → {}", data, occupied, value, pos);
            insertAtEnd(data, occupied, value);
            return;
        }

        if (!occupied[pos]) {
            data[pos] = value;
            occupied[pos] = true;
            return;
        }

        int right = pos;
        while (right < data.length && occupied[right]) {
            right++;
        }
        int left = pos - 1;
        while (left >= 0 && occupied[left]) {
            left--;
        }

        final boolean canGoRight = right < data.length;
        final boolean canGoLeft = left >= 0;

        if (canGoRight && (!canGoLeft || (right - pos) <= (pos - left))) {
            // Shift data[pos, right) one slot to the right, opening a gap at pos.
            // occupied[pos] is untouched by the copy and was already true.
            System.arraycopy(data, pos, data, pos + 1, right - pos);
            occupied[right] = true;
            data[pos] = value;
        } else if (canGoLeft) {
            // Shift data[left + 1, pos) one slot to the left, opening a gap at pos - 1.
            // occupied[pos - 1] is untouched by the copy and was already true.
            System.arraycopy(data, left + 1, data, left, pos - 1 - left);
            occupied[left] = true;
            data[pos - 1] = value;
        } else {
            // Unreachable in practice: canGoRight and canGoLeft can only both be false if
            // every slot in this capacity-2n array is occupied, but at most n elements are
            // ever present at once. Kept as a defensive guard against that invariant breaking.
			log.warn("Throwing IllegalStateException from insert(data={},occupied={},value={})", data, occupied, value);
		log.debug("<<< Exiting insert(data={},occupied={},value={})", data, occupied, value);
            throw new IllegalStateException("No gap available for insertion; rebalance too infrequent.");
        }
    }

    /**
     * Handles insertion of a new global maximum, which must land after every
     * currently occupied slot. Since there is no room to its right, this
     * shifts occupied slots left into the nearest gap instead.
     */
    private static void insertAtEnd(final int[] data, final boolean[] occupied, final int value) {
		log.debug(">>> Entering insertAtEnd(data={},occupied={},value={})", data, occupied, value);
        final int last = data.length - 1;
        // occupied[last] is unreachable as false here: insertAtEnd() is only called when
        // findInsertionIndex() returns data.length, which requires data[last] to already be
        // occupied. Kept as a defensive guard in case that invariant is ever broken.
        if (!occupied[last]) {
            data[last] = value;
            occupied[last] = true;
            return;
        }
        int left = last - 1;
        while (left >= 0 && occupied[left]) {
            left--;
        }
        // left < 0 is unreachable in practice: at most n elements ever occupy this
        // capacity-2n array, so fewer than half the slots left of `last` can be filled,
        // guaranteeing a gap exists before the scan reaches index -1.
        if (left < 0) {
			log.warn("Throwing IllegalStateException from insertAtEnd(data={},occupied={},value={})", data, occupied, value);
            throw new IllegalStateException("No gap available for insertion; rebalance too infrequent.");
        }
        // Shift data[left + 1, last] one slot to the left, opening a gap at last.
        // occupied[last] is untouched by the copy and was already true.
        System.arraycopy(data, left + 1, data, left, last - left);
        occupied[left] = true;
        data[last] = value;
		log.debug("<<< Exiting insertAtEnd(data={},occupied={},value={})", data, occupied, value);
    }

    /**
     * Finds the leftmost index at which {@code value} can be inserted so
     * that occupied slots remain sorted. Empty slots are compared using the
     * value of the nearest occupied slot at or after them, which is a
     * monotonic function of index and therefore safe to binary search over.
     */
    private static int findInsertionIndex(final int[] data, final boolean[] occupied, final int value) {
		log.debug(">>> Entering findInsertionIndex(data={},occupied={},value={})", data, occupied, value);
        int lo = 0;
        int hi = data.length;
		log.debug("findInsertionIndex(data={},occupied={},value={}): hi → {}", data, occupied, value, hi);
		log.debug("findInsertionIndex(data={},occupied={},value={}): lo → {}", data, occupied, value, lo);
        while (lo < hi) {
            final int mid = lo + (hi - lo) / 2;
			log.debug("findInsertionIndex(data={},occupied={},value={}): mid → {}", data, occupied, value, mid);
            final int probe = nearestOccupiedValueAtOrAfter(data, occupied, mid);
			log.debug("findInsertionIndex(data={},occupied={},value={}): probe → {}", data, occupied, value, probe);
            if (probe != Integer.MAX_VALUE && probe <= value) {
                lo = mid + 1;
            } else {
                hi = mid;
            }
        }
		log.debug("<<< Exiting findInsertionIndex(data={},occupied={},value={})", data, occupied, value);
        return lo;
    }

    private static int nearestOccupiedValueAtOrAfter(final int[] data, final boolean[] occupied, final int index) {
		log.debug(">>> Entering nearestOccupiedValueAtOrAfter(data={},occupied={},index={})", data, occupied, index);
        for (int i = index; i < data.length; i++) {
            if (occupied[i]) {
                return data[i];
            }
        }
		log.debug("<<< Exiting nearestOccupiedValueAtOrAfter(data={},occupied={},index={})", data, occupied, index);
        return Integer.MAX_VALUE;
    }

    /**
     * Redistributes the {@code filled} occupied elements evenly across the
     * full capacity of {@code data}, restoring uniform gaps between them.
     */
    private static void rebalance(final int[] data, final boolean[] occupied, final int filled) {
		log.debug(">>> Entering rebalance(data={},occupied={},filled={})", data, occupied, filled);
        final int capacity = data.length;
        final int[] temp = new int[filled];
        int idx = 0;
        for (int i = 0; i < capacity; i++) {
            if (occupied[i]) {
                temp[idx++] = data[i];
            }
        }
        Arrays.fill(occupied, false);
        for (int k = 0; k < filled; k++) {
            final int pos = (int) ((long) k * capacity / filled);
			log.debug("rebalance(data={},occupied={},filled={}): pos → {}", data, occupied, filled, pos);
            data[pos] = temp[k];
            occupied[pos] = true;
        }
		log.debug("<<< Exiting rebalance(data={},occupied={},filled={})", data, occupied, filled);
    }
}

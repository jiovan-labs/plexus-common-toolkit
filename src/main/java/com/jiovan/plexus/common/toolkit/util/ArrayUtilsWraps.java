/*
 * Copyright (c) 2016 Jiovan Ltd. All rights reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.jiovan.plexus.common.toolkit.util;


import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.BooleanUtils;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;


/**
 * Utilities for {@link org.apache.commons.lang3.ArrayUtils}
 *
 * @author David Hsing
 *
 * @see org.apache.commons.lang3.ArrayUtils
 */
@SuppressWarnings({"unused", "BooleanMethodIsAlwaysInverted", "UnusedReturnValue"})
public abstract class ArrayUtilsWraps {
    public static final CharSequence[] EMPTY_CHAR_SEQUENCE_ARRAY = new CharSequence[0];

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable boolean[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable byte[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable char[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable double[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean allEmpty(@Nullable float[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable int[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable long[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    public static boolean allEmpty(@Nullable short[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether all the given arrays are empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if all arrays are empty; false otherwise
     */
    @SafeVarargs
    public static <E> boolean allEmpty(@Nullable E[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).allMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable boolean[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable byte[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean anyEmpty(@Nullable char[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable double[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable float[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable int[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable long[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    public static boolean anyEmpty(@Nullable short[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Checks whether any of the given arrays is empty.
     *
     * A missing array or a null array is treated as empty.
     *
     * @param arrays The source arrays
     *
     * @return true if any array is empty; false otherwise
     */
    @SafeVarargs
    public static <E> boolean anyEmpty(@Nullable E[]... arrays) {
        return isEmpty(arrays) || Arrays.stream(arrays).anyMatch(ArrayUtilsWraps::isEmpty);
    }

    /**
     * Converts the given items to a list.
     *
     * Returns null when no items are provided. The list is unmodifiable by default.
     *
     * @param items The items to include
     *
     * @return a list containing the items, or null when no items are provided
     */
    @Nullable
    @SafeVarargs
    public static <E> List<E> asList(@Nullable E... items) {
        return asList(false, items);
    }

    /**
     * Converts the given items to a list.
     *
     * Returns null when no items are provided. The list is unmodifiable by default.
     *
     * @param modifiable Whether the returned collection is modifiable
     * @param items The items to include
     *
     * @return a list containing the items, or null when no items are provided
     */
    @Nullable
    @SafeVarargs
    public static <E> List<E> asList(boolean modifiable, @Nullable E... items) {
        if (isEmpty(items)) {
            return null;
        }
        List<E> result = Arrays.asList(items);
        return modifiable ? new ArrayList<>(result) : Collections.unmodifiableList(result);
    }

    /**
     * Converts the given items to a set.
     *
     * Returns null when no items are provided. The set is unmodifiable by default.
     *
     * @param items The items to include
     *
     * @return a set containing the items, or null when no items are provided
     */
    @Nullable
    @SafeVarargs
    public static <E> Set<E> asSet(@Nullable E... items) {
        return asSet(false, items);
    }

    /**
     * Converts the given items to a set.
     *
     * Returns null when no items are provided. The set is unmodifiable by default.
     *
     * @param modifiable Whether the returned collection is modifiable
     * @param items The items to include
     *
     * @return a set containing the items, or null when no items are provided
     */
    @Nullable
    @SafeVarargs
    public static <E> Set<E> asSet(boolean modifiable, @Nullable E... items) {
        if (isEmpty(items)) {
            return null;
        }
        Set<E> result = new LinkedHashSet<>(Arrays.asList(items));
        return modifiable ? result : Collections.unmodifiableSet(result);
    }

    /**
     * Casts the given source array to the expected component type.
     *
     * Returns null when the source array is empty or the expected type is unavailable.
     *
     * @param sources The source array
     * @param expectType The expected component type
     *
     * @return an array of the expected component type, or null when the cast cannot be performed
     */
    @Nullable
    @SuppressWarnings("unchecked")
    public static <E> E[] castAs(@Nullable Object[] sources, @Nullable Class<E> expectType) {
        if (isEmpty(sources) || expectType == null || expectType == Void.class) {
            return null;
        }
        E[] result = (E[]) Array.newInstance(expectType, ArrayUtils.getLength(sources));
        forEachIndexed(sources, (index, source) -> result[index] = ObjectUtilsWraps.castAs(source, expectType));
        return isEmpty(result) ? null : result;
    }

    /**
     * Checks whether any element contains the given sequence.
     *
     * An empty input array or an empty sequence always evaluates to false.
     *
     * @param sequences The character sequences to search
     * @param sequence The character sequence to search for or compare
     *
     * @return true if an element contains the sequence; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean containsString(@Nullable CharSequence[] sequences, @Nullable CharSequence sequence) {
        return ArrayUtils.isNotEmpty(sequences) && StringUtils.isNotEmpty(sequence) && Arrays.stream(sequences).anyMatch(item -> StringUtilsWraps.contains(item, sequence));
    }

    /**
     * Checks whether any element contains the given sequence, ignoring case.
     *
     * An empty input array or an empty sequence always evaluates to false.
     *
     * @param sequences The character sequences to search
     * @param sequence The character sequence to search for or compare
     *
     * @return true if an element contains the sequence; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean containsStringIgnoreCase(@Nullable CharSequence[] sequences, @Nullable CharSequence sequence) {
        return ArrayUtils.isNotEmpty(sequences) && StringUtils.isNotEmpty(sequence) && Arrays.stream(sequences).anyMatch(item -> StringUtilsWraps.containsIgnoreCase(item, sequence));
    }

    /**
     * Checks whether any element equals the given sequence.
     *
     * An empty input array or an empty sequence always evaluates to false.
     *
     * @param sequences The character sequences to search
     * @param sequence The character sequence to search for or compare
     *
     * @return true if an element equals the sequence; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean equalsString(@Nullable CharSequence[] sequences, @Nullable CharSequence sequence) {
        return ArrayUtils.isNotEmpty(sequences) && StringUtils.isNotEmpty(sequence) && Arrays.stream(sequences).anyMatch(item -> StringUtilsWraps.equals(item, sequence));
    }

    /**
     * Checks whether any element equals the given sequence, ignoring case.
     *
     * An empty input array or an empty sequence always evaluates to false.
     *
     * @param sequences The character sequences to search
     * @param sequence The character sequence to search for or compare
     *
     * @return true if an element equals the sequence; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean equalsStringIgnoreCase(@Nullable CharSequence[] sequences, @Nullable CharSequence sequence) {
        return ArrayUtils.isNotEmpty(sequences) && StringUtils.isNotEmpty(sequence) && Arrays.stream(sequences).anyMatch(item -> StringUtilsWraps.equalsIgnoreCase(item, sequence));
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable boolean[] array, @Nullable Consumer<Boolean> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable boolean[] array, @Nullable Consumer<Boolean> action, @Nullable Predicate<Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (boolean item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable byte[] array, @Nullable Consumer<Byte> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable byte[] array, @Nullable Consumer<Byte> action, @Nullable Predicate<Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (byte item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable char[] array, @Nullable Consumer<Character> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable char[] array, @Nullable Consumer<Character> action, @Nullable Predicate<Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (char item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable double[] array, @Nullable Consumer<Double> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable double[] array, @Nullable Consumer<Double> action, @Nullable Predicate<Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (double item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable float[] array, @Nullable Consumer<Float> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable float[] array, @Nullable Consumer<Float> action, @Nullable Predicate<Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (float item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable int[] array, @Nullable Consumer<Integer> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable int[] array, @Nullable Consumer<Integer> action, @Nullable Predicate<Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (int item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable long[] array, @Nullable Consumer<Long> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable long[] array, @Nullable Consumer<Long> action, @Nullable Predicate<Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (long item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEach(@Nullable short[] array, @Nullable Consumer<Short> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEach(@Nullable short[] array, @Nullable Consumer<Short> action, @Nullable Predicate<Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (short item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void forEach(@Nullable E[] array, @Nullable Consumer<? super E> action) {
        forEach(array, action, null);
    }

    /**
     * Performs an action for each element of the array.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void forEach(@Nullable E[] array, @Nullable Consumer<? super E> action, @Nullable Predicate<? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (E item : array) {
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable boolean[] array, @Nullable Function<Boolean, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable boolean[] array, @Nullable Function<Boolean, Boolean> action, @Nullable Predicate<Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (boolean item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable byte[] array, @Nullable Function<Byte, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable byte[] array, @Nullable Function<Byte, Boolean> action, @Nullable Predicate<Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (byte item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable char[] array, @Nullable Function<Character, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable char[] array, @Nullable Function<Character, Boolean> action, @Nullable Predicate<Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (char item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable double[] array, @Nullable Function<Double, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable double[] array, @Nullable Function<Double, Boolean> action, @Nullable Predicate<Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (double item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable float[] array, @Nullable Function<Float, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable float[] array, @Nullable Function<Float, Boolean> action, @Nullable Predicate<Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (float item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable int[] array, @Nullable Function<Integer, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable int[] array, @Nullable Function<Integer, Boolean> action, @Nullable Predicate<Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (int item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable long[] array, @Nullable Function<Long, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    public static void forEachBreakable(@Nullable long[] array, @Nullable Function<Long, Boolean> action, @Nullable Predicate<Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (long item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachBreakable(@Nullable short[] array, @Nullable Function<Short, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachBreakable(@Nullable short[] array, @Nullable Function<Short, Boolean> action, @Nullable Predicate<Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (short item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void forEachBreakable(@Nullable E[] array, @Nullable Function<? super E, Boolean> action) {
        forEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void forEachBreakable(@Nullable E[] array, @Nullable Function<? super E, Boolean> action, @Nullable Predicate<? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        for (E item : array) {
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Boolean forEachTailed(@Nullable boolean[] array, @Nullable Consumer<Boolean> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Byte forEachTailed(@Nullable byte[] array, @Nullable Consumer<Byte> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Character forEachTailed(@Nullable char[] array, @Nullable Consumer<Character> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Double forEachTailed(@Nullable double[] array, @Nullable Consumer<Double> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Float forEachTailed(@Nullable float[] array, @Nullable Consumer<Float> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Integer forEachTailed(@Nullable int[] array, @Nullable Consumer<Integer> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Long forEachTailed(@Nullable long[] array, @Nullable Consumer<Long> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Short forEachTailed(@Nullable short[] array, @Nullable Consumer<Short> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> E forEachTailed(@Nullable E[] array, @Nullable Consumer<? super E> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable boolean[] array, @Nullable BiConsumer<Integer, Boolean> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable boolean[] array, @Nullable BiConsumer<Integer, Boolean> action, @Nullable BiPredicate<Integer, Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (boolean item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable byte[] array, @Nullable BiConsumer<Integer, Byte> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable byte[] array, @Nullable BiConsumer<Integer, Byte> action, @Nullable BiPredicate<Integer, Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (byte item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable char[] array, @Nullable BiConsumer<Integer, Character> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable char[] array, @Nullable BiConsumer<Integer, Character> action, @Nullable BiPredicate<Integer, Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (char item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable double[] array, @Nullable BiConsumer<Integer, Double> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable double[] array, @Nullable BiConsumer<Integer, Double> action, @Nullable BiPredicate<Integer, Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (double item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable float[] array, @Nullable BiConsumer<Integer, Float> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable float[] array, @Nullable BiConsumer<Integer, Float> action, @Nullable BiPredicate<Integer, Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (float item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable int[] array, @Nullable BiConsumer<Integer, Integer> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable int[] array, @Nullable BiConsumer<Integer, Integer> action, @Nullable BiPredicate<Integer, Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (int item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable long[] array, @Nullable BiConsumer<Integer, Long> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable long[] array, @Nullable BiConsumer<Integer, Long> action, @Nullable BiPredicate<Integer, Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (long item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexed(@Nullable short[] array, @Nullable BiConsumer<Integer, Short> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexed(@Nullable short[] array, @Nullable BiConsumer<Integer, Short> action, @Nullable BiPredicate<Integer, Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (short item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an action for each element together with its index.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void forEachIndexed(@Nullable E[] array, @Nullable BiConsumer<Integer, ? super E> action) {
        forEachIndexed(array, action, null);
    }

    /**
     * @see org.apache.commons.collections4.IteratorUtils#forEach
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void forEachIndexed(@Nullable E[] array, @Nullable BiConsumer<Integer, ? super E> action, @Nullable BiPredicate<Integer, ? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (E item : array) {
            if (filter == null || filter.test(index, item)) {
                action.accept(index, item);
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable boolean[] array, @Nullable BiFunction<Integer, Boolean, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable boolean[] array, @Nullable BiFunction<Integer, Boolean, Boolean> action, @Nullable BiPredicate<Integer, Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (boolean item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable byte[] array, @Nullable BiFunction<Integer, Byte, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable byte[] array, @Nullable BiFunction<Integer, Byte, Boolean> action, @Nullable BiPredicate<Integer, Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (byte item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable char[] array, @Nullable BiFunction<Integer, Character, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable char[] array, @Nullable BiFunction<Integer, Character, Boolean> action, @Nullable BiPredicate<Integer, Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (char item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable double[] array, @Nullable BiFunction<Integer, Double, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable double[] array, @Nullable BiFunction<Integer, Double, Boolean> action, @Nullable BiPredicate<Integer, Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (double item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable float[] array, @Nullable BiFunction<Integer, Float, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable float[] array, @Nullable BiFunction<Integer, Float, Boolean> action, @Nullable BiPredicate<Integer, Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (float item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable int[] array, @Nullable BiFunction<Integer, Integer, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable int[] array, @Nullable BiFunction<Integer, Integer, Boolean> action, @Nullable BiPredicate<Integer, Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (int item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable long[] array, @Nullable BiFunction<Integer, Long, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable long[] array, @Nullable BiFunction<Integer, Long, Boolean> action, @Nullable BiPredicate<Integer, Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (long item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachIndexedBreakable(@Nullable short[] array, @Nullable BiFunction<Integer, Short, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachIndexedBreakable(@Nullable short[] array, @Nullable BiFunction<Integer, Short, Boolean> action, @Nullable BiPredicate<Integer, Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (short item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void forEachIndexedBreakable(@Nullable E[] array, @Nullable BiFunction<Integer, ? super E, Boolean> action) {
        forEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void forEachIndexedBreakable(@Nullable E[] array, @Nullable BiFunction<Integer, ? super E, Boolean> action, @Nullable BiPredicate<Integer, ? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int index = 0;
        for (E item : array) {
            if ((filter == null || filter.test(index, item)) && BooleanUtils.isNotTrue(action.apply(index, item))) {
                break;
            }
            index++;
        }
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Boolean forEachIndexedTailed(@Nullable boolean[] array, @Nullable BiConsumer<Integer, Boolean> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Byte forEachIndexedTailed(@Nullable byte[] array, @Nullable BiConsumer<Integer, Byte> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Character forEachIndexedTailed(@Nullable char[] array, @Nullable BiConsumer<Integer, Character> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Double forEachIndexedTailed(@Nullable double[] array, @Nullable BiConsumer<Integer, Double> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Float forEachIndexedTailed(@Nullable float[] array, @Nullable BiConsumer<Integer, Float> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Integer forEachIndexedTailed(@Nullable int[] array, @Nullable BiConsumer<Integer, Integer> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Long forEachIndexedTailed(@Nullable long[] array, @Nullable BiConsumer<Integer, Long> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Short forEachIndexedTailed(@Nullable short[] array, @Nullable BiConsumer<Integer, Short> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Performs an indexed action for all elements except the last one.
     *
     * The last element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the last element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> E forEachIndexedTailed(@Nullable E[] array, @Nullable BiConsumer<Integer, ? super E> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, array[i]);
        }
        return array[length - 1];
    }

    /**
     * Returns the component type of the given array.
     *
     * The type is inferred from the first non-null element when the value is not an object array.
     *
     * @param array The source array
     *
     * @return the component type, or null when it cannot be determined
     */
    @Nullable
    public static Class<?> getComponentType(@Nullable Object array) {
        if (!ObjectUtilsWraps.isArray(array)) {
            return null;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length; i++) {
            Object item = Array.get(array, i);
            if (item != null) {
                return item.getClass();
            }
        }
        return null;
    }

    /**
     * Returns the component type of the given array.
     *
     * The type is inferred from the first non-null element when the value is not an object array.
     *
     * @param array The source array
     *
     * @return the component type, or null when it cannot be determined
     */
    @Nullable
    public static Class<?> getComponentType(@Nullable Object[] array) {
        return (array == null) ? null : array.getClass().getComponentType();
    }

    /**
     * Returns the first element of the array.
     *
     * @param array The source array
     *
     * @return the first element, or null when the array is empty
     */
    @Nullable
    public static <E> E getFirst(@Nullable E[] array) {
        return isEmpty(array) ? null : ArrayUtils.get(array, 0);
    }

    /**
     * Returns the first element of the array.
     *
     * @param array The source array
     * @param defaultValue The value to use when the element is unavailable
     *
     * @return the first element, or null when the array is empty
     */
    @Nullable
    public static <E> E getFirst(@Nullable E[] array, @Nullable E defaultValue) {
        return isEmpty(array) ? null : ArrayUtils.get(array, 0, defaultValue);
    }

    /**
     * Returns the last element of the array.
     *
     * @param array The source array
     *
     * @return the last element, or null when the array is empty
     */
    @Nullable
    public static <E> E getLast(@Nullable E[] array) {
        return isEmpty(array) ? null : ArrayUtils.get(array, ArrayUtils.getLength(array) - 1);
    }

    /**
     * Returns the last element of the array.
     *
     * @param array The source array
     * @param defaultValue The value to use when the element is unavailable
     *
     * @return the last element, or null when the array is empty
     */
    @Nullable
    public static <E> E getLast(@Nullable E[] array, @Nullable E defaultValue) {
        return isEmpty(array) ? null : ArrayUtils.get(array, ArrayUtils.getLength(array) - 1, defaultValue);
    }

    /**
     * Returns the length of the given array.
     *
     * A value that is not an array is treated as having length zero.
     *
     * @param array The source array
     *
     * @return the array length, or zero when the value is not an array
     */
    public static int getLength(@Nullable Object array) {
        return ObjectUtilsWraps.isArray(array) ? Array.getLength(array) : 0;
    }

    /**
     * Returns the indexes of elements that match the given predicate.
     *
     * @param array The source array
     * @param filter The predicate used to filter elements
     *
     * @return an array of matched indexes, or null when there is no match
     */
    @Nullable
    public static <E> int[] getMatchedIndexes(@Nullable E[] array, @Nullable Predicate<? super E> filter) {
        List<Integer> indexes = getMatchedIndexesToList(array, filter);
        if (indexes == null || indexes.isEmpty()) {
            return null;
        }
        return ArrayUtils.toPrimitive(indexes.toArray(ArrayUtils.EMPTY_INTEGER_OBJECT_ARRAY));
    }

    /**
     * Returns the indexes of elements that match the given predicate.
     *
     * @param array The source array
     * @param filter The predicate used to filter elements
     *
     * @return a list of matched indexes, or null when there is no match
     */
    @Nullable
    public static <E> List<Integer> getMatchedIndexesToList(@Nullable E[] array, @Nullable Predicate<? super E> filter) {
        if (isEmpty(array) || filter == null) {
            return null;
        }
        List<Integer> result = new ArrayList<>();
        forEachIndexed(array, (index, item) -> {
            if (filter.test(item)) {
                result.add(index);
            }
        });
        return result.isEmpty() ? null : result;
    }

    /**
     * Tests whether an array of primitive booleans is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable boolean[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive bytes is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable byte[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive chars is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable char[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive doubles is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable double[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive floats is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable float[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive ints is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable int[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive longs is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable long[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive shorts is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable short[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of Objects is empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is empty or {@code null}
     */
    public static boolean isEmpty(@Nullable Object[] array) {
        return array == null || array.length == 0;
    }

    /**
     * Tests whether an array of primitive booleans is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable boolean[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive bytes is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable byte[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive chars is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable char[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive doubles is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable double[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive floats is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable float[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive ints is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable int[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive longs is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable long[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of primitive shorts is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable short[] array) {
        return !isEmpty(array);
    }

    /**
     * Tests whether an array of Objects is not empty or {@code null}.
     *
     * @param array  the array to test
     *
     * @return {@code true} if the array is not empty or {@code null}
     */
    public static boolean isNotEmpty(@Nullable Object[] array) {
        return !isEmpty(array);
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable boolean[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable byte[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable char[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable double[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable float[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable int[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable long[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifEmpty(@Nullable short[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void ifEmpty(@Nullable E[] array, @Nullable Runnable action) {
        if (isEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable boolean[] array, @Nullable Runnable absentAction, @Nullable Consumer<boolean[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable byte[] array, @Nullable Runnable absentAction, @Nullable Consumer<byte[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable char[] array, @Nullable Runnable absentAction, @Nullable Consumer<char[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable double[] array, @Nullable Runnable absentAction, @Nullable Consumer<double[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable float[] array, @Nullable Runnable absentAction, @Nullable Consumer<float[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable int[] array, @Nullable Runnable absentAction, @Nullable Consumer<int[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable long[] array, @Nullable Runnable absentAction, @Nullable Consumer<long[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static void ifEmptyOrElse(@Nullable short[] array, @Nullable Runnable absentAction, @Nullable Consumer<short[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs one of two actions depending on whether the array is empty.
     *
     * The absent action runs for an empty array; otherwise the present action runs.
     *
     * @param array The source array
     * @param absentAction The action to run when the array is empty
     * @param presentAction The action to run when the array is not empty
     */
    public static <E> void ifEmptyOrElse(@Nullable E[] array, @Nullable Runnable absentAction, @Nullable Consumer<E[]> presentAction) {
        if (isEmpty(array)) {
            if (absentAction != null) {
                absentAction.run();
            }
        } else {
            if (presentAction != null) {
                presentAction.accept(array);
            }
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable boolean[] array, @Nullable Consumer<boolean[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable byte[] array, @Nullable Consumer<byte[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable char[] array, @Nullable Consumer<char[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable double[] array, @Nullable Consumer<double[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable float[] array, @Nullable Consumer<float[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable int[] array, @Nullable Consumer<int[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable long[] array, @Nullable Consumer<long[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable short[] array, @Nullable Consumer<short[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void ifNotEmpty(@Nullable E[] array, @Nullable Consumer<E[]> action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.accept(array);
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable boolean[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable byte[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable char[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable double[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable float[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable int[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable long[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void ifNotEmpty(@Nullable short[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Runs an action when the array is not empty.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void ifNotEmpty(@Nullable E[] array, @Nullable Runnable action) {
        if (ArrayUtils.isNotEmpty(array) && action != null) {
            action.run();
        }
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable boolean[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable byte[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable char[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable double[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable float[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable int[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable long[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static boolean isDistinct(@Nullable short[] array) {
        return isDistinct(ArrayUtils.toObject(array), false);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     *
     * @return true when all elements are distinct; false otherwise
     */
    public static <E> boolean isDistinct(@Nullable E[] array) {
        return isDistinct(array, true);
    }

    /**
     * Checks whether all elements of the array are distinct.
     *
     * Object-array overloads can ignore null elements.
     *
     * @param array The source array
     * @param ignoreNull Whether null elements are ignored
     *
     * @return true when all elements are distinct; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> boolean isDistinct(@Nullable E[] array, boolean ignoreNull) {
        if (isEmpty(array)) {
            return false;
        }
        if (ignoreNull) {
            List<E> list = Arrays.stream(array).filter(Objects::nonNull).collect(Collectors.toList());
            Set<E> set = new LinkedHashSet<>(list);
            return CollectionPlainWraps.isSameSize(list, set);
        } else {
            Set<E> set = new LinkedHashSet<>(Arrays.asList(array));
            return ArrayUtils.getLength(array) == CollectionPlainWraps.size(set);
        }
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable boolean[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable byte[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable char[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable double[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable float[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable int[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable long[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether the index is within the bounds of the array.
     *
     * @param array The source array
     * @param index The index to check
     *
     * @return true when the index is valid; false otherwise
     */
    public static boolean isIndexBound(@Nullable short[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * @see org.apache.commons.lang3.ArrayUtils#isArrayIndexValid
     */
    public static <E> boolean isIndexBound(@Nullable E[] array, int index) {
        return index >= 0 && index < ArrayUtils.getLength(array);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable boolean[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable byte[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable char[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable double[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable float[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable int[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable long[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean isSameLength(@Nullable short[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether all the given arrays have the same length.
     *
     * At least two arrays are required.
     *
     * @param arrays The source arrays
     *
     * @return true when all arrays have the same length; false otherwise
     */
    @SafeVarargs
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> boolean isSameLength(@Nullable E[]... arrays) {
        if (ArrayUtils.getLength(arrays) < 2) {
            return false;
        }
        int length = ArrayUtils.getLength(ArrayUtils.get(arrays, 0));
        return Arrays.stream(arrays).skip(1L).allMatch(item -> ArrayUtils.getLength(item) == length);
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable boolean[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable byte[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable char[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable double[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable float[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable int[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable long[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static boolean isSingleton(@Nullable short[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains exactly one element.
     *
     * @param array The source array
     *
     * @return true when the array contains exactly one element; false otherwise
     */
    public static <E> boolean isSingleton(@Nullable E[] array) {
        return ArrayUtils.getLength(array) == 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable boolean[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable byte[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable char[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable double[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable float[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable int[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable long[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static boolean isMultitude(@Nullable short[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Checks whether the array contains more than one element.
     *
     * @param array The source array
     *
     * @return true when the array contains more than one element; false otherwise
     */
    public static <E> boolean isMultitude(@Nullable E[] array) {
        return ArrayUtils.getLength(array) > 1;
    }

    /**
     * Returns the greatest length among the given arrays.
     *
     * @param arrays The source arrays
     *
     * @return the greatest array length, or zero when no arrays are provided
     */
    @SafeVarargs
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> int maxLength(@Nullable E[]... arrays) {
        return isEmpty(arrays) ? 0 : Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).max().orElse(0);
    }

    /**
     * Returns the total length of the given arrays.
     *
     * @param arrays The source arrays
     *
     * @return the combined length of all arrays
     */
    @SafeVarargs
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> int sumLength(@Nullable E[]... arrays) {
        return isEmpty(arrays) ? 0 : Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
    }

    /**
     * Returns a new array created with the specified component type of the source array and length
     *
     * @param array The source array
     * @param length The length of the new array
     *
     * @return a new array created with the specified component type of the source array and length
     *
     * @throws java.lang.IllegalArgumentException if the number of dimensions of the requested array instance exceed 255
     */
    @Nullable
    @SuppressWarnings("unchecked")
    public static <E> E[] newInstance(@Nullable E[] array, int length) throws IllegalArgumentException {
        if (array == null || length < 0) {
            return null;
        }
        Class<?> clazz = array.getClass().getComponentType();
        if (clazz == null || clazz == Void.class) {
            return null;
        }
        return (E[]) Array.newInstance(clazz, length);
    }

    /**
     * Creates a new array without throwing array creation errors.
     *
     * Returns null when the array cannot be created.
     *
     * @param array The source array
     * @param length The length of the new array
     *
     * @return a new array of the same component type, or null when creation fails
     */
    @Nullable
    public static <E> E[] newInstanceQuietly(@Nullable E[] array, int length) {
        try {
            return newInstance(array, length);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static boolean[] nullIfEmpty(@Nullable boolean[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static byte[] nullIfEmpty(@Nullable byte[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static char[] nullIfEmpty(@Nullable char[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static double[] nullIfEmpty(@Nullable double[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static float[] nullIfEmpty(@Nullable float[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static int[] nullIfEmpty(@Nullable int[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static long[] nullIfEmpty(@Nullable long[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static short[] nullIfEmpty(@Nullable short[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Returns null when the array is empty.
     *
     * The original array is returned unchanged when it is not empty.
     *
     * @param array The source array
     *
     * @return the array, or null when it is empty
     */
    @Nullable
    public static <E> E[] nullIfEmpty(@Nullable E[] array) {
        return isEmpty(array) ? null : array;
    }

    /**
     * Removes all elements that match the given predicate.
     *
     * @param array The source array
     * @param filter The predicate used to filter elements
     *
     * @return an array without matching elements, or the original array when there is no match
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> E[] removeIf(@Nullable E[] array, @Nullable Predicate<? super E> filter) {
        int[] indexes = getMatchedIndexes(array, filter);
        if (isEmpty(indexes)) {
            return array;
        }
        return ArrayUtils.removeAll(array, indexes);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable boolean[] array, @Nullable Consumer<Boolean> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable boolean[] array, @Nullable Consumer<Boolean> action, @Nullable Predicate<Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable byte[] array, @Nullable Consumer<Byte> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable byte[] array, @Nullable Consumer<Byte> action, @Nullable Predicate<Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable char[] array, @Nullable Consumer<Character> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable char[] array, @Nullable Consumer<Character> action, @Nullable Predicate<Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable double[] array, @Nullable Consumer<Double> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable double[] array, @Nullable Consumer<Double> action, @Nullable Predicate<Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable float[] array, @Nullable Consumer<Float> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable float[] array, @Nullable Consumer<Float> action, @Nullable Predicate<Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable int[] array, @Nullable Consumer<Integer> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable int[] array, @Nullable Consumer<Integer> action, @Nullable Predicate<Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable long[] array, @Nullable Consumer<Long> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable long[] array, @Nullable Consumer<Long> action, @Nullable Predicate<Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEach(@Nullable short[] array, @Nullable Consumer<Short> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEach(@Nullable short[] array, @Nullable Consumer<Short> action, @Nullable Predicate<Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void reverseForEach(@Nullable E[] array, @Nullable Consumer<? super E> action) {
        reverseForEach(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order.
     *
     * When a filter is provided, the action is applied only to matching elements.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void reverseForEach(@Nullable E[] array, @Nullable Consumer<? super E> action, @Nullable Predicate<? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(array[i])) {
                action.accept(array[i]);
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable boolean[] array, @Nullable Function<Boolean, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable boolean[] array, @Nullable Function<Boolean, Boolean> action, @Nullable Predicate<Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable byte[] array, @Nullable Function<Byte, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable byte[] array, @Nullable Function<Byte, Boolean> action, @Nullable Predicate<Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable char[] array, @Nullable Function<Character, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable char[] array, @Nullable Function<Character, Boolean> action, @Nullable Predicate<Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable double[] array, @Nullable Function<Double, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable double[] array, @Nullable Function<Double, Boolean> action, @Nullable Predicate<Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable float[] array, @Nullable Function<Float, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable float[] array, @Nullable Function<Float, Boolean> action, @Nullable Predicate<Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable int[] array, @Nullable Function<Integer, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable int[] array, @Nullable Function<Integer, Boolean> action, @Nullable Predicate<Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable long[] array, @Nullable Function<Long, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable long[] array, @Nullable Function<Long, Boolean> action, @Nullable Predicate<Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachBreakable(@Nullable short[] array, @Nullable Function<Short, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachBreakable(@Nullable short[] array, @Nullable Function<Short, Boolean> action, @Nullable Predicate<Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void reverseForEachBreakable(@Nullable E[] array, @Nullable Function<? super E, Boolean> action) {
        reverseForEachBreakable(array, action, null);
    }

    /**
     * Performs an action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void reverseForEachBreakable(@Nullable E[] array, @Nullable Function<? super E, Boolean> action, @Nullable Predicate<? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(array[i])) && BooleanUtils.isNotTrue(action.apply(array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Boolean reverseForEachHeaded(@Nullable boolean[] array, @Nullable Consumer<Boolean> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Byte reverseForEachHeaded(@Nullable byte[] array, @Nullable Consumer<Byte> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Character reverseForEachHeaded(@Nullable char[] array, @Nullable Consumer<Character> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Double reverseForEachHeaded(@Nullable double[] array, @Nullable Consumer<Double> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Float reverseForEachHeaded(@Nullable float[] array, @Nullable Consumer<Float> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Integer reverseForEachHeaded(@Nullable int[] array, @Nullable Consumer<Integer> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Long reverseForEachHeaded(@Nullable long[] array, @Nullable Consumer<Long> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Short reverseForEachHeaded(@Nullable short[] array, @Nullable Consumer<Short> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> E reverseForEachHeaded(@Nullable E[] array, @Nullable Consumer<? super E> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable boolean[] array, @Nullable BiConsumer<Integer, Boolean> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable boolean[] array, @Nullable BiConsumer<Integer, Boolean> action, @Nullable BiPredicate<Integer, Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable byte[] array, @Nullable BiConsumer<Integer, Byte> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable byte[] array, @Nullable BiConsumer<Integer, Byte> action, @Nullable BiPredicate<Integer, Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable char[] array, @Nullable BiConsumer<Integer, Character> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable char[] array, @Nullable BiConsumer<Integer, Character> action, @Nullable BiPredicate<Integer, Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable double[] array, @Nullable BiConsumer<Integer, Double> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable double[] array, @Nullable BiConsumer<Integer, Double> action, @Nullable BiPredicate<Integer, Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable float[] array, @Nullable BiConsumer<Integer, Float> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable float[] array, @Nullable BiConsumer<Integer, Float> action, @Nullable BiPredicate<Integer, Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable int[] array, @Nullable BiConsumer<Integer, Integer> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable int[] array, @Nullable BiConsumer<Integer, Integer> action, @Nullable BiPredicate<Integer, Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable long[] array, @Nullable BiConsumer<Integer, Long> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable long[] array, @Nullable BiConsumer<Integer, Long> action, @Nullable BiPredicate<Integer, Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexed(@Nullable short[] array, @Nullable BiConsumer<Integer, Short> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexed(@Nullable short[] array, @Nullable BiConsumer<Integer, Short> action, @Nullable BiPredicate<Integer, Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void reverseForEachIndexed(@Nullable E[] array, @Nullable BiConsumer<Integer, ? super E> action) {
        reverseForEachIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void reverseForEachIndexed(@Nullable E[] array, @Nullable BiConsumer<Integer, ? super E> action, @Nullable BiPredicate<Integer, ? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if (filter == null || filter.test(i, array[i])) {
                action.accept(i, array[i]);
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable boolean[] array, @Nullable BiFunction<Integer, Boolean, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable boolean[] array, @Nullable BiFunction<Integer, Boolean, Boolean> action, @Nullable BiPredicate<Integer, Boolean> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable byte[] array, @Nullable BiFunction<Integer, Byte, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable byte[] array, @Nullable BiFunction<Integer, Byte, Boolean> action, @Nullable BiPredicate<Integer, Byte> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable char[] array, @Nullable BiFunction<Integer, Character, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable char[] array, @Nullable BiFunction<Integer, Character, Boolean> action, @Nullable BiPredicate<Integer, Character> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable double[] array, @Nullable BiFunction<Integer, Double, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable double[] array, @Nullable BiFunction<Integer, Double, Boolean> action, @Nullable BiPredicate<Integer, Double> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable float[] array, @Nullable BiFunction<Integer, Float, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable float[] array, @Nullable BiFunction<Integer, Float, Boolean> action, @Nullable BiPredicate<Integer, Float> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable int[] array, @Nullable BiFunction<Integer, Integer, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable int[] array, @Nullable BiFunction<Integer, Integer, Boolean> action, @Nullable BiPredicate<Integer, Integer> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable long[] array, @Nullable BiFunction<Integer, Long, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable long[] array, @Nullable BiFunction<Integer, Long, Boolean> action, @Nullable BiPredicate<Integer, Long> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachIndexedBreakable(@Nullable short[] array, @Nullable BiFunction<Integer, Short, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachIndexedBreakable(@Nullable short[] array, @Nullable BiFunction<Integer, Short, Boolean> action, @Nullable BiPredicate<Integer, Short> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static <E> void reverseForEachIndexedBreakable(@Nullable E[] array, @Nullable BiFunction<Integer, ? super E, Boolean> action) {
        reverseForEachIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element in reverse order until the action returns false.
     *
     * When a filter is provided, only matching elements are passed to the action.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> void reverseForEachIndexedBreakable(@Nullable E[] array, @Nullable BiFunction<Integer, ? super E, Boolean> action, @Nullable BiPredicate<Integer, ? super E> filter) {
        if (isEmpty(array) || action == null) {
            return;
        }
        int length = array.length;
        for (int i = length - 1; i >= 0; i--) {
            if ((filter == null || filter.test(i, array[i])) && BooleanUtils.isNotTrue(action.apply(i, array[i]))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Boolean reverseForEachIndexedHeaded(@Nullable boolean[] array, @Nullable BiConsumer<Integer, Boolean> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Byte reverseForEachIndexedHeaded(@Nullable byte[] array, @Nullable BiConsumer<Integer, Byte> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Character reverseForEachIndexedHeaded(@Nullable char[] array, @Nullable BiConsumer<Integer, Character> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Double reverseForEachIndexedHeaded(@Nullable double[] array, @Nullable BiConsumer<Integer, Double> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Float reverseForEachIndexedHeaded(@Nullable float[] array, @Nullable BiConsumer<Integer, Float> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Integer reverseForEachIndexedHeaded(@Nullable int[] array, @Nullable BiConsumer<Integer, Integer> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Long reverseForEachIndexedHeaded(@Nullable long[] array, @Nullable BiConsumer<Integer, Long> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Short reverseForEachIndexedHeaded(@Nullable short[] array, @Nullable BiConsumer<Integer, Short> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an indexed action for all elements except the first one in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> E reverseForEachIndexedHeaded(@Nullable E[] array, @Nullable BiConsumer<Integer, ? super E> action) {
        if (isEmpty(array) || action == null) {
            return null;
        }
        int length = array.length;
        for (int i = length - 1; i > 0; i--) {
            action.accept(i, array[i]);
        }
        return array[0];
    }

    /**
     * Performs an action for each element of an object array.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachObject(@Nullable Object array, @Nullable Consumer<Object> action) {
        forEachObject(array, action, null);
    }

    /**
     * Performs an action for each element of an object array.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachObject(@Nullable Object array, @Nullable Consumer<Object> action, @Nullable Predicate<Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length; i++) {
            Object item = Array.get(array, i);
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of an object array until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachObjectBreakable(@Nullable Object array, @Nullable Function<Object, Boolean> action) {
        forEachObjectBreakable(array, action, null);
    }

    /**
     * Performs an action for each element of an object array until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachObjectBreakable(@Nullable Object array, @Nullable Function<Object, Boolean> action, @Nullable Predicate<Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length; i++) {
            Object item = Array.get(array, i);
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an action for all elements except the last one of an object array.
     *
     * The first element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Object forEachObjectTailed(@Nullable Object array, @Nullable Consumer<Object> action) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length - 1; i++) {
            action.accept(Array.get(array, i));
        }
        return (length == 0) ? null : Array.get(array, 0);
    }

    /**
     * Performs an indexed action for each element of an object array.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachObjectIndexed(@Nullable Object array, @Nullable BiConsumer<Integer, Object> action) {
        forEachObjectIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element of an object array.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachObjectIndexed(@Nullable Object array, @Nullable BiConsumer<Integer, Object> action, @Nullable BiPredicate<Integer, Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length; i++) {
            Object item = Array.get(array, i);
            if (filter == null || filter.test(i, item)) {
                action.accept(i, item);
            }
        }
    }

    /**
     * Performs an indexed action for each element of an object array until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void forEachObjectIndexedBreakable(@Nullable Object array, @Nullable BiFunction<Integer, Object, Boolean> action) {
        forEachObjectIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element of an object array until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void forEachObjectIndexedBreakable(@Nullable Object array, @Nullable BiFunction<Integer, Object, Boolean> action, @Nullable BiPredicate<Integer, Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length; i++) {
            Object item = Array.get(array, i);
            if ((filter == null || filter.test(i, item)) && BooleanUtils.isNotTrue(action.apply(i, item))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for all elements except the last one of an object array.
     *
     * The first element is returned after the action has been applied to the preceding elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Object forEachObjectIndexedTailed(@Nullable Object array, @Nullable BiConsumer<Integer, Object> action) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(array);
        for (int i = 0; i < length - 1; i++) {
            action.accept(i, Array.get(array, i));
        }
        return (length == 0) ? null : Array.get(array, 0);
    }

    /**
     * Performs an action for each element of an object array in reverse order.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachObject(@Nullable Object array, @Nullable Consumer<Object> action) {
        reverseForEachObject(array, action, null);
    }

    /**
     * Performs an action for each element of an object array in reverse order.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachObject(@Nullable Object array, @Nullable Consumer<Object> action, @Nullable Predicate<Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = length - 1; i >= 0; i--) {
            Object item = Array.get(array, i);
            if (filter == null || filter.test(item)) {
                action.accept(item);
            }
        }
    }

    /**
     * Performs an action for each element of an object array in reverse order until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachObjectBreakable(@Nullable Object array, @Nullable Function<Object, Boolean> action) {
        reverseForEachObjectBreakable(array, action, null);
    }

    /**
     * Performs an action for each element of an object array in reverse order until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachObjectBreakable(@Nullable Object array, @Nullable Function<Object, Boolean> action, @Nullable Predicate<Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = length - 1; i >= 0; i--) {
            Object item = Array.get(array, i);
            if ((filter == null || filter.test(item)) && BooleanUtils.isNotTrue(action.apply(item))) {
                break;
            }
        }
    }

    /**
     * Performs an indexed action for each element of an object array in reverse order.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachObjectIndexed(@Nullable Object array, @Nullable BiConsumer<Integer, Object> action) {
        reverseForEachObjectIndexed(array, action, null);
    }

    /**
     * Performs an indexed action for each element of an object array in reverse order.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachObjectIndexed(@Nullable Object array, @Nullable BiConsumer<Integer, Object> action, @Nullable BiPredicate<Integer, Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = length - 1; i >= 0; i--) {
            Object item = Array.get(array, i);
            if (filter == null || filter.test(i, item)) {
                action.accept(i, item);
            }
        }
    }

    /**
     * Performs an indexed action for each element of an object array in reverse order until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     */
    public static void reverseForEachObjectIndexedBreakable(@Nullable Object array, @Nullable BiFunction<Integer, Object, Boolean> action) {
        reverseForEachObjectIndexedBreakable(array, action, null);
    }

    /**
     * Performs an indexed action for each element of an object array in reverse order until the action returns false.
     *
     * The value is ignored when it is null or does not represent an array.
     *
     * @param array The source array
     * @param action The action to perform
     * @param filter The predicate used to filter elements
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void reverseForEachObjectIndexedBreakable(@Nullable Object array, @Nullable BiFunction<Integer, Object, Boolean> action, @Nullable BiPredicate<Integer, Object> filter) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return;
        }
        int length = Array.getLength(array);
        for (int i = length - 1; i >= 0; i--) {
            Object item = Array.get(array, i);
            if ((filter == null || filter.test(i, item)) && BooleanUtils.isNotTrue(action.apply(i, item))) {
                break;
            }
        }
    }

    /**
     * Returns an array containing the given item.
     *
     * @param item The source item
     *
     * @return a single-element array, or null when the item is null
     */
    @Nullable
    @SuppressWarnings("unchecked")
    public static <E> E[] singletonArray(@Nullable E item) {
        return (item == null) ? null : ArrayUtils.toArray(item);
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Boolean> stream(@Nullable boolean[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Byte> stream(@Nullable byte[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Character> stream(@Nullable char[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Double> stream(@Nullable double[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Float> stream(@Nullable float[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Integer> stream(@Nullable int[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Long> stream(@Nullable long[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    public static Stream<Short> stream(@Nullable short[] array) {
        return isEmpty(array) ? Stream.empty() : StreamPlainWraps.stream(ArrayUtils.toObject(array));
    }

    /**
     * Returns a sequential stream over the array.
     *
     * An empty array produces an empty stream.
     *
     * @param array The source array
     *
     * @return a stream over the array elements
     */
    @Nonnull
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> Stream<E> stream(@Nullable E[] array) {
        return isEmpty(array) ? Stream.empty() : Arrays.stream(array);
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static boolean[] subarray(@Nullable boolean[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static byte[] subarray(@Nullable byte[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static char[] subarray(@Nullable char[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static double[] subarray(@Nullable double[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static float[] subarray(@Nullable float[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static int[] subarray(@Nullable int[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static long[] subarray(@Nullable long[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static short[] subarray(@Nullable short[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Returns a subarray of the given array.
     *
     * @param array The source array
     * @param startIndexInclusive The inclusive start index
     *
     * @return the subarray, or null when the start index is invalid
     */
    @Nullable
    public static <E> E[] subarray(@Nullable E[] array, int startIndexInclusive) {
        return isIndexBound(array, startIndexInclusive) ? ArrayUtils.subarray(array, startIndexInclusive, ArrayUtils.getLength(array)) : null;
    }

    /**
     * Performs an indexed action for all elements except the first one of an object array in reverse order.
     *
     * The first element is returned after the action has been applied to the remaining elements.
     *
     * @param array The source array
     * @param action The action to perform
     *
     * @return the first element, or null when unavailable
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static Object reverseForEachObjectIndexedHeaded(@Nullable Object array, @Nullable BiFunction<Integer, Object, Boolean> action) {
        if (ObjectUtils.anyNull(array, action) || !array.getClass().isArray()) {
            return null;
        }
        int length = Array.getLength(array);
        for (int i = length - 1; i > 0; i--) {
            action.apply(i, Array.get(array, i));
        }
        return (length == 0) ? null : Array.get(array, 0);
    }

    /**
     * Returns an object array
     * <p>
     * Typically used in scenarios, building "args" parameter of "org.springframework.context.MessageSource"
     *
     * @param array The source object array
     *
     * @return an object array
     *
     * @see org.apache.commons.lang3.ArrayUtils#toArray
     */
    public static Object[] toArray(@Nullable Object... array) {
        return array;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean[] unionAll(@Nullable boolean[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        boolean[] result = new boolean[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static byte[] unionAll(@Nullable byte[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        byte[] result = new byte[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static char[] unionAll(@Nullable char[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        char[] result = new char[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static double[] unionAll(@Nullable double[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        double[] result = new double[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static float[] unionAll(@Nullable float[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        float[] result = new float[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static int[] unionAll(@Nullable int[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        int[] result = new int[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long[] unionAll(@Nullable long[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        long[] result = new long[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static short[] unionAll(@Nullable short[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        short[] result = new short[length];
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(ArrayUtilsWraps::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }

    /**
     * Combines all the given arrays into a single array.
     *
     * Empty input arrays are ignored.
     *
     * @param arrays The source arrays
     *
     * @return a combined array, or null when no elements are available
     */
    @Nullable
    @SafeVarargs
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static <E> E[] unionAll(@Nullable E[]... arrays) {
        if (isEmpty(arrays)) {
            return null;
        }
        int length = Arrays.stream(arrays).mapToInt(ArrayUtils::getLength).sum();
        if (length <= 0) {
            return null;
        }
        E[] result = newInstance(Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).findFirst().orElse(null), length);
        if (result == null) {
            return null;
        }
        AtomicInteger index = new AtomicInteger(0);
        Arrays.stream(arrays).filter(ArrayUtils::isNotEmpty).flatMap(Arrays::stream).forEach(item -> result[index.getAndIncrement()] = item);
        return result;
    }
}

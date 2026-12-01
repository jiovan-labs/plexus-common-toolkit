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


import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import lombok.extern.slf4j.Slf4j;


/**
 * Tests for {@link com.jiovan.plexus.common.toolkit.util.MapPlainWraps}
 *
 * @author David Hsing
 */
@Slf4j
@SuppressWarnings("LoggingSimilarMessage")
class MapPlainWrapsTest {
    @Test
    void forEachIndexingTailing() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        Map<String, Integer> map = MapPlainWraps.newLinkedHashMapWithin("first", 1, "second", 2, "third", 3);
        Map.Entry<String, Integer> tail = MapPlainWraps.forEachIndexingTailing(map, (index, key, value) -> log.info("{}: index = {}, key = {}, value= {}", methodName, index, key, value));
        Assertions.assertTrue(tail != null && tail.getValue() == 3);
    }

    @Test
    void recompute() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        Map<String, Integer> map = MapPlainWraps.newLinkedHashMapWithin("first", 1, "second", 2, "third", 3);
        MapPlainWraps.recompute(map, (key, value) -> value + 10);
        Integer value = map.get("first");
        log.info("{}: first value = {}", methodName, value);
        Assertions.assertEquals(11, (int) value);
    }

    @Test
    void reverseForEachIndexingHeading() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        Map<String, Integer> map = MapPlainWraps.newLinkedHashMapWithin("first", 1, "second", 2, "third", 3);
        Map.Entry<String, Integer> head = MapPlainWraps.reverseForEachIndexingHeading(map, (index, key, value) -> log.info("{}: index = {}, key = {}, value= {}", methodName, index, key, value));
        Assertions.assertTrue(head != null && head.getValue() == 1);
    }

    @Test
    void sortChildrenTree() {
        List<Map<String, Object>> income = new ArrayList<>();
        income.add(MapPlainWraps.newHashMapWithin("id", "1"));
        income.add(MapPlainWraps.newHashMapWithin("id", "2", "pid", "1"));
        income.add(MapPlainWraps.newHashMapWithin("id", "3", "pid", "1"));
        income.add(MapPlainWraps.newHashMapWithin("id", "4", "pid", "2"));
        income.add(MapPlainWraps.newHashMapWithin("id", "5", "pid", "2"));
        List<Map<String, Object>> outcome = MapPlainWraps.sortChildrenTree(income, "id", "pid", "children");
        Assertions.assertTrue(outcome != null && outcome.size() == 1 && CollectionPlainWraps.size((Collection<?>) outcome.get(0).get("children")) == 2);
    }

    @Test
    void getObjectListAs() {
        String methodName = StackTraceWraps.getExecutingMethodName();

        // 1. Normal: map with a list of matched type
        List<Integer> intList = new ArrayList<>();
        intList.add(10);
        intList.add(20);
        Map<String, Object> map = MapPlainWraps.newHashMapWithin("ints", intList);
        List<Integer> result = MapPlainWraps.getObjectListAs(map, "ints", Integer.class);
        log.info("{}: normal result = {}", methodName, result);
        Assertions.assertNotNull(result);
        Assertions.assertEquals(2, result.size());
        Assertions.assertEquals(10, (int) result.get(0));

        // 2. Type mismatch: list contains String but expect Integer
        List<Object> mixedList = new ArrayList<>();
        mixedList.add("hello");
        Map<String, Object> map2 = MapPlainWraps.newHashMapWithin("items", mixedList);
        List<Integer> result2 = MapPlainWraps.getObjectListAs(map2, "items", Integer.class);
        log.info("{}: type-mismatch result = {}", methodName, result2);
        Assertions.assertNull(result2);

        // 3. Type mismatch with custom default value
        List<Integer> defaultList = new ArrayList<>();
        defaultList.add(-1);
        List<Integer> result3 = MapPlainWraps.getObjectListAs(map2, "items", Integer.class, defaultList);
        log.info("{}: custom default result = {}", methodName, result3);
        Assertions.assertSame(defaultList, result3);

        // 4. Empty list
        List<String> emptyList = new ArrayList<>();
        Map<String, Object> map4 = MapPlainWraps.newHashMapWithin("empty", emptyList);
        List<String> result4 = MapPlainWraps.getObjectListAs(map4, "empty", String.class);
        log.info("{}: empty list result = {}", methodName, result4);
        Assertions.assertNotNull(result4);
        Assertions.assertTrue(result4.isEmpty());

        // 5. Key not present
        List<Integer> result5 = MapPlainWraps.getObjectListAs(map, "nonexistent", Integer.class);
        log.info("{}: missing key result = {}", methodName, result5);
        Assertions.assertNull(result5);

        // 6. Null map
        List<Integer> result6 = MapPlainWraps.getObjectListAs(null, "any", Integer.class);
        Assertions.assertNull(result6);

        // 7. Null expectType
        List<Integer> result7 = MapPlainWraps.getObjectListAs(map, "ints", null);
        Assertions.assertNull(result7);

        // 8. Mixed null/non-null items of correct type
        List<Integer> mixedWithNulls = new ArrayList<>();
        mixedWithNulls.add(null);
        mixedWithNulls.add(42);
        Map<String, Object> map8 = MapPlainWraps.newHashMapWithin("mix", mixedWithNulls);
        List<Integer> result8 = MapPlainWraps.getObjectListAs(map8, "mix", Integer.class);
        log.info("{}: mixed with nulls result = {}", methodName, result8);
        Assertions.assertNotNull(result8);
        Assertions.assertEquals(2, result8.size());
        Assertions.assertNull(result8.get(0));
        Assertions.assertEquals(42, (int) result8.get(1));
    }

    @Test
    void getScalarConverting() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        Map<String, Object> map = new HashMap<>();
        map.put("booleanText", "true");
        map.put("booleanYes", "yes");
        map.put("booleanOn", "on");
        map.put("booleanNumber", 1);
        map.put("booleanOff", "off");
        map.put("booleanZero", "0");
        map.put("byteText", "100");
        map.put("shortText", "1000");
        map.put("integerText", "42");
        map.put("longText", "9000000000000");
        map.put("floatText", "1.5e2");
        map.put("doubleText", "3.14");
        map.put("decimalText", "10.05");
        map.put("bigIntegerText", "900000000000000000000");

        // 1. The strict getters reject a text source, the converting ones accept it
        Assertions.assertNull(MapPlainWraps.getBoolean(map, "booleanText"));
        Assertions.assertNull(MapPlainWraps.getInteger(map, "integerText"));
        Assertions.assertNull(MapPlainWraps.getLong(map, "longText"));
        Assertions.assertNull(MapPlainWraps.getBigDecimal(map, "decimalText"));
        Assertions.assertEquals(Boolean.TRUE, MapPlainWraps.getBooleanConverting(map, "booleanText"));
        Assertions.assertEquals(Boolean.TRUE, MapPlainWraps.getBooleanConverting(map, "booleanYes"));
        Assertions.assertEquals(Boolean.TRUE, MapPlainWraps.getBooleanConverting(map, "booleanOn"));
        Assertions.assertEquals(Boolean.TRUE, MapPlainWraps.getBooleanConverting(map, "booleanNumber"));
        Assertions.assertEquals(Boolean.FALSE, MapPlainWraps.getBooleanConverting(map, "booleanOff"));
        Assertions.assertEquals(Boolean.FALSE, MapPlainWraps.getBooleanConverting(map, "booleanZero"));
        Assertions.assertEquals(Byte.valueOf((byte) 100), MapPlainWraps.getByteConverting(map, "byteText"));
        Assertions.assertEquals(Short.valueOf((short) 1000), MapPlainWraps.getShortConverting(map, "shortText"));
        Assertions.assertEquals(Integer.valueOf(42), MapPlainWraps.getIntegerConverting(map, "integerText"));
        Assertions.assertEquals(Long.valueOf(9000000000000L), MapPlainWraps.getLongConverting(map, "longText"));
        Assertions.assertEquals(Float.valueOf(150.0F), MapPlainWraps.getFloatConverting(map, "floatText"));
        Assertions.assertEquals(Double.valueOf(3.14D), MapPlainWraps.getDoubleConverting(map, "doubleText"));
        Assertions.assertEquals(new BigDecimal("10.05"), MapPlainWraps.getBigDecimalConverting(map, "decimalText"));
        Assertions.assertEquals(new BigInteger("900000000000000000000"), MapPlainWraps.getBigIntegerConverting(map, "bigIntegerText"));
        log.info("{}: text sources converted for all nine scalar types", methodName);

        // 2. A boxed value of another numeric type is converted as well, which is the common JSON shape
        map.put("integerValue", 42);
        map.put("longValue", 42L);
        map.put("doubleValue", 0.1D);
        map.put("booleanValue", Boolean.FALSE);
        Assertions.assertEquals(Byte.valueOf((byte) 42), MapPlainWraps.getByteConverting(map, "integerValue"));
        Assertions.assertEquals(Short.valueOf((short) 42), MapPlainWraps.getShortConverting(map, "integerValue"));
        Assertions.assertEquals(Integer.valueOf(42), MapPlainWraps.getIntegerConverting(map, "longValue"));
        Assertions.assertEquals(Long.valueOf(42L), MapPlainWraps.getLongConverting(map, "integerValue"));
        Assertions.assertEquals(Float.valueOf(42.0F), MapPlainWraps.getFloatConverting(map, "integerValue"));
        Assertions.assertEquals(Double.valueOf(42.0D), MapPlainWraps.getDoubleConverting(map, "integerValue"));
        Assertions.assertEquals(new BigDecimal("0.1"), MapPlainWraps.getBigDecimalConverting(map, "doubleValue"));
        Assertions.assertEquals(new BigInteger("42"), MapPlainWraps.getBigIntegerConverting(map, "longValue"));
        Assertions.assertEquals(Boolean.FALSE, MapPlainWraps.getBooleanConverting(map, "booleanValue"));
        log.info("{}: boxed values of another type converted", methodName);
    }

    @Test
    void getScalarConvertingBoundary() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        Map<String, Object> map = new HashMap<>();
        map.put("decimal", "12.9");
        map.put("byteOverflow", 300);
        map.put("shortOverflow", 70000);
        map.put("longOverflow", "9223372036854775808");
        map.put("bigIntegerDecimal", "1.5");
        map.put("leadingZero", "010");
        map.put("padded", " 42 ");
        map.put("exponent", "1e3");

        // 1. A fraction part is never truncated, the fallback value is returned instead
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(map, "decimal"));
        Assertions.assertNull(MapPlainWraps.getLongConverting(map, "decimal"));
        Assertions.assertNull(MapPlainWraps.getBigIntegerConverting(map, "bigIntegerDecimal"));
        Assertions.assertEquals(Integer.valueOf(-1), MapPlainWraps.getIntegerConverting(map, "decimal", -1));
        log.info("{}: fractions rejected instead of truncated", methodName);

        // 2. An out of range value is never wrapped around, it resolves to the fallback value
        Assertions.assertNull(MapPlainWraps.getByteConverting(map, "byteOverflow"));
        Assertions.assertNull(MapPlainWraps.getByteConverting(map, "shortOverflow"));
        Assertions.assertNull(MapPlainWraps.getShortConverting(map, "shortOverflow"));
        Assertions.assertNull(MapPlainWraps.getLongConverting(map, "longOverflow"));
        log.info("{}: out of range values rejected", methodName);

        // 3. A leading zero stays decimal, never octal, and the surrounding blanks are ignored
        Assertions.assertEquals(Integer.valueOf(10), MapPlainWraps.getIntegerConverting(map, "leadingZero"));
        Assertions.assertEquals(Long.valueOf(10L), MapPlainWraps.getLongConverting(map, "leadingZero"));
        Assertions.assertEquals(Integer.valueOf(42), MapPlainWraps.getIntegerConverting(map, "padded"));
        log.info("{}: decimal notation and trimming verified", methodName);

        // 4. Exponent notation only fits the floating point getters
        Assertions.assertEquals(Double.valueOf(1000.0D), MapPlainWraps.getDoubleConverting(map, "exponent"));
        Assertions.assertEquals(Float.valueOf(1000.0F), MapPlainWraps.getFloatConverting(map, "exponent"));
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(map, "exponent"));
        Assertions.assertNull(MapPlainWraps.getLongConverting(map, "exponent"));
        log.info("{}: exponent notation verified", methodName);

        // 5. The boolean getter only accepts the documented word list
        map.put("booleanMaybe", "maybe");
        map.put("booleanTwo", "2");
        map.put("booleanLowPrecision", "1.0");
        Assertions.assertNull(MapPlainWraps.getBooleanConverting(map, "booleanMaybe"));
        Assertions.assertNull(MapPlainWraps.getBooleanConverting(map, "booleanTwo"));
        Assertions.assertNull(MapPlainWraps.getBooleanConverting(map, "booleanLowPrecision"));
        Assertions.assertFalse(MapPlainWraps.getBooleanConverting(map, "booleanTwo", false));
        log.info("{}: boolean word list verified", methodName);
    }

    @Test
    void getScalarConvertingFallback() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        Map<String, Object> map = new HashMap<>();
        map.put("text", "not a number");
        map.put("nullValue", null);
        BigDecimal fallback = new BigDecimal("9.9");

        // 1. Without a fallback value an unconvertible source resolves to null
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(map, "text"));
        Assertions.assertNull(MapPlainWraps.getBooleanConverting(map, "text"));
        Assertions.assertNull(MapPlainWraps.getBigDecimalConverting(map, "text"));
        log.info("{}: unconvertible text resolves to null", methodName);

        // 2. The fallback instance is returned as is, not rebuilt from the source
        Assertions.assertSame(fallback, MapPlainWraps.getBigDecimalConverting(map, "text", fallback));
        Assertions.assertSame(fallback, MapPlainWraps.getBigDecimalConverting(map, "nullValue", fallback));
        Assertions.assertSame(fallback, MapPlainWraps.getBigDecimalConverting(map, "missing", fallback));
        Assertions.assertSame(fallback, MapPlainWraps.getBigDecimalConverting(null, "any", fallback));
        Assertions.assertSame(fallback, MapPlainWraps.getBigDecimalConverting(Collections.emptyMap(), "any", fallback));
        Assertions.assertEquals(Integer.valueOf(-1), MapPlainWraps.getIntegerConverting(map, "text", -1));
        log.info("{}: fallback identity verified", methodName);

        // 3. Every overload with a fallback value passes that value through on failure
        Assertions.assertEquals(Byte.valueOf((byte) 9), MapPlainWraps.getByteConverting(map, "text", (byte) 9));
        Assertions.assertEquals(Short.valueOf((short) 9), MapPlainWraps.getShortConverting(map, "text", (short) 9));
        Assertions.assertEquals(Long.valueOf(9L), MapPlainWraps.getLongConverting(map, "text", 9L));
        Assertions.assertEquals(Float.valueOf(9.5F), MapPlainWraps.getFloatConverting(map, "text", 9.5F));
        Assertions.assertEquals(Double.valueOf(9.5D), MapPlainWraps.getDoubleConverting(map, "text", 9.5D));
        Assertions.assertEquals(BigInteger.valueOf(9L), MapPlainWraps.getBigIntegerConverting(map, "text", BigInteger.valueOf(9L)));
        log.info("{}: fallback value honoured by every overload", methodName);

        // 4. Missing key, null value, empty map and null map are all treated as absent
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(map, "missing"));
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(map, "nullValue"));
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(null, "any"));
        Assertions.assertNull(MapPlainWraps.getIntegerConverting(Collections.emptyMap(), "any"));
        Assertions.assertNull(MapPlainWraps.getBooleanConverting(Collections.emptyMap(), "any"));
        Assertions.assertNull(MapPlainWraps.getBigIntegerConverting(null, "any"));
        log.info("{}: absent sources resolve to null", methodName);
    }
}

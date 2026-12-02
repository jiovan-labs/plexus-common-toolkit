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


import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import com.jiovan.plexus.common.toolkit.util.CollectionPlainWraps;
import com.jiovan.plexus.common.toolkit.util.IterablePlainWraps;
import com.jiovan.plexus.common.toolkit.util.ListPlainWraps;
import com.jiovan.plexus.common.toolkit.util.StackTraceWraps;
import lombok.extern.slf4j.Slf4j;


/**
 * Tests for {@link com.jiovan.plexus.common.toolkit.util.IterablePlainWraps}
 *
 * @author David Hsing
 */
@Slf4j
class IterablePlainWrapsTest {
    @Test
    void forEachIndexedTailed() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        List<Integer> list = CollectionPlainWraps.newArrayListWithin(1, 2, 3);
        Integer tail = IterablePlainWraps.forEachIndexedTailed(list, (index, item) -> log.info("{}: index = {}, value= {}", methodName, index, item));
        Assertions.assertTrue(tail != null && tail == 3);
    }

    @Test
    void reverseForEachIndexedHeaded() {
        String methodName = StackTraceWraps.getExecutingMethodName();
        List<Integer> list = CollectionPlainWraps.newArrayListWithin(1, 2, 3);
        Integer head = ListPlainWraps.reverseForEachIndexedHeaded(list, (index, item) -> log.info("{}: index = {}, value= {}", methodName, index, item));
        Assertions.assertTrue(head != null && head == 1);
    }
}

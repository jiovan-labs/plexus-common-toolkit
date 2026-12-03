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

package com.jiovan.plexus.common.toolkit.structure;


import java.io.Serial;
import java.util.Collection;
import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import lombok.experimental.Accessors;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;


/**
 * Structure with a boolean, and a string list
 *
 * @author David Hsing
 */
@Accessors(chain = true)
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(callSuper = true)
@SuppressWarnings("unused")
public class BooleanTextStruct extends TextStampStruct {
    @Serial
    private static final long serialVersionUID = 1L;

    private boolean success = false;

    /**
     * Creates a structure with the given success flag and text messages.
     *
     * @param success the success flag
     * @param texts the text messages, or null when absent
     */
    public BooleanTextStruct(boolean success, @Nullable String... texts) {
        this.success = success;
        super.addText(texts);
    }

    /**
     * Creates a structure with the given success flag and text messages.
     *
     * @param success the success flag
     * @param texts the text messages, or null when absent
     */
    public BooleanTextStruct(boolean success, @Nullable Collection<String> texts) {
        this.success = success;
        super.addText(texts);
    }

    /**
     * Creates a structure with the given success flag and text messages.
     *
     * @param success the success flag
     * @param texts the text messages, or null when absent
     *
     * @return a structure with the given success flag and text messages
     */
    @Nonnull
    public static BooleanTextStruct of(boolean success, @Nullable String... texts) {
        return new BooleanTextStruct(success, texts);
    }

    /**
     * Creates a structure with the given success flag and text messages.
     *
     * @param success the success flag
     * @param texts the text messages, or null when absent
     *
     * @return a structure with the given success flag and text messages
     */
    @Nonnull
    public static BooleanTextStruct of(boolean success, @Nullable Collection<String> texts) {
        return new BooleanTextStruct(success, texts);
    }

    /**
     * Creates a successful structure without text messages.
     *
     * @return a successful structure
     */
    @Nonnull
    public static BooleanTextStruct ofSuccess() {
        return new BooleanTextStruct(true);
    }

    /**
     * Creates a successful structure with the given text messages.
     *
     * @param texts the text messages, or null when absent
     *
     * @return a successful structure with the given text messages
     */
    @Nonnull
    public static BooleanTextStruct ofSuccess(@Nullable String... texts) {
        return new BooleanTextStruct(true, texts);
    }

    /**
     * Creates a successful structure with the given text messages.
     *
     * @param texts the text messages, or null when absent
     *
     * @return a successful structure with the given text messages
     */
    @Nonnull
    public static BooleanTextStruct ofSuccess(@Nullable Collection<String> texts) {
        return new BooleanTextStruct(true, texts);
    }

    /**
     * Creates a failed structure without text messages.
     *
     * @return a failed structure
     */
    @Nonnull
    public static BooleanTextStruct ofFailure() {
        return new BooleanTextStruct(false);
    }

    /**
     * Creates a failed structure with the given text messages.
     *
     * @param texts the text messages, or null when absent
     *
     * @return a failed structure with the given text messages
     */
    @Nonnull
    public static BooleanTextStruct ofFailure(@Nullable String... texts) {
        return new BooleanTextStruct(false, texts);
    }

    /**
     * Creates a failed structure with the given text messages.
     *
     * @param texts the text messages, or null when absent
     *
     * @return a failed structure with the given text messages
     */
    @Nonnull
    public static BooleanTextStruct ofFailure(@Nullable Collection<String> texts) {
        return new BooleanTextStruct(false, texts);
    }
}

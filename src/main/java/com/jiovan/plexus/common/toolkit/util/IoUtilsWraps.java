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


import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.List;
import jakarta.annotation.Nullable;
import org.apache.commons.io.IOUtils;
import org.apache.commons.io.function.IOConsumer;
import org.apache.commons.lang3.ObjectUtils;
import org.apache.commons.lang3.StringUtils;


/**
 * Utilities for {@link org.apache.commons.io.IOUtils}
 *
 * @author David Hsing
 *
 * @see org.apache.commons.io.IOUtils
 */
@SuppressWarnings({"unused", "BooleanMethodIsAlwaysInverted", "UnusedReturnValue"})
public abstract class IoUtilsWraps {
    /**
     * Closes the given closeable without throwing exceptions.
     *
     * Any exception raised while closing is ignored.
     *
     * @param closeable The closeable to close
     */
    public static void close(@Nullable Closeable closeable) {
        try {
            IOUtils.close(closeable);
        } catch (Exception ignored) {
        }
    }

    /**
     * Closes the given closeable without throwing exceptions.
     *
     * Any exception raised while closing is ignored.
     *
     * @param closeables The closeables to close
     */
    public static void close(@Nullable Closeable... closeables) {
        if (ArrayUtilsWraps.isEmpty(closeables)) {
            return;
        }
        try {
            IOUtils.close(closeables);
        } catch (Exception ignored) {
        }
    }

    /**
     * Closes the given closeable without throwing exceptions.
     *
     * Any exception raised while closing is ignored.
     *
     * @param closeable The closeable to close
     * @param action The action invoked when a closeable is closed
     */
    public static void close(@Nullable Closeable closeable, @Nullable IOConsumer<IOException> action) {
        if (closeable == null) {
            return;
        }
        try {
            IOUtils.close(closeable, action);
        } catch (Exception ignored) {
        }
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static int copy(@Nullable InputStream input, @Nullable OutputStream output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0;
        }
        try {
            return IOUtils.copy(input, output);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param bufferSize The buffer size
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copy(@Nullable InputStream input, @Nullable OutputStream output, int bufferSize) {
        if (ObjectUtils.anyNull(input, output) || bufferSize <= 0) {
            return 0L;
        }
        try {
            return IOUtils.copy(input, output, bufferSize);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param charset The charset
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void copy(@Nullable InputStream input, @Nullable Writer output, @Nullable Charset charset) {
        if (ObjectUtils.anyNull(input, output)) {
            return;
        }
        try {
            IOUtils.copy(input, output, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param charset The charset
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void copy(@Nullable InputStream input, @Nullable Writer output, @Nullable String charset) {
        if (ObjectUtils.anyNull(input, output)) {
            return;
        }
        try {
            IOUtils.copy(input, output, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copy(@Nullable Reader input, @Nullable Appendable output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0L;
        }
        try {
            return IOUtils.copy(input, output);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param buffer The buffer
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copy(@Nullable Reader input, @Nullable Appendable output, @Nullable CharBuffer buffer) {
        if (ObjectUtils.anyNull(input, output, buffer)) {
            return 0L;
        }
        try {
            return IOUtils.copy(input, output, buffer);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param charset The charset
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void copy(@Nullable Reader input, @Nullable OutputStream output, @Nullable Charset charset) {
        if (ObjectUtils.anyNull(input, output)) {
            return;
        }
        try {
            IOUtils.copy(input, output, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param charset The charset
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void copy(@Nullable Reader input, @Nullable OutputStream output, @Nullable String charset) {
        if (ObjectUtils.anyNull(input, output)) {
            return;
        }
        try {
            IOUtils.copy(input, output, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static int copy(@Nullable Reader input, @Nullable Writer output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0;
        }
        try {
            return IOUtils.copy(input, output);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copy(@Nullable URL input, @Nullable File output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0L;
        }
        try {
            return IOUtils.copy(input, output);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copy(@Nullable URL input, @Nullable OutputStream output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0L;
        }
        try {
            return IOUtils.copy(input, output);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copyLarge(@Nullable InputStream input, @Nullable OutputStream output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param buffer The buffer
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copyLarge(@Nullable InputStream input, @Nullable OutputStream output, @Nullable byte[] buffer) {
        if (ObjectUtils.anyNull(input, output, buffer)) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output, buffer);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param offset The starting offset
     * @param length The length to read or copy
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    public static long copyLarge(@Nullable InputStream input, @Nullable OutputStream output, long offset, long length) {
        if (ObjectUtils.anyNull(input, output) || offset < 0 || length <= 0) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output, offset, length);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param offset The starting offset
     * @param length The length to read or copy
     * @param buffer The buffer
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings("DuplicatedCode")
    public static long copyLarge(@Nullable InputStream input, @Nullable OutputStream output, long offset, long length, @Nullable byte[] buffer) {
        if (ObjectUtils.anyNull(input, output, buffer) || offset < 0 || length <= 0) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output, offset, length, buffer);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copyLarge(@Nullable Reader input, @Nullable Writer output) {
        if (ObjectUtils.anyNull(input, output)) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param buffer The buffer
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static long copyLarge(@Nullable Reader input, @Nullable Writer output, @Nullable char[] buffer) {
        if (ObjectUtils.anyNull(input, output, buffer)) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output, buffer);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param offset The starting offset
     * @param length The length to read or copy
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    public static long copyLarge(@Nullable Reader input, @Nullable Writer output, long offset, long length) {
        if (ObjectUtils.anyNull(input, output) || offset < 0 || length <= 0) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output, offset, length);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Copies a large amount of content from the input to the output.
     *
     * @param input The input source
     * @param output The output target
     * @param offset The starting offset
     * @param length The length to read or copy
     * @param buffer The buffer
     *
     * @return the number of bytes or characters copied, or zero when the copy fails
     */
    @SuppressWarnings("DuplicatedCode")
    public static long copyLarge(@Nullable Reader input, @Nullable Writer output, long offset, long length, @Nullable char[] buffer) {
        if (ObjectUtils.anyNull(input, output, buffer) || offset < 0 || length <= 0) {
            return 0L;
        }
        try {
            return IOUtils.copyLarge(input, output, offset, length, buffer);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Reads content from the input into the buffer.
     *
     * @param input The input source
     * @param buffer The buffer
     *
     * @return the number of bytes or characters read, or zero when the input is unavailable
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static int read(@Nullable InputStream input, @Nullable byte[] buffer) {
        if (ObjectUtils.anyNull(input, buffer)) {
            return 0;
        }
        try {
            return IOUtils.read(input, buffer);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Reads content from the input into the buffer.
     *
     * @param input The input source
     * @param buffer The buffer
     * @param offset The starting offset
     * @param length The length to read or copy
     *
     * @return the number of bytes or characters read, or zero when the input is unavailable
     */
    public static int read(@Nullable InputStream input, @Nullable byte[] buffer, int offset, int length) {
        if (ObjectUtils.anyNull(input, buffer) || offset < 0 || length <= 0) {
            return 0;
        }
        try {
            return IOUtils.read(input, buffer, offset, length);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Reads content from the input into the buffer.
     *
     * @param input The input source
     * @param buffer The buffer
     *
     * @return the number of bytes or characters read, or zero when the input is unavailable
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static int read(@Nullable ReadableByteChannel input, @Nullable ByteBuffer buffer) {
        if (ObjectUtils.anyNull(input, buffer)) {
            return 0;
        }
        try {
            return IOUtils.read(input, buffer);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Reads content from the input into the buffer.
     *
     * @param input The input source
     * @param buffer The buffer
     *
     * @return the number of bytes or characters read, or zero when the input is unavailable
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static int read(@Nullable Reader input, @Nullable char[] buffer) {
        if (ObjectUtils.anyNull(input, buffer)) {
            return 0;
        }
        try {
            return IOUtils.read(input, buffer);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Reads content from the input into the buffer.
     *
     * @param input The input source
     * @param buffer The buffer
     * @param offset The starting offset
     * @param length The length to read or copy
     *
     * @return the number of bytes or characters read, or zero when the input is unavailable
     */
    public static int read(@Nullable Reader input, @Nullable char[] buffer, int offset, int length) {
        if (ObjectUtils.anyNull(input, buffer) || offset < 0 || length <= 0) {
            return 0;
        }
        try {
            return IOUtils.read(input, buffer, offset, length);
        } catch (Exception ignored) {
        }
        return 0;
    }

    /**
     * Reads content from the input until the buffer is filled.
     *
     * @param input The input source
     * @param buffer The buffer
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void readFully(@Nullable InputStream input, @Nullable byte[] buffer) {
        if (ObjectUtils.anyNull(input, buffer)) {
            return;
        }
        try {
            IOUtils.readFully(input, buffer);
        } catch (Exception ignored) {
        }
    }

    /**
     * Reads content from the input until the buffer is filled.
     *
     * @param input The input source
     * @param buffer The buffer
     * @param offset The starting offset
     * @param length The length to read or copy
     */
    public static void readFully(@Nullable InputStream input, @Nullable byte[] buffer, int offset, int length) {
        if (ObjectUtils.anyNull(input, buffer) || offset < 0 || length <= 0) {
            return;
        }
        try {
            IOUtils.readFully(input, buffer, offset, length);
        } catch (Exception ignored) {
        }
    }

    /**
     * Reads content from the input until the buffer is filled.
     *
     * @param input The input source
     * @param buffer The buffer
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void readFully(@Nullable ReadableByteChannel input, @Nullable ByteBuffer buffer) {
        if (ObjectUtils.anyNull(input, buffer)) {
            return;
        }
        try {
            IOUtils.readFully(input, buffer);
        } catch (Exception ignored) {
        }
    }

    /**
     * Reads content from the input until the buffer is filled.
     *
     * @param input The input source
     * @param buffer The buffer
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static void readFully(@Nullable Reader input, @Nullable char[] buffer) {
        if (ObjectUtils.anyNull(input, buffer)) {
            return;
        }
        try {
            IOUtils.readFully(input, buffer);
        } catch (Exception ignored) {
        }
    }

    /**
     * Reads content from the input until the buffer is filled.
     *
     * @param input The input source
     * @param buffer The buffer
     * @param offset The starting offset
     * @param length The length to read or copy
     */
    public static void readFully(@Nullable Reader input, @Nullable char[] buffer, int offset, int length) {
        if (ObjectUtils.anyNull(input, buffer) || offset < 0 || length <= 0) {
            return;
        }
        try {
            IOUtils.readFully(input, buffer, offset, length);
        } catch (Exception ignored) {
        }
    }

    /**
     * Reads all lines from the input.
     *
     * @param input The input source
     * @param charset The charset
     *
     * @return a list of lines, or null when the input cannot be read
     */
    @Nullable
    public static List<String> readLines(@Nullable InputStream input, @Nullable Charset charset) {
        if (input == null) {
            return null;
        }
        try {
            return IOUtils.readLines(input, charset);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads all lines from the input.
     *
     * @param input The input source
     * @param charset The charset
     *
     * @return a list of lines, or null when the input cannot be read
     */
    @Nullable
    public static List<String> readLines(@Nullable InputStream input, @Nullable String charset) {
        if (input == null) {
            return null;
        }
        try {
            return IOUtils.readLines(input, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads all lines from the input.
     *
     * @param input The input source
     *
     * @return a list of lines, or null when the input cannot be read
     */
    @Nullable
    public static List<String> readLines(@Nullable Reader input) {
        if (input == null) {
            return null;
        }
        try {
            return IOUtils.readLines(input);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the classpath resource into a byte array.
     *
     * @param name The resource name
     *
     * @return the resource content, or null when it cannot be read
     */
    @Nullable
    public static byte[] resourceToByteArray(@Nullable String name) {
        return resourceToByteArray(name, null);
    }

    /**
     * Reads the classpath resource into a byte array.
     *
     * @param name The resource name
     * @param loader The class loader used to locate the resource
     *
     * @return the resource content, or null when it cannot be read
     */
    @Nullable
    public static byte[] resourceToByteArray(@Nullable String name, @Nullable ClassLoader loader) {
        if (StringUtils.isBlank(name)) {
            return null;
        }
        try {
            return IOUtils.resourceToByteArray(name, loader);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the classpath resource into a string.
     *
     * @param name The resource name
     * @param charset The charset
     *
     * @return the resource content, or null when it cannot be read
     */
    @Nullable
    public static String resourceToString(@Nullable String name, @Nullable Charset charset) {
        return resourceToString(name, charset, null);
    }

    /**
     * Reads the classpath resource into a string.
     *
     * @param name The resource name
     * @param charset The charset
     * @param loader The class loader used to locate the resource
     *
     * @return the resource content, or null when it cannot be read
     */
    @Nullable
    public static String resourceToString(@Nullable String name, @Nullable Charset charset, @Nullable ClassLoader loader) {
        if (StringUtils.isBlank(name)) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.resourceToString(name, charset, loader));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Returns the URL of the classpath resource.
     *
     * @param name The resource name
     *
     * @return the resource URL, or null when it cannot be found
     */
    @Nullable
    public static URL resourceToUrl(@Nullable String name) {
        return resourceToUrl(name, null);
    }

    /**
     * Returns the URL of the classpath resource.
     *
     * @param name The resource name
     * @param loader The class loader used to locate the resource
     *
     * @return the resource URL, or null when it cannot be found
     */
    @Nullable
    public static URL resourceToUrl(@Nullable String name, @Nullable ClassLoader loader) {
        if (StringUtils.isBlank(name)) {
            return null;
        }
        try {
            return IOUtils.resourceToURL(name, loader);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Skips the requested number of bytes or characters.
     *
     * @param input The input source
     * @param toSkip The number of bytes or characters to skip
     *
     * @return the number of units actually skipped
     */
    public static long skip(@Nullable InputStream input, long toSkip) {
        if (input == null || toSkip < 0) {
            return 0L;
        }
        try {
            return IOUtils.skip(input, toSkip);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Skips the requested number of bytes or characters.
     *
     * @param input The input source
     * @param toSkip The number of bytes or characters to skip
     *
     * @return the number of units actually skipped
     */
    public static long skip(@Nullable ReadableByteChannel input, long toSkip) {
        if (input == null || toSkip < 0) {
            return 0L;
        }
        try {
            return IOUtils.skip(input, toSkip);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Skips the requested number of bytes or characters.
     *
     * @param input The input source
     * @param toSkip The number of bytes or characters to skip
     *
     * @return the number of units actually skipped
     */
    public static long skip(@Nullable Reader input, long toSkip) {
        if (input == null || toSkip < 0) {
            return 0L;
        }
        try {
            return IOUtils.skip(input, toSkip);
        } catch (Exception ignored) {
        }
        return 0L;
    }

    /**
     * Skips exactly the requested number of bytes or characters.
     *
     * @param input The input source
     * @param toSkip The number of bytes or characters to skip
     */
    public static void skipFully(@Nullable InputStream input, long toSkip) {
        if (input == null || toSkip < 0) {
            return;
        }
        try {
            IOUtils.skipFully(input, toSkip);
        } catch (Exception ignored) {
        }
    }

    /**
     * Skips exactly the requested number of bytes or characters.
     *
     * @param input The input source
     * @param toSkip The number of bytes or characters to skip
     */
    public static void skipFully(@Nullable ReadableByteChannel input, long toSkip) {
        if (input == null || toSkip < 0) {
            return;
        }
        try {
            IOUtils.skipFully(input, toSkip);
        } catch (Exception ignored) {
        }
    }

    /**
     * Skips exactly the requested number of bytes or characters.
     *
     * @param input The input source
     * @param toSkip The number of bytes or characters to skip
     */
    public static void skipFully(@Nullable Reader input, long toSkip) {
        if (input == null || toSkip < 0) {
            return;
        }
        try {
            IOUtils.skipFully(input, toSkip);
        } catch (Exception ignored) {
        }
    }

    /**
     * Wraps the source in a buffered input stream.
     *
     * @param source The source
     *
     * @return a buffered input stream, or null when the source is null
     */
    @Nullable
    public static InputStream toBufferedInputStream(@Nullable InputStream source) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toBufferedInputStream(source);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Wraps the source in a buffered input stream.
     *
     * @param source The source
     * @param size The requested buffer or content size
     *
     * @return a buffered input stream, or null when the source is null
     */
    @Nullable
    public static InputStream toBufferedInputStream(@Nullable InputStream source, int size) {
        if (source == null || size <= 0) {
            return null;
        }
        try {
            return IOUtils.toBufferedInputStream(source, size);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable InputStream source) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     * @param size The requested buffer or content size
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable InputStream source, int size) {
        if (source == null || size <= 0) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source, size);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     * @param size The requested buffer or content size
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable InputStream source, long size) {
        if (source == null || size <= 0L) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source, size);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable Reader source, @Nullable Charset charset) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source, charset);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable Reader source, @Nullable String charset) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable URI source) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable URL source) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a byte array.
     *
     * @param source The source
     *
     * @return a byte array, or null when the source cannot be read
     */
    @Nullable
    public static byte[] toByteArray(@Nullable URLConnection source) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toByteArray(source);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a char array.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return a char array, or null when the source cannot be read
     */
    @Nullable
    public static char[] toCharArray(@Nullable InputStream source, @Nullable Charset charset) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toCharArray(source, charset);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a char array.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return a char array, or null when the source cannot be read
     */
    @Nullable
    public static char[] toCharArray(@Nullable InputStream source, @Nullable String charset) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toCharArray(source, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a char array.
     *
     * @param source The source
     *
     * @return a char array, or null when the source cannot be read
     */
    @Nullable
    public static char[] toCharArray(@Nullable Reader source) {
        if (source == null) {
            return null;
        }
        try {
            return IOUtils.toCharArray(source);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable byte[] source, @Nullable Charset charset) {
        if (ArrayUtilsWraps.isEmpty(source)) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, CharsetPlainWraps.defaultCharsetName(charset)));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable byte[] source, @Nullable String charset) {
        if (ArrayUtilsWraps.isEmpty(source)) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable InputStream source, @Nullable Charset charset) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable InputStream source, @Nullable String charset) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, CharsetPlainWraps.defaultCharsetName(charset)));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable Reader source) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable URI source, @Nullable Charset charset) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable URI source, @Nullable String charset) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, CharsetPlainWraps.defaultCharsetName(charset)));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable URL source, @Nullable Charset charset) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, charset));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Reads the source into a string.
     *
     * @param source The source
     * @param charset The charset
     *
     * @return the source content as a string, or null when it cannot be read
     */
    @Nullable
    public static String toString(@Nullable URL source, @Nullable String charset) {
        if (source == null) {
            return null;
        }
        try {
            return StringUtilsWraps.nullIfEmpty(IOUtils.toString(source, CharsetPlainWraps.defaultCharsetName(charset)));
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     */
    public static void write(@Nullable byte[] data, @Nullable OutputStream target) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable byte[] data, @Nullable Writer target, @Nullable Charset charset) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable byte[] data, @Nullable Writer target, @Nullable String charset) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable char[] data, @Nullable OutputStream target, @Nullable Charset charset) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable char[] data, @Nullable OutputStream target, @Nullable String charset) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     */
    public static void write(@Nullable char[] data, @Nullable Writer target) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable CharSequence data, @Nullable OutputStream target, @Nullable Charset charset) {
        if (StringUtils.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable CharSequence data, @Nullable OutputStream target, @Nullable String charset) {
        if (StringUtils.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     */
    public static void write(@Nullable CharSequence data, @Nullable Writer target) {
        if (StringUtils.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable String data, @Nullable OutputStream target, @Nullable Charset charset) {
        if (StringUtils.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     * @param charset The charset
     */
    public static void write(@Nullable String data, @Nullable OutputStream target, @Nullable String charset) {
        if (StringUtils.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target.
     *
     * @param data The data to write
     * @param target The target
     */
    public static void write(@Nullable String data, @Nullable Writer target) {
        if (StringUtils.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.write(data, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target in chunks.
     *
     * @param data The data to write
     * @param target The target
     */
    public static void writeChunked(@Nullable byte[] data, @Nullable OutputStream target) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.writeChunked(data, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the data to the target in chunks.
     *
     * @param data The data to write
     * @param target The target
     */
    public static void writeChunked(@Nullable char[] data, @Nullable Writer target) {
        if (ArrayUtilsWraps.isEmpty(data) || target == null) {
            return;
        }
        try {
            IOUtils.writeChunked(data, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the lines to the target using the given line ending.
     *
     * @param lines The lines to write
     * @param lineEnding The line ending
     * @param target The target
     */
    public static void writeLines(@Nullable Collection<?> lines, @Nullable String lineEnding, @Nullable Writer target) {
        if (CollectionPlainWraps.isEmpty(lines) || target == null) {
            return;
        }
        try {
            IOUtils.writeLines(lines, lineEnding, target);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the lines to the target using the given line ending.
     *
     * @param lines The lines to write
     * @param lineEnding The line ending
     * @param target The target
     * @param charset The charset
     */
    public static void writeLines(@Nullable Collection<?> lines, @Nullable String lineEnding, @Nullable OutputStream target, @Nullable Charset charset) {
        if (CollectionPlainWraps.isEmpty(lines) || target == null) {
            return;
        }
        try {
            IOUtils.writeLines(lines, lineEnding, target, charset);
        } catch (Exception ignored) {
        }
    }

    /**
     * Writes the lines to the target using the given line ending.
     *
     * @param lines The lines to write
     * @param lineEnding The line ending
     * @param target The target
     * @param charset The charset
     */
    public static void writeLines(@Nullable Collection<?> lines, @Nullable String lineEnding, @Nullable OutputStream target, @Nullable String charset) {
        if (CollectionPlainWraps.isEmpty(lines) || target == null) {
            return;
        }
        try {
            IOUtils.writeLines(lines, lineEnding, target, CharsetPlainWraps.defaultCharsetName(charset));
        } catch (Exception ignored) {
        }
    }
}

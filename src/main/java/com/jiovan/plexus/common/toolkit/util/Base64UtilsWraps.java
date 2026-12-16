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


import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageOutputStream;
import jakarta.annotation.Nullable;
import org.apache.commons.codec.Charsets;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.lang3.StringUtils;
import com.jiovan.plexus.common.toolkit.constant.CharVariantConst;
import com.jiovan.plexus.common.toolkit.constant.RegexVariantConst;
import com.jiovan.plexus.common.toolkit.constant.StringVariantConst;
import com.jiovan.plexus.common.toolkit.model.BufferedImageModel;


/**
 * Utilities for Base64
 *
 * @author David Hsing
 *
 * @see org.apache.commons.codec.binary.Base64
 */
@SuppressWarnings({"unused", "BooleanMethodIsAlwaysInverted", "UnusedReturnValue"})
public abstract class Base64UtilsWraps {
    private static final Pattern IMAGE_PATTERN = Pattern.compile(RegexVariantConst.BASE64_IMAGE, Pattern.CASE_INSENSITIVE);

    /**
     * Decodes a Base64 encoded string or data URI to bytes.
     * <p>
     * When the text starts with a {@code data:} URI prefix, only the part after the first comma is decoded.
     *
     * @param text the Base64 encoded string, optionally with a data URI prefix
     *
     * @return decoded bytes, or {@code null} if the input is empty or has no Base64 payload
     */
    @Nullable
    public static byte[] decodeToBytes(@Nullable String text) {
        if (StringUtils.isEmpty(text)) {
            return null;
        }
        String base64 = StringUtilsWraps.startsWithIgnoreCase(text, StringVariantConst.DATA_COLON) ? StringUtils.substringAfter(text, CharVariantConst.COMMA) : text;
        if (StringUtils.isEmpty(base64)) {
            return null;
        }
        return Base64.decodeBase64(base64);
    }

    /**
     * Decode Base64 encoded string to UTF-8 string.
     *
     * @param text the Base64 encoded string
     *
     * @return decoded string, or null if input is empty
     */
    public static String decodeToString(@Nullable String text) {
        return decodeToString(text, StandardCharsets.UTF_8);
    }

    /**
     * Decode Base64 encoded string to string with specified charset.
     *
     * @param text the Base64 encoded string
     * @param charset the charset to use for decoding
     *
     * @return decoded string, or null if input is empty
     */
    public static String decodeToString(@Nullable String text, @Nullable Charset charset) {
        return StringUtils.isEmpty(text) ? text : StringUtils.toEncodedString(Base64.decodeBase64(text), charset);
    }

    /**
     * Encode string to Base64 using UTF-8 charset.
     *
     * @param text the string to encode
     *
     * @return Base64 encoded string, or null if input is empty
     */
    public static String encodeToString(@Nullable String text) {
        return encodeToString(text, StandardCharsets.UTF_8);
    }

    /**
     * Encode string to Base64 using specified charset.
     *
     * @param text the string to encode
     * @param charset the charset to use for encoding
     *
     * @return Base64 encoded string, or null if input is empty
     */
    public static String encodeToString(@Nullable String text, @Nullable Charset charset) {
        return StringUtils.isEmpty(text) ? text : Base64.encodeBase64String(text.getBytes(Charsets.toCharset(charset)));
    }

    /**
     * Encode string to Base64 bytes using UTF-8 charset.
     *
     * @param text the string to encode
     *
     * @return Base64 encoded bytes, or null if input is empty
     */
    @Nullable
    public static byte[] encodeToBytes(@Nullable String text) {
        return encodeToBytes(text, StandardCharsets.UTF_8);
    }

    /**
     * Encode string to Base64 bytes using specified charset.
     *
     * @param text the string to encode
     * @param charset the charset to use for encoding
     *
     * @return Base64 encoded bytes, or null if input is empty
     */
    @Nullable
    public static byte[] encodeToBytes(@Nullable String text, @Nullable Charset charset) {
        return StringUtils.isEmpty(text) ? null : Base64.encodeBase64(text.getBytes(Charsets.toCharset(charset)));
    }

    /**
     * Decodes a Base64 encoded image data URI to a raw image and its format name.
     *
     * @param base64 the Base64 encoded image data (with data URI prefix)
     *
     * @return the decoded image structure, or null when the input is not a valid image data URI
     *
     * @throws IOException if an I/O error occurs while reading the image
     */
    @Nullable
    public static BufferedImageModel decodeToImage(@Nullable String base64) throws IOException {
        byte[] imageBytes = decodeToImageBytes(base64);
        if (imageBytes == null) {
            return null;
        }
        String formatName = detectImageFormat(base64);
        if (StringUtils.isBlank(formatName)) {
            return null;
        }
        return new BufferedImageModel(ImageIO.read(new ByteArrayInputStream(imageBytes)), formatName);
    }

    /**
     * Decodes a Base64 encoded image data URI quietly (suppresses exceptions).
     *
     * @param base64 the Base64 encoded image data (with data URI prefix)
     *
     * @return the decoded image structure, or null when the input is invalid or an error occurs
     */
    @Nullable
    public static BufferedImageModel decodeToImageQuietly(@Nullable String base64) {
        try {
            return decodeToImage(base64);
        } catch (Exception ignored) {
        }
        return null;
    }

    /**
     * Decodes a Base64 encoded image data URI to the raw image bytes.
     *
     * @param base64 the Base64 encoded image data (with data URI prefix)
     *
     * @return the decoded image bytes, or null when the input is not a valid image data URI
     */
    @Nullable
    public static byte[] decodeToImageBytes(@Nullable String base64) {
        Matcher matcher = matchImageData(base64);
        return matcher == null ? null : Base64.decodeBase64(StringUtils.substring(base64, matcher.end()));
    }

    /**
     * Detects the ImageIO format name declared in a Base64 encoded image data URI.
     *
     * @param base64 the Base64 encoded image data (with data URI prefix)
     *
     * @return the format name, or null when the input is not a valid image data URI
     */
    @Nullable
    public static String detectImageFormat(@Nullable String base64) {
        if (StringUtils.isBlank(base64)) {
            return null;
        }
        Matcher matcher = matchImageData(base64);
        if (matcher == null) {
            return null;
        }
        return StringUtils.substring(base64, base64.indexOf(CharVariantConst.SLASH, matcher.start()) + 1, base64.indexOf(CharVariantConst.SEMICOLON, matcher.start()));
    }

    @Nullable
    public static Matcher matchImageData(@Nullable String base64) {
        if (StringUtils.isBlank(base64)) {
            return null;
        }
        Matcher matcher = IMAGE_PATTERN.matcher(base64);
        return matcher.lookingAt() && matcher.end() < base64.length() ? matcher : null;
    }

    /**
     * Write Base64 encoded image to output stream with optional resizing.
     * Supports data URI format (e.g., "data:image/png;base64,...").
     *
     * @param base64 the Base64 encoded image data (with data URI prefix)
     * @param stream the output stream to write the image
     * @param width the target width, or null/non-positive to keep the original size
     * @param height the target height, or null/non-positive to keep the original size
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     *
     * @throws IOException if an I/O error occurs
     */
    @SuppressWarnings({"DataFlowIssue", "RedundantSuppression"})
    public static boolean writeImage(@Nullable String base64, @Nullable ImageOutputStream stream, @Nullable Integer width, @Nullable Integer height) throws IOException {
        if (StringUtils.isBlank(base64) || stream == null) {
            return false;
        }
        BufferedImageModel imageStruct = decodeToImage(base64);
        if (imageStruct == null || imageStruct.getImage() == null) {
            return false;
        }
        BufferedImage originImage = imageStruct.getImage();
        int targetWidth = NumberUtilsWraps.isPositive(width) ? width : originImage.getWidth();
        int targetHeight = NumberUtilsWraps.isPositive(height) ? height : originImage.getHeight();
        BufferedImage targetImage = new BufferedImage(targetWidth, targetHeight, originImage.getType());
        targetImage.getGraphics().drawImage(originImage, 0, 0, targetWidth, targetHeight, null);
        ImageIO.write(targetImage, imageStruct.getFormat(), stream);
        return true;
    }

    /**
     * Write Base64 encoded image to file without resizing.
     *
     * @param base64 the Base64 encoded image data
     * @param file the target file
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     *
     * @throws IOException if an I/O error occurs
     */
    public static boolean writeImage(@Nullable String base64, @Nullable File file) throws IOException {
        return writeImage(base64, file, false, null, null);
    }

    /**
     * Write Base64 encoded image to file without resizing.
     *
     * @param base64 the Base64 encoded image data
     * @param file the target file
     * @param append whether to append to existing file
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     *
     * @throws IOException if an I/O error occurs
     */
    public static boolean writeImage(@Nullable String base64, @Nullable File file, boolean append) throws IOException {
        return writeImage(base64, file, append, null, null);
    }

    /**
     * Write Base64 encoded image to file with optional resizing.
     *
     * @param base64 the Base64 encoded image data
     * @param file the target file
     * @param append whether to append to existing file
     * @param width the target width, or null/non-positive to keep the original size
     * @param height the target height, or null/non-positive to keep the original size
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     *
     * @throws IOException if an I/O error occurs
     */
    public static boolean writeImage(@Nullable String base64, @Nullable File file, boolean append, @Nullable Integer width, @Nullable Integer height) throws IOException {
        if (StringUtils.isBlank(base64) || file == null) {
            return false;
        }
        FileUtilsWraps.forceMkdirParent(file, !append);
        return writeImage(base64, FileUtilsWraps.openImageOutputStream(file, true), width, height);
    }

    /**
     * Write Base64 encoded image to file quietly (suppresses exceptions).
     *
     * @param base64 the Base64 encoded image data
     * @param file the target file
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     */
    public static boolean writeImageQuietly(@Nullable String base64, @Nullable File file) {
        return writeImageQuietly(base64, file, false, null, null);
    }

    /**
     * Write Base64 encoded image to file quietly (suppresses exceptions).
     *
     * @param base64 the Base64 encoded image data
     * @param file the target file
     * @param append whether to append to existing file
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     */
    public static boolean writeImageQuietly(@Nullable String base64, @Nullable File file, boolean append) {
        return writeImageQuietly(base64, file, append, null, null);
    }

    /**
     * Write Base64 encoded image to file quietly with optional resizing (suppresses exceptions).
     *
     * @param base64 the Base64 encoded image data
     * @param file the target file
     * @param append whether to append to existing file
     * @param width the target width, or null/non-positive to keep the original size
     * @param height the target height, or null/non-positive to keep the original size
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     */
    public static boolean writeImageQuietly(@Nullable String base64, @Nullable File file, boolean append, @Nullable Integer width, @Nullable Integer height) {
        try {
            return writeImage(base64, file, append, width, height);
        } catch (Exception ignored) {
        }
        return false;
    }

    /**
     * Write Base64 encoded image to output stream without resizing.
     *
     * @param base64 the Base64 encoded image data
     * @param stream the output stream to write the image
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     *
     * @throws IOException if an I/O error occurs
     */
    public static boolean writeImage(@Nullable String base64, @Nullable ImageOutputStream stream) throws IOException {
        return writeImage(base64, stream, null, null);
    }

    /**
     * Write Base64 encoded image to output stream quietly (suppresses exceptions).
     *
     * @param base64 the Base64 encoded image data
     * @param stream the output stream to write the image
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     */
    public static boolean writeImageQuietly(@Nullable String base64, @Nullable ImageOutputStream stream) {
        return writeImageQuietly(base64, stream, null, null);
    }

    /**
     * Write Base64 encoded image to output stream quietly with optional resizing (suppresses exceptions).
     *
     * @param base64 the Base64 encoded image data
     * @param stream the output stream to write the image
     * @param width the target width, or null/non-positive to keep the original size
     * @param height the target height, or null/non-positive to keep the original size
     *
     * @return {@code true} when the image was written successfully; {@code false} otherwise
     */
    public static boolean writeImageQuietly(@Nullable String base64, @Nullable ImageOutputStream stream, @Nullable Integer width, @Nullable Integer height) {
        try {
            return writeImage(base64, stream, width, height);
        } catch (Exception ignored) {
        }
        return false;
    }
}

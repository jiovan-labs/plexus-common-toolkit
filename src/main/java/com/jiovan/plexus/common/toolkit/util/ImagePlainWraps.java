/*
 * Copyright (c) 2026 Jiovan Ltd. All rights reserved.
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


import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import javax.imageio.ImageIO;
import jakarta.annotation.Nullable;
import org.apache.commons.lang3.StringUtils;


/**
 * Utilities for image scaling and encoding
 *
 * @author David Hsing
 */
@SuppressWarnings({"unused", "UnusedReturnValue"})
public abstract class ImagePlainWraps {
    private static final String DEFAULT_FORMAT_NAME = "png";    // $NON-NLS-1$

    /**
     * Scale the given image to fit within the expected bounds, preserving the aspect ratio.
     *
     * <pre>
     *     width and height both given  -&gt; fit within the bounds, preserving the aspect ratio
     *     width only                   -&gt; scale to the width, computing the height proportionally
     *     height only                  -&gt; scale to the height, computing the width proportionally
     *     neither given                -&gt; return the source image unchanged
     * </pre>
     *
     * @param image The source image, may be {@code null}
     * @param width The expected width, may be {@code null}
     * @param height The expected height, may be {@code null}
     *
     * @return The scaled image, or the source image when no scaling is needed
     */
    @Nullable
    public static BufferedImage scaleImage(@Nullable BufferedImage image, @Nullable Integer width, @Nullable Integer height) {
        if (image == null || (width == null && height == null)) {
            return image;
        }
        int sourceWidth = image.getWidth();
        int sourceHeight = image.getHeight();
        if (sourceWidth <= 0 || sourceHeight <= 0) {
            return image;
        }
        int targetWidth;
        int targetHeight;
        if (width != null && height != null && width > 0 && height > 0) {
            double ratio = Math.min((double) width / sourceWidth, (double) height / sourceHeight);
            targetWidth = Math.max(1, (int) Math.round(sourceWidth * ratio));
            targetHeight = Math.max(1, (int) Math.round(sourceHeight * ratio));
        } else if (width != null && width > 0) {
            targetWidth = width;
            targetHeight = Math.max(1, (int) Math.round(sourceHeight * ((double) targetWidth / sourceWidth)));
        } else if (height != null && height > 0) {
            targetHeight = height;
            targetWidth = Math.max(1, (int) Math.round(sourceWidth * ((double) targetHeight / sourceHeight)));
        } else {
            return image;
        }
        if (targetWidth == sourceWidth && targetHeight == sourceHeight) {
            return image;
        }
        BufferedImage result = new BufferedImage(targetWidth, targetHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D graphics = result.createGraphics();
        graphics.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        graphics.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
        graphics.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        graphics.drawImage(image, 0, 0, targetWidth, targetHeight, null);
        graphics.dispose();
        return result;
    }

    /**
     * Encode the given image into bytes with the given ImageIO format name.
     *
     * @param image The image, may be {@code null}
     * @param formatName The ImageIO format name, {@code png} is used when blank
     *
     * @return The encoded bytes, or {@code null} on failure
     */
    @Nullable
    public static byte[] imageToBytes(@Nullable BufferedImage image, @Nullable String formatName) {
        if (image == null) {
            return null;
        }
        try (ByteArrayOutputStream stream = new ByteArrayOutputStream()) {
            return ImageIO.write(image, StringUtils.defaultIfBlank(formatName, DEFAULT_FORMAT_NAME), stream) ? stream.toByteArray() : null;
        } catch (Exception ignored) {
        }
        return null;
    }
}

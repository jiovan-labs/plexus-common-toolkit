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

package com.jiovan.plexus.common.toolkit.enumeration;


import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * Enumerations of common image file extensions and their mime types
 *
 * @author David Hsing
 *
 * @see "https://www.iana.org/assignments/media-types/media-types.xhtml"
 */
@AllArgsConstructor
@Getter
@SuppressWarnings("unused")
public enum ImageMimeType implements KeyValueEnum<String, String> {
    PNG("png", "image/png"),    // $NON-NLS-1$
    JPG("jpg", "image/jpeg"),    // $NON-NLS-1$
    JPEG("jpeg", "image/jpeg"),    // $NON-NLS-1$
    GIF("gif", "image/gif"),    // $NON-NLS-1$
    BMP("bmp", "image/bmp"),    // $NON-NLS-1$
    WEBP("webp", "image/webp"),    // $NON-NLS-1$
    APNG("apng", "image/apng"),    // $NON-NLS-1$
    SVG("svg", "image/svg+xml"),    // $NON-NLS-1$
    TIF("tif", "image/tiff"),    // $NON-NLS-1$
    TIFF("tiff", "image/tiff"),    // $NON-NLS-1$
    ICO("ico", "image/x-icon"),    // $NON-NLS-1$
    HEIC("heic", "image/heic"),    // $NON-NLS-1$
    HEIF("heif", "image/heif"),    // $NON-NLS-1$
    AVIF("avif", "image/avif");    // $NON-NLS-1$

    private final String key;
    private final String value;
}

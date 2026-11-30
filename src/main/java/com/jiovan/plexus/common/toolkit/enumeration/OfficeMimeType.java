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

package com.jiovan.plexus.common.toolkit.enumeration;


import lombok.AllArgsConstructor;
import lombok.Getter;


/**
 * Enumerations of Microsoft Office mime types
 *
 * @author David Hsing
 *
 * @see "http://filext.com/faq/office_mime_types.php"
 */
@AllArgsConstructor
@Getter
@SuppressWarnings("unused")
public enum OfficeMimeType implements KeyValueEnum<String, String> {
    WORD_DOC("doc", "application/msword"),    // $NON-NLS-1$ // $NON-NLS-2$
    WORD_DOT("dot", "application/msword"),    // $NON-NLS-1$ // $NON-NLS-2$
    WORD_DOCX("docx", "application/vnd.openxmlformats-officedocument.wordprocessingml.document"),    // $NON-NLS-1$ // $NON-NLS-2$
    WORD_DOTX("dotx", "application/vnd.openxmlformats-officedocument.wordprocessingml.template"),    // $NON-NLS-1$ // $NON-NLS-2$
    WORD_DOCM("docm", "application/vnd.ms-word.document.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    WORD_DOTM("dotm", "application/vnd.ms-word.template.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLS("xls", "application/vnd.ms-excel"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLT("xlt", "application/vnd.ms-excel"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLA("xla", "application/vnd.ms-excel"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLSX("xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLTX("xltx", "application/vnd.openxmlformats-officedocument.spreadsheetml.template"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLSM("xlsm", "application/vnd.ms-excel.sheet.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLTM("xltm", "application/vnd.ms-excel.template.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLAM("xlam", "application/vnd.ms-excel.addin.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    EXCEL_XLSB("xlsb", "application/vnd.ms-excel.sheet.binary.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPT("ppt", "application/vnd.ms-powerpoint"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_POT("pot", "application/vnd.ms-powerpoint"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPS("pps", "application/vnd.ms-powerpoint"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPA("ppa", "application/vnd.ms-powerpoint"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPTX("pptx", "application/vnd.openxmlformats-officedocument.presentationml.presentation"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_POTX("potx", "application/vnd.openxmlformats-officedocument.presentationml.template"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPSX("ppsx", "application/vnd.openxmlformats-officedocument.presentationml.slideshow"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPAM("ppam", "application/vnd.ms-powerpoint.addin.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPTM("pptm", "application/vnd.ms-powerpoint.presentation.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_POTM("potm", "application/vnd.ms-powerpoint.template.macroEnabled.12"),    // $NON-NLS-1$ // $NON-NLS-2$
    POWERPOINT_PPSM("ppsm", "application/vnd.ms-powerpoint.slideshow.macroEnabled.12");    // $NON-NLS-1$ // $NON-NLS-2$

    private final String key;
    private final String value;
}

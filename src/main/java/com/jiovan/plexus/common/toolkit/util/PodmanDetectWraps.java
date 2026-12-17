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


import java.io.File;
import java.nio.file.Path;


/**
 * Utilities for detecting Podman
 *
 * @author David Hsing
 */
@SuppressWarnings("unused")
public abstract class PodmanDetectWraps {
    private static final String PODMAN_ENV_FILE = "/run/.containerenv";    // $NON-NLS-1$
    private static final String CGROUP_FILE = "/proc/self/cgroup";    // $NON-NLS-1$
    private static final String LIBPOD = "libpod";    // $NON-NLS-1$
    private static final String PODMAN = "podman";    // $NON-NLS-1$
    private static final String CONTAINER = "CONTAINER";    // $NON-NLS-1$

    /**
     * Check if current process is running inside a Podman container
     *
     * @return true if running in Podman, false otherwise
     */
    public static boolean isInPodman() {
        return new File(PODMAN_ENV_FILE).isFile() || FilePlainWraps.containsAnyIgnoreCase(Path.of(CGROUP_FILE), LIBPOD) || StringUtilsWraps.equalsAnyIgnoreCase(EnvVariableWraps.getVariable(CONTAINER), PODMAN);
    }
}

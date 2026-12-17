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
import org.apache.commons.lang3.StringUtils;


/**
 * Utilities for detecting Docker
 *
 * @author David Hsing
 */
@SuppressWarnings("unused")
public abstract class DockerDetectWraps {
    private static final String DOCKER_ENV_FILE = "/.dockerenv";    // $NON-NLS-1$
    private static final String CGROUP_FILE = "/proc/self/cgroup";    // $NON-NLS-1$
    private static final String DOCKER = "docker";    // $NON-NLS-1$
    private static final String DOCKER_HOST = "DOCKER_HOST";    // $NON-NLS-1$
    private static final String DOCKER_CONTAINER = "DOCKER_CONTAINER";    // $NON-NLS-1$

    /**
     * Check if current process is running inside a Docker container
     *
     * @return true if running in Docker, false otherwise
     */
    public static boolean isInDocker() {
        return new File(DOCKER_ENV_FILE).exists() || FilePlainWraps.containsAnyIgnoreCase(Path.of(CGROUP_FILE), DOCKER) || StringUtils.isNotBlank(EnvVariableWraps.getVariable(DOCKER_CONTAINER));
    }

    /**
     * Retrieve Docker host from environment
     *
     * @return Docker host or null if not available
     */
    public static String getDockerHost() {
        String host = EnvVariableWraps.getVariable(DOCKER_HOST);
        return StringUtils.isBlank(host) ? null : host;
    }
}

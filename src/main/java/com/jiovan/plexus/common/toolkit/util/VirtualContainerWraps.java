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


import java.nio.file.Path;


/**
 * Unified entry point for detecting whether the current process runs inside a container
 *
 * <p>Detection itself requires no special mounts. When callers subsequently use {@link OshiDetectWraps}
 * to read host hardware information, host paths such as {@code /host/sys/class/dmi/id/board_serial}
 * must be volume-mapped into the container; see the class documentation of {@link OshiDetectWraps}
 * for the full list of required mappings.</p>
 *
 * @author David Hsing
 */
@SuppressWarnings("unused")
public abstract class VirtualContainerWraps {
    private static final String CGROUP_FILE = "/proc/self/cgroup";    // $NON-NLS-1$
    private static final String CONTAINERD = "containerd";    // $NON-NLS-1$
    private static final String CRIO = "crio";    // $NON-NLS-1$
    private static final String LXC = "lxc";    // $NON-NLS-1$
    private static final String CONTAINER = "CONTAINER";    // $NON-NLS-1$

    /**
     * Check if current process is running inside a container managed by Docker, Podman, Kubernetes,
     * containerd, CRI-O, LXC, OpenVZ or systemd-nspawn
     *
     * <p>Runtimes that expose no cgroup keyword and no marker file cannot be detected reliably.</p>
     *
     * @return true if running in a container, false otherwise
     */
    public static boolean isInContainer() {
        return DockerDetectWraps.isInDocker() || PodmanDetectWraps.isInPodman() || KubernetesDetectWraps.isInKubernetes() || FilePlainWraps.containsAnyIgnoreCase(Path.of(CGROUP_FILE), CONTAINERD, CRIO, LXC) || checkContainerEnvVar();
    }

    /**
     * Check the generic CONTAINER variable with meaningful values only, so flags such as {@code false} are not mistaken for a container
     */
    private static boolean checkContainerEnvVar() {
        return StringUtilsWraps.equalsAnyIgnoreCase(EnvVariableWraps.getVariable(CONTAINER), "docker", "podman", CONTAINERD, "cri-o", LXC, "openvz", "systemd-nspawn", "true", "1");    // $NON-NLS-1$ // $NON-NLS-2$ // $NON-NLS-3$ // $NON-NLS-4$ // $NON-NLS-5$ // $NON-NLS-6$ // $NON-NLS-7$ // $NON-NLS-8$
    }
}

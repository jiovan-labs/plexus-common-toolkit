# 容器内读取宿主机硬件信息：镜像挂载要求

## 适用范围

`plexus-common-toolkit` 中的 `OshiDetectWraps` 提供以下四个方法：

| 方法 | 用途 |
|---|---|
| `getCpuSerials()` | CPU 序列号 |
| `getBaseboardSerials()` | 主板 / 产品序列号 |
| `getMacAddresses()` | 网卡 MAC 地址 |
| `getDiskSerials()` | 磁盘序列号 |

在容器环境中，这些方法会**优先读取宿主机映射进来的文件**；读不到时才回退到 OSHI 原生检测（此时拿到的是容器自身的视图，而不是宿主机信息）。

## 工作原理

```text
VirtualContainerWraps.isInContainer() == true
    → 读取 /host/... 下的宿主机文件
    → 有有效值则返回
    → 否则回退 OSHI 原生检测
```

注意两个前提：

1. **挂载是硬要求**：`/host/...` 是本项目约定的挂载点，Docker / Kubernetes 默认都不会创建这些路径，必须在启动容器时显式映射。
2. **检测必须命中**：只有容器运行时被 `VirtualContainerWraps.isInContainer()` 识别时才会走宿主机文件。若检测漏判（例如 cgroup v2 下既没有运行时标记文件、也没有相关环境变量），即使挂载了也不会被读取，而是直接回退到 OSHI 原生检测。

## 必须映射的路径

| 宿主机路径 | 容器内路径 | 对应方法 |
|---|---|---|
| `/proc/cpuinfo` | `/host/proc/cpuinfo` | `getCpuSerials()` |
| `/sys/class/dmi/id/board_serial` | `/host/sys/class/dmi/id/board_serial` | `getBaseboardSerials()` |
| `/sys/class/dmi/id/product_serial` | `/host/sys/class/dmi/id/product_serial` | `getBaseboardSerials()` |
| `/sys/class/net` | `/host/sys/class/net` | `getMacAddresses()` |
| `/sys/block` | `/host/sys/block` | `getDiskSerials()` |

映射目标路径**必须逐字一致**，代码里没有备用的查找路径。

## Docker 示例

```bash
docker run -d \
  -v /proc/cpuinfo:/host/proc/cpuinfo:ro \
  -v /sys/class/dmi/id/board_serial:/host/sys/class/dmi/id/board_serial:ro \
  -v /sys/class/dmi/id/product_serial:/host/sys/class/dmi/id/product_serial:ro \
  -v /sys/class/net:/host/sys/class/net:ro \
  -v /sys/block:/host/sys/block:ro \
  your-image:tag
```

`docker-compose.yml`：

```yaml
services:
  app:
    image: your-image:tag
    volumes:
      - /proc/cpuinfo:/host/proc/cpuinfo:ro
      - /sys/class/dmi/id/board_serial:/host/sys/class/dmi/id/board_serial:ro
      - /sys/class/dmi/id/product_serial:/host/sys/class/dmi/id/product_serial:ro
      - /sys/class/net:/host/sys/class/net:ro
      - /sys/block:/host/sys/block:ro
```

Kubernetes 中使用 `hostPath` 卷挂载到同样的 `mountPath` 即可。

## 权限说明

- 建议全部使用 **只读挂载**（`:ro`），工具类只读取这些文件。
- DMI 文件（`/sys/class/dmi/id/*`）在多数 Linux 发行版上是 `0400 root:root`，容器进程通常需要以 root 运行或有相应能力才能读取。
- 启用 SELinux 的主机可能需要追加 `:Z` 或 `:z` 标记。
- 宿主机上 `product_serial` 本身可能是占位值（例如 `To be filled by O.E.M.`），并不能保证是唯一的机器标识。

## 验证映射是否生效

进入容器后执行：

```bash
ls -l /host/sys/class/dmi/id/board_serial
cat /host/sys/class/dmi/id/board_serial
```

若文件不存在或报 `Permission denied`，说明挂载缺失或权限不足，`OshiDetectWraps` 将读不到宿主机序列号。

## 故障表现

读取失败**不会抛异常**：文件不存在或不可读时，底层返回 `null`，该条序列号被跳过；若所有值都为空，方法静默回退到 OSHI 原生检测。因此漏配挂载在生产环境里通常表现为“序列号一直是容器自己的值”，而不是报错——这也是打包镜像时必须显式检查这一步的原因。

## 其它环境

- **完整虚拟机（KVM / VMware 等）**：`/host/sys` 不会自动存在；即使直接读取 VM 自身的 DMI，拿到的也是虚拟硬件信息，不是物理宿主机。获取物理宿主机信息需要 hypervisor 提供的通道（如 VMware Tools、cloud-init metadata），本项目不覆盖。
- **未挂载的容器**：四个方法均返回 OSHI 从容器自身读取的结果，通常为空或虚拟值。

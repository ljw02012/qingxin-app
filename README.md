# 清心 · 戒色助手（Android / Kotlin / Jetpack Compose）

**中文** | [English](README.en.md)

隐私政策：[中文](docs/PRIVACY_POLICY.zh-CN.md) · [English](docs/PRIVACY_POLICY.en.md)

一个**不联网、纯本地**的戒色打卡与自我管理 App。

## 功能

- **打卡计数**：大字号显示坚持天数，里程碑进度（1/3/7/14/21/30/60/90/180/365 天）
- **破戒记录**：记录诱因（无聊/压力/深夜/社交媒体…）、冲动强度 1–5、备注
- **今日心情**：每天 1–5 分打卡，14 天趋势折线图
- **统计复盘**：成功率、最佳纪录、诱因排行、里程碑、历史记录
- **急救模式**：呼吸动画引导 + 转移注意力活动清单 + 正向反馈
- **每日提醒**：自定义时间的打卡通知；高危时段（如 23:00–1:00）提醒
- **莫奈取色**：Android 12+ 跟随壁纸动态取色（Material You），可关闭
- **Material 3 Expressive 风格**：圆润形状、大标题、宽字重对比
- **数据导出**：一键导出 JSON（系统分享），数据永不上传

## 环境要求

- Android Studio Ladybug 或更新（AGP 8.7.3 / Kotlin 2.0.21）
- JDK 17
- minSdk 26（Android 8.0+），targetSdk 35

## 构建

用 Android Studio 打开 `qingxin/` 目录，等待 Gradle 同步后直接运行（同步时 Studio 会自动补齐 Gradle Wrapper）。

命令行编译（工程未附带 wrapper，需本机装好 JDK 17 + Gradle 8.10+）：

```
gradle :app:assembleDebug
```

产物在 `app/build/outputs/apk/debug/app-debug.apk`。

## 技术栈

| 模块 | 选型 |
| --- | --- |
| UI | Jetpack Compose + Material 3 |
| 主题 | dynamicColorScheme（莫奈）+ 青竹绿兜底配色 |
| 存储 | Room（破戒记录 / 心情）+ DataStore（设置） |
| 提醒 | WorkManager 每日通知 |
| 导出 | kotlinx.serialization JSON + 系统分享 |

## 项目结构

```
app/src/main/java/com/qingxin/app/
├── MainActivity.kt          # 入口，主题装配
├── QingXinApplication.kt    # 依赖容器 + 通知渠道
├── data/                    # Room、DataStore、导出
├── domain/                  # 统计计算、里程碑
├── notify/                  # 每日提醒（WorkManager）
└── ui/
    ├── theme/               # M3 主题、莫奈取色、形状、字体
    ├── home/                # 首页：打卡、破戒记录、心情
    ├── stats/               # 统计：图表、里程碑、历史
    ├── panic/               # 急救：呼吸动画、转移活动
    ├── settings/            # 设置：主题、提醒、导出
    └── components/          # 图表与通用卡片
```

## 隐私

- 清单中**没有 INTERNET 权限**，应用无法联网
- 所有数据存在本机 Room / DataStore，卸载即删除
- 文案不评判、不说教；复发记录保留历史，不清零

## 后续可加（未包含在 v1）

- 桌面小组件（天数展示）
- 冲动即时记录（不重置计数的" urge 日志"）
- 加密备份
- 内容屏蔽（需无障碍 / VPN，涉及商店审核政策，慎入）

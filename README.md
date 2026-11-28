# 清心 · 戒色助手

**中文** | [English](README.en.md)

> 不联网、纯本地的戒色打卡与自我管理 Android App
> Kotlin · Jetpack Compose · Material 3 · 莫奈动态取色

## 📱 应用截图

| 首页 · 打卡计数 | 统计 · 数据复盘 | 急救 · 呼吸干预 |
| :---: | :---: | :---: |
| ![首页](docs/screenshots/home.jpg) | ![统计](docs/screenshots/stats.jpg) | ![急救](docs/screenshots/panic.jpg) |

## ✨ 功能

- **打卡计数** —— 大字号显示坚持天数，里程碑进度（1/3/7/14/21/30/60/90/180/365 天）
- **破戒记录** —— 记录诱因（无聊 / 压力 / 深夜 / 社交媒体…）、冲动强度 1–5、备注
- **今日心情** —— 每天 1–5 分打卡，近 14 天心情趋势折线图
- **统计复盘** —— 成功率、最佳纪录、诱因排行、里程碑、完整历史
- **急救模式** —— 呼吸引导动画（4 秒吸 / 呼）+ 转移注意力活动清单 + 正向反馈
- **每日提醒** —— 自定义时间的打卡通知；高危时段（如 23:00–1:00）额外提醒
- **莫奈动态取色** —— Material You 跟随壁纸取色（Android 12+），可关闭
- **自选主题色** —— 关闭莫奈取色后可从 6 套配色中选择：竹青 / 海蓝 / 靛紫 / 玫红 / 琥珀 / 青碧
- **悬浮液态玻璃 Dock** —— 玻璃质感悬浮导航栏，紧凑 / 标准 / 宽大 3 档可调
- **Material 3 Expressive** —— 圆润形状、大标题、宽字重对比
- **数据导出** —— 一键导出 JSON，通过系统分享发送

## 🛠 技术栈

| 模块 | 选型 |
| --- | --- |
| UI | Jetpack Compose + Material 3 |
| 主题 | Monet `dynamicColorScheme` + 6 套手调配色 |
| 存储 | Room（记录 / 心情）+ DataStore（设置） |
| 提醒 | WorkManager 每日通知 |
| 导出 | kotlinx.serialization JSON + 系统分享 |

## 🚀 构建

环境要求：Android Studio Ladybug+（AGP 8.7.3 / Kotlin 2.0.21）、JDK 17、minSdk 26。

```bash
./gradlew :app:assembleDebug
```

产物在 `app/build/outputs/apk/debug/app-debug.apk`。

## 📂 项目结构

```
app/src/main/java/com/qingxin/app/
├── MainActivity.kt          # 入口，主题装配
├── QingXinApplication.kt    # 依赖容器 + 通知渠道
├── data/                    # Room、DataStore、JSON 导出
├── domain/                  # 统计计算、里程碑
├── notify/                  # 每日提醒（WorkManager）
└── ui/
    ├── theme/               # M3 主题、莫奈取色、6 套种子配色、形状、字体
    ├── home/                # 首页：打卡、破戒记录、心情
    ├── stats/               # 统计：图表、里程碑、历史
    ├── panic/               # 急救：呼吸动画、转移活动
    ├── settings/            # 设置：主题色、Dock 档位、提醒、导出
    └── components/          # 图表与通用卡片
```

## 🔒 隐私

- 清单中**没有 INTERNET 权限**，应用无法联网
- 所有数据只存在本机 Room / DataStore，卸载即删除
- 只申请通知权限（用于每日提醒），可拒绝
- 无广告、无统计 SDK、无第三方追踪

文案设计原则：**不评判、不说教**。复发不是清零，是了解自己的数据。

## 📋 路线图（v2）

- 桌面小组件（天数常驻桌面）
- 冲动日志（不重置计数的临时记录）
- 加密备份
- 玻璃 Dock 真背景模糊（Android 12+）

## License

基于 [MIT License](LICENSE) 开源发布，可自由使用、修改、分发。

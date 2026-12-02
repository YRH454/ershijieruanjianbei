# 对话界面的设计参考

对话页参考了 Google Android 的 [Jetchat 示例截图](https://github.com/android/compose-samples/blob/main/readme/screenshots/Jetchat.png)：双方沿同一条头像列排列，日期分隔消息组，消息正文和底部操作分行。这里使用 Mika 自己的 Compose 实现、头像、图标和任务状态，没有引入示例的照片、贴纸、演示对话或代码。

测试包使用项目已有的 `devInstall` 设置，与原版独立安装。重新构建：`./gradlew -PdevInstall :app:assembleDebug`。

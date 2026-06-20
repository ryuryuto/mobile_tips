1. 自定义gradle

参考书签的网页，自己下载gradle，指定位置，新建一个项目：

a. 在settings里指定gradle repository

b. 指定自定义jdk

c. 指定自定义gradle版本



经过这个配置那么就不再使用项目的下的`gradle\wrapper\gradle-wrapper.properties`



通常Android Studio还会自动下载对应版本的gradle-version-src.zip文件，可以提前下载好，放到 `gradle repository目录\caches\modules-2\files-2.1\gradle\gradle\8.13\随机数\`

<br/>

2. 项目设置国内源

修改project目录下的`settings.gradle.kts`，在`repositories` 已有的仓库前面添加， 包括 `pluginManagement` 和  `dependencyResolutionManagement` 两部分都要加上

```kotlin
//阿里云
maven {
    url = uri("https://maven.aliyun.com/repository/public")
}
maven {
    url = uri("https://maven.aliyun.com/repository/google")
}
maven {
    url = uri("https://maven.aliyun.com/repository/gradle-plugin")
}

// 华为云镜像
maven {
    url = uri("https://repo.huaweicloud.com/repository/maven/")
}

// 腾讯云镜像
maven {
    url = uri("https://mirrors.cloud.tencent.com/nexus/repository/maven-public/")
}
```

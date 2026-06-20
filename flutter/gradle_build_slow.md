1. 使用国内源 包括cernet和aliyun

2. Check the **build.gradle** file in the **android** directory of your project.
   Replace the repository URLs with faster mirrors (e.g., Maven mirrors 
   like https://maven.aliyun.com/repository/google or 
   https://maven.aliyun.com/repository/jcenter).

3. If the build is still slow, run *./gradlew clean* in the **android** directory to clear cached files.

4. Execute *./gradlew build --info* to identify which dependencies are causing delays.

5. Modify the **build.gradle** files of the problematic dependencies to use faster mirrors.

6. After making changes, re-run *./gradlew assembleDebug*.

These steps should help resolve issues and successfully execute the Gradle task.

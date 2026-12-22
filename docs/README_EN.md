# DBeaver Agent 26

## Dependencies

Since this project uses code from DBeaver, you need to obtain some DBeaver packages.
Place the following packages in the `lib` folder and update `pom.xml`.

- `com.dbeaver.lm.api` - Core for licensing
- `org.jkiss.utils` - Provides some components for generating licenses

## How to use

Simply run `mvn package` to build.
Rename the generated `dbeaver-agent-26.3-SNAPSHOT-jar-with-dependencies.jar` to `dbeaver-agent.jar` and place it in the DBeaver installation directory.

Run `java -cp "./dbeaver-agent.jar:plugins/*" com.dbeaver.agent.Main` to generate the license key.

Modify `dbeaver.ini` in the DBeaver installation directory to add the following parameters:

- Add the following lines above `-vmargs`:

  ```ini
  -vm
  <Your JRE25/JDK25 Java path, such as /usr/lib/jvm/java-25-openjdk-amd64/bin/java>
  ```

  > You can also omit the `-vm` parameter to use the system's default Java, or download JRE25 and use it to replace the JRE in the installation directory.
  > 
  > On Windows, use `javaw.exe` to avoid opening a console window.

- Add the following line below `-vmargs`:

  ```ini
  -javaagent:<Your jar path, such as ./dbeaver-agent.jar>
  ```

For example:

```ini
-startup
plugins/org.eclipse.equinox.launcher_1.7.100.v20251111-0406.jar
--launcher.library
plugins/org.eclipse.equinox.launcher.gtk.linux.x86_64_1.2.1500.v20250801-0854
-vm
/usr/lib/jvm/java-25-openjdk-amd64/bin/java
-vmargs
-javaagent:./dbeaver-agent.jar
-XX:+IgnoreUnrecognizedVMOptions
-Dosgi.requiredJavaVersion=21
-Xms128m
-Xmx2048m
```

## Team Docker

Rename the generated `dbeaver-agent-26.3-SNAPSHOT-jar-with-dependencies.jar` to `dbeaver-agent.jar` and place it in the `team` directory.

## Supported Versions

The following are the versions that have been tested:

- 26.1.0 (Windows, Ubuntu)
- 26.2.0 (Windows, Ubuntu)
- 26.2.0.1 (Windows, Ubuntu)
- 26.3.0 (Windows, Ubuntu)

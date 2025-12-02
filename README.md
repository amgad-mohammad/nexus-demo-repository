# 📦 Nexus Demo — Build & Deploy Java Spring Boot App Using Maven + Nexus

This demo shows how to **build and deploy** a Java Spring Boot web application using **Maven** as the build automation tool and **Nexus Repository Manager** as the artifact repository.

---

## 🚀 1. Build the Application

Run the following Maven command:

```bash
mvn clean install
```

This command:

- Cleans previous builds  
- Compiles the application  
- Runs unit tests  
- Packages the application into a JAR file  

After the build completes, the generated artifact will be:

```
nexus-demo-0.0.1-SNAPSHOT.jar
```

---

## 🐳 2. Install Nexus Repository Manager

Nexus was installed locally using **Docker**:

```bash
docker run -d -p 8081:8081 --name nexus sonatype/nexus3
```

---

## 🗃️ 3. Create a Private Nexus Repository

Inside Nexus:

1. Navigate to **Repositories**
2. Create a hosted Maven repository  
   Example name:
   ```
   java-web-app-repository
   ```

---

## 🔐 4. Configure Maven Credentials (settings.xml)

Create or edit the file:

```
~/.m2/settings.xml
```

Add Nexus credentials and repository configuration:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<settings xmlns="http://maven.apache.org/SETTINGS/1.0.0"
          xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
          xsi:schemaLocation="http://maven.apache.org/SETTINGS/1.0.0
                              http://maven.apache.org/xsd/settings-1.0.0.xsd">

  <servers>
    <server>
      <id>nexus-releases</id>
      <username>admin</username>
      <password>########</password>
    </server>
    <server>
      <id>nexus-snapshots</id>
      <username>admin</username>
      <password>########</password>
    </server>
  </servers>

  <mirrors>
    <mirror>
      <id>nexus</id>
      <mirrorOf>*</mirrorOf>
      <url>http://localhost:8081/repository/java-web-app-repository/</url>
    </mirror>
  </mirrors>

  <profiles>
    <profile>
      <id>nexus</id>
      <repositories>
        <repository>
          <id>central</id>
          <url>http://central</url>
          <releases><enabled>true</enabled></releases>
          <snapshots><enabled>true</enabled></snapshots>
        </repository>
      </repositories>
    </profile>
  </profiles>

</settings>
```

---

## 🔗 5. Configure Maven to Upload Artifacts (pom.xml)

Add the following `distributionManagement` section in **pom.xml**:

```xml
<distributionManagement>
    <repository>
        <id>nexus-releases</id>
        <name>Nexus Release Repository</name>
        <url>http://localhost:8081/repository/maven-releases/</url>
    </repository>

    <snapshotRepository>
        <id>nexus-snapshots</id>
        <name>Nexus Snapshot Repository</name>
        <url>http://localhost:8081/repository/maven-snapshots/</url>
    </snapshotRepository>
</distributionManagement>
```

> **Note:**  
> The `<id>` values (`nexus-releases`, `nexus-snapshots`) **must match** the IDs defined in the `<servers>` section of `settings.xml`.

---

## 📤 6. Deploy Artifact to Nexus

Deploy the application to your private Nexus repository using:

```bash
mvn deploy
```

This command uploads your artifact to the correct Nexus repository depending on whether it’s a **snapshot** or a **release** build.

---


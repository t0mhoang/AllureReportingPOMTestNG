*** Seeing how Allure Reports looks and works...
1).Created New MVN Project and updated the pom.xml w/ required Dependencies
  -TestNG
  -Selenium Java
  -Webdrivermanager
  -Allure-TestNG
Also add this plugin after dependencies:
  <build> 
 <plugins>
 
 <plugin>
  <groupId>org.apache.maven.plugins</groupId>
  <artifactId>maven-compiler-plugin</artifactId>
  <version>3.11.0</version>
  <configuration>
    <source>${maven.compiler.source}</source>
    <target>${maven.compiler.source}</target>
  </configuration>
</plugin>

 
 <plugin>
    <groupId>org.apache.maven.plugins</groupId>
    <artifactId>maven-surefire-plugin</artifactId>
    <version>3.2.5</version>
    <configuration>
        <forkCount>1</forkCount>
        <reuseForks>true</reuseForks>
        <debugForkedProcess>true</debugForkedProcess>
    </configuration>
</plugin>

 </plugins>
    </build>

2). Download Maven & Allure Binaries then set bin path in System variables
3). Check Maven & Allure versions
    - mvn --version
    - allure --version
4). Create TestNG Test Cases then run as "Test" class
5). After finish creating and running "Test" class, right click on the "Test.java" inside ethe Package explorer >> TestNG >> convert to TestNG
    -Will see testng.xml file created under pom.xml
    -Right-click and run the file
    -Should see "allure-results" folder get created in project (if it doesn't then refresh the project)
5). Then, after running testng.xml file, right-click the "allure-results" folder properties... 
    -open file explore Location
    -in the file explore URL type "cmd" and enter to open command prompt
    -run command below in command prompt:
    allure serve

/*
Maven Goals :- Maven Goals are used to perform various storages of the project build 
lifecycle.
===================================================================================
Clean :- Deletes the target directory to remove previously compiled files.
===================================================================================
Compile :-
=> Compiles the source code of the project.
=> Converts .java files into .class files.
=> Generate the target directory to store compiled .class file.
===================================================================================
Test :- Execute the project's unit tests.
test = compile + test
===================================================================================
Package :- Packages the project into a JAR or WAR file(depending on project type.)
package = compile + test + package 
mvn clean package :- The final .jar or .war file is stored in the target/directory.


$ mvn <goals>
$vi pom.xlm
Note :- add Java maven-compiler-plugins and version 17 in pom.xml file after junit dependency
$mvn compile
$ ls -l target
$ mvn clean (delete target folder)
$ ls -l
$ mvn test (compile + test)
$ mvn clean
$ mvn package (compile + test + package)
$ mvn clean package

*/

public class TJ_04_Maven_Goals{

}
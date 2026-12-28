/*
Maven Repositories
Central Repository (Official Online Repo)
Local Repository (On your machine)
Remote Repository (Company or Third-party Server)


            Maven Central Repo
                    | |
                 Local Repo 
                   |  |
            Maven App(pom.xml)
            
Maven App(pom.xml)==>Local Repo==>Maven Central Repo==>Local Repo==>Maven App(pom.xml)

=======================================================================================
1.Local Repository (On Your Machine)
=> This is the .m2/repository folder in your computer
=> It's where Maven Stores downloaded dependencies so it doesn't re-download them every time.
=> If a dependency is already here, maven uses it directly.
=======================================================================================
2.Central Repository (==Offline Online Repo)
=>This is Maven's official public repository hosted online:
https://repo.maven.apache.org/maven2
=> It contains millions of open-sources libraries.
=> If Somethings is not in your local repo, maven look here next.
========================================================================================
3.Remote Repository (Company or Third-Party Server)
=>These are additional repos definded in pom.xml or settings.xml
=>Often used by companies or private teams to host internal jars.
=> Maven checks these before or after central, depending on config. 



*/

public class TJ_08_Maven_Repositories{

}
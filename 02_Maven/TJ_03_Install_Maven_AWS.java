/*
Step1: Login in AWS Account ==> EC2 
Step2: $chmod 400 "telusko.pem"
Step3:- $ ssh -i "telusko.pem" ec2-user@ec2-3-109-186-136.ap-south-1.compute.amazonaws.com
Step4:- yes
Step5:- $ whoami
Step6:- $ sudo yum install maven => yes
Step7:- $ mvn -v && java --version
Step8:- $ mvn archetype:generate -DgroupId=com.telusko (name of the company)
                                 -DartifactedId=telusko-app (name of the project)
                                 -DarchetypeArtifactId=maven-archetype-quickstart (stand-alone application)
                                 -DarchetypeVersion=1.0 (application version)
                                 -DinteractiveMode=false
Step9:- $ ls -l /home/ec2/telusko-app  (src folder & pom file)
Step10:-$ ls -l /home/ec2/telusko-app/src (main & test folder)
Step11:-$ cat /home/ec2/telusko-app/src/main/java/com/App

Step 12 :- maven terminologies
Archetype 
GroupID
ArtifactID
Version
Packaging Type

maven Dependencies
Maven Goals
Maven Repositories







*/

public class TJ_03_Install_Maven_AWS{

}
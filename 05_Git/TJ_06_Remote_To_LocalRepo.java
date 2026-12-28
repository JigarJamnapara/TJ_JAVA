/*
Step 1:- Go to Project Dirctory 
Step 2:- git status
Step 3:- git branch -M main

---------How to connect Local Repo to Remote Repo  with https method
Step 4:- git clone https://github.com/JigarJamnapara/TJ_JAVA.git

---------How to connect Local Repo to Remote Repo  with ssh method
Step 5:- ssh-keygen -o 
Generating public/private ed25519 key pair.
Enter file in which to save the key (/home/jigar/.ssh/id_ed25519): keygen_pass
Enter passphrase for "keygen_pass" (empty for no passphrase): 
Enter same passphrase again: 
Your identification has been saved in keygen_pass
Your public key has been saved in keygen_pass.pub
The key fingerprint is:
SHA256:Hxw5uAWSZE9GuP2UC754vOOd1myvSuPOVCaK/vZDTT8 jigar@E6530
The key's randomart image is:
+--[ED25519 256]--+
|     .++=        |
|     .o= o .     |
|       oo =.     |
|      . o+oo.    |
|       .S+++o.   |
|       ..o+=. E  |
|      .o.o=o   . |
|     .. **oo+    |
|      .=+*O+.o.  |
+----[SHA256]-----+

Step 6:- ls -a
jigar@E6530:~$ ls -l .ssh/
total 8
-rw------- 1 jigar jigar   0 Aug 12 11:44 authorized_keys
-rw------- 1 jigar jigar 399 Oct  4 23:27 id_ed25519
-rw-r--r-- 1 jigar jigar  93 Oct  4 23:27 id_ed25519.pub

Step 7:- jigar@E6530:~$ cat .ssh/id_ed25519.pub
jigar@E6530:~$ cat .ssh/id_ed25519.pub 
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIDPDQGiab1ElAPnDkB7x8WND4ouUhbz8Nc/t71llp5tK jigar@E6530

Step 8:- Go to https://github.com/settings/
settings => SSH and GPG Keys => Add New SSH Keys
Step 9:- Paste Key in Key area text box
ssh-ed25519 AAAAC3NzaC1lZDI1NTE5AAAAIDPDQGiab1ElAPnDkB7x8WND4ouUhbz8Nc/t71llp5tK jigar@E6530

Step 10:- git remote add origin git@github.com:JigarJamnapara/TJ_JAVA.git

Step 11:- git push -u origin main 

Step 12:- git remote -v
jigar@E6530:~/Documents/Telusko_JAVA$ git remote -v
origin	git@github.com:JigarJamnapara/TJ_JAVA.git (fetch)
origin	git@github.com:JigarJamnapara/TJ_JAVA.git (push)


*/


public class TJ_06_Remote_To_LocalRepo{

}
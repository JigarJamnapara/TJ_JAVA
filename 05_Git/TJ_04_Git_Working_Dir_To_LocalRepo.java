/*
All Command of Working Directorty to Local Repository(.git)





Step 1:- git status
jigar@E6530:~/Documents/Telusko_JAVA$ git status
On branch main

No commits yet

Untracked files:
  (use "git add <file>..." to include in what will be committed)
	.metadata/
	.vscode/
	Access_Modifiers/
	TJ_03_First.java
	TJ_21_ClassObjectThory.java
	TJ_22_ClassObject.java
	TJ_23_JDKJVMTheory.java
nothing added to commit but untracked files present (use "git add" to track)

Step 2:- git add TJ_03_First.java

Step 3:-  git status
jigar@E6530:~/Documents/Telusko_JAVA$ git status
On branch main

No commits yet

Changes to be committed:
  (use "git rm --cached <file>..." to unstage)
	new file:   TJ_03_First.java


Step 3:-  git log
jigar@E6530:~/Documents/Telusko_JAVA$ git log
fatal: your current branch 'main' does not have any commits yet

Step 4:- git commit -m "My First commit"
jigar@E6530:~/Documents/Telusko_JAVA$ git commit -m "My First commit"
[main (root-commit) 45a80b2] My First commit
 1 file changed, 6 insertions(+)
 create mode 100644 TJ_03_First.java

Step 5:- git status

Step 6:- git log
jigar@E6530:~/Documents/Telusko_JAVA$ git log
commit 45a80b2b5a5fe68f41b49ffb4731357d05c20ba7 (HEAD -> main)
Author: jigar <jigar.jamnapara@gmail.com>
Date:   Mon Dec 21 19:20:15 2026 +0530

    My First commit

Step 6:- git commit -a -m "My second commit"

Step 7:- git diff
Step 8:- git diff --staged
Step 9:- git add .
Step 10:- git status
jigar@E6530:~/Documents/Telusko_JAVA$ git status
On branch main
nothing to commit, working tree clean



*/

public class  TJ_04_Git_Working_Dir_To_LocalRepo{

}
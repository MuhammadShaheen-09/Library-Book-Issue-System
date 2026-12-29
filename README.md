# Library Book Issue System

Java Swing assignment for Software Construction & Development (SESD3242), Assignment 3.

## Run in VS Code
1. Install JDK 21 or newer and Microsoft's Extension Pack for Java.
2. Extract this folder, then open it with **File > Open Folder** in VS Code.
3. Open `src/library/LibraryApp.java` and click **Run** over the main method (or press F5 and pick the library launcher).
4. For the automated backend tests, run `src/library/ValidationTest.java`.

Alternatively, in VS Code's PowerShell terminal use:
```powershell
New-Item -ItemType Directory -Force bin | Out-Null
$sourceFiles = @(Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
javac -encoding UTF-8 -d bin $sourceFiles
java -cp bin library.LibraryApp
java -cp bin library.ValidationTest
```

## Validation scenarios
- EmptyFieldException: blank required student, roll, title or date.
- InvalidRollNumberException: non-digit or zero roll number.
- InvalidDateException: malformed/impossible date, or return date earlier than issue date.
- NullSelectionException: no category or book edition selected.
- NumberFormatException: numeric roll number too large for a Java long.
- finally: updated Operation Completed status after every issue attempt.

The form's **Issue Book** button displays confirmation or an error with JOptionPane. Reset clears inputs and restores default dates; Exit closes the window. Issues are validated and confirmed in memory; persistent storage was not specified. Numeric roll field is an assignment-specific rule. Use a sample numeric value such as 10081, not an alphanumeric university ID.

## Submit on GitHub
Create a **public** empty GitHub repository named e.g. `library-book-issue-system`.
Capture actual screenshots of the running form, successful issue and each error dialog. Save them under `screenshots/`. Add the completed Word report under `docs/` and include the actual public repository URL in it.

In Git Bash opened in this folder:
```bash
git init
git add .
git commit -m "Implement library issue system and exception handling"
git branch -M main
git remote add origin https://github.com/YOUR-USERNAME/library-book-issue-system.git
git push -u origin main
```

If submitting in a team, each person must contribute/commit their own work from their own GitHub account. Add each contribution on the assignment title page. Submit the completed Word report to the portal with the working public GitHub URL.

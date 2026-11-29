## Goal
The goal of this project is to create a journaling program. With the mental health crisis getting worse and worse every single day, the need for help only increases. Since not everybody has access to therapy or a trusted person they can talk to, journaling is usually the next best option. This program provides a wide selection of topics that the user can rant about, and will automatically format and store the file in the user's computer once they are done typing. The program will also automatically date the entry so that tracking progress is easier and more convenient for the user. 

## MVP Scope
- A menu with a wide selection of sections that the user can write about. (Ex. thoughts, feelings, people, etc).
- A way to track the date and correctly date the journal entry.
- Correctly store the user's journal entry after they are done writing.
- Correctly receives input from the user and formats the entry in a way that is convenient and easy to read.

## Future Plans
- Figuring out the specifics on the formatting of the template (font size, font, etc.)
- Allowing the user to pick his or her own font so that the journal entries feel more personalized.
- Allowing the user to pick a theme for the journal that goes beyond just font and font size. Maybe like the color of the background or even the color of the text.

## Tech Stack
- Java
- No external libraries. All the libraries I need can be found in Java.
- .txt files
- Java library (java.time for date, java.nio for storing files, java.swing to create UIs, java.io for file reading, java.util for ArrayLists).

## Roadmap
[x] Created Main.java that welcomes the user when the program launches.  
[x] Created JournalSection.java that lays the basic foundation for what a section is.  
[x] Brainstormed all the different sections that should be in the program.  
[x] Created SectionLibrary.java which stores all of these different sections.  
[x] Created JournalApp.java which creates a UI for all the sections.  
[x] Created JournalEditor.java which creates the UI where the user the can type the entry.  
[x] Created FileManager.java which stores the files in the user's computer.  
[x] Made small tweaks in the UI to make it more pleasing to view.  
[x] Finalized the way each individual entry were to be formatted.  
[ ] Added personalization options for the user.

## Installation Instructions
1. Download IntelliJ Idea at www.jetbrains.com/idea/download/
2. Open the terminal on your computer. 
3. Type: git clone https://github.com/Pingery/MyJournal.git 
4. Running the step above will save a folder titled "MyJournal" to your computer.
5. Open IntelliJ Idea and click the "Open" button.
6. Find and double click the "MyJournal" folder. This should load all the code into IntelliJ. 
7. In the left menu, enter the "src" folder and go to "Main.java". 
8. Click the run button at the top to run the program.

## Demo
Link: https://youtu.be/DQ_6-O3VSW0

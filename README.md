Course: CSC2820 – Data Structures

Project: Programming Project 6

Language: Java

Professor: Wendy-Minton

Student: Kyan Abreu Rezende Neto 

## Summary of the Project
This project is a streamlined approach for recommending movies. Users may input the title of a film and get a list of related films based on summary descriptions.

The software compares movie descriptions and finds the most related films using cosine similarity and a Bag of Words model.

## Principal Elements
A hash table with automatic resizing is used to store words and their frequencies in a linked dictionary.
WordBag computes cosine similarity, counts word frequencies, and reads movie synopses.
The movie collection is stored in a corpus that identifies the most related films.
The recommendation software is run by the recommender, which also manages user input.
How to Run

Open the project folder in Visual Studio Code.

Open the terminal.

Compile the Java files:

mkdir -p bin
javac -d bin $(find src -name "*.java")

Run the program:

java -cp bin Recommender

Enter index.txt when prompted.

Enter a movie title to receive recommendations.

Dataset

The project includes a smaller movie dataset for testing. The index.txt file contains the movie information used by the recommender system.

Project Requirements

This project implements the main requirements from Phases I, II, and III of Programming Project 6.

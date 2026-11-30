import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import datastructures.list.LinkedList;


/**
 * This is the main driver for solving the document distance problem for
 * a pair of documents.
 * @author Wendy-Beth Minton
 */
 public class Recommender
 {
   private static final Scanner INPUT = new Scanner(System.in);
   /**
    * Loads the corpus from the corpus file and adds each
    * document to the corpus.
    *
    * @param corpusName the name of the corpus to load.
    * @return a new Corpus containing all the documents.
    * @throws FileNotFoundException if the corpus file could not be found.
    */
   public static Corpus loadCorpus(String corpusName) throws FileNotFoundException
   {
     String line;
     String[] entry;

     Corpus corpus = new Corpus();
     try (Scanner in = new Scanner(new File(corpusName)))
     {
       while (in.hasNextLine())
       {
         line = in.nextLine();
         entry = line.split("#", 2);
         if (entry.length == 2)
           corpus.addDocument(entry[0].trim(), entry[1].trim());
       }
     }

     return corpus;
   }

   /**
    * Runs the very simple Read, Evaluate, Print, Loop (REPL). This
    * continually prompts the user for a title and lists the recommended
    * titles
    *
    * @param corpus the corpus representing the collection of documents.
    */
   public static void doREPL(Corpus corpus)
   {
     String title = "";
     int k = 5;
     Scanner scan = INPUT;
     LinkedList<Option> options = new LinkedList<>();

     // Run the standard read, parse, evaluate loop.
     while (!title.equals(".quit"))
     {
       System.out.print("> ");
       title = scan.nextLine();
       title = title.toLowerCase();

       // If the user didn't ask to quit, try to process the title.
       if (!title.equals("") && !title.equals(".quit") && !title.equals(".set-k"))
          System.out.println(corpus.getTopKRecommendations(title, k));
       if(title.equals(".set-k"))
       {
         do {
           System.out.print("Enter a positive value for k: ");
           k = Integer.valueOf(scan.nextLine());
         } while (k <= 0);
       }
     }
   }

   public static void main(String[] args)
   {
    Scanner scan = INPUT;
    String collection;
    Corpus corpus = new Corpus();

     // Prompt for the corpus to load.
     System.out.print("Please enter the name of the collections file: ");
     collection = scan.nextLine();
     try
     {
       corpus = loadCorpus(collection);
     }
     catch (FileNotFoundException ex)
     {
       System.out.println("Error: " + collection + " not found.");
       ex.printStackTrace();
       System.exit(1);
     }


     // Allow the user to get recommendations from the corpus.
     System.out.println("To quit interaction, type .quit at the prompt.");
     System.out.println("To set the value of k use .set-k at the prompt.");
     doREPL(corpus);
   }
 }

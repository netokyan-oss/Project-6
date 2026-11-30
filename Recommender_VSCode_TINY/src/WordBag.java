import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import datastructures.dictionary.LinkedDictionary;

/**
 * Stores word frequencies from a document.
 */
public class WordBag
{
  private LinkedDictionary<String, Double> wordVec;
  private int uniqueWords;
  private int totalWords;
  private int totalLines;

  /** Creates an empty word bag. */
  public WordBag()
  {
    wordVec = new LinkedDictionary<>();
    uniqueWords = 0;
    totalWords = 0;
    totalLines = 0;
  }

  /**
   * Loads a text document and counts its words.
   * @param fname the file to load.
   * @throws FileNotFoundException if the file cannot be opened.
   */
  public void loadDocument(String fname) throws FileNotFoundException
  {
    try (Scanner input = new Scanner(new File(fname)))
    {
      while (input.hasNextLine())
      {
        String line = input.nextLine();
        totalLines++;
        String[] words = line.split("\\s+");
        for (String raw : words)
        {
          String word = raw.toLowerCase().replaceAll("^[^a-z0-9]+|[^a-z0-9]+$", "");
          if (!word.isEmpty())
          {
            Double old = wordVec.getValue(word);
            if (old == null)
            {
              wordVec.add(word, 1.0);
              uniqueWords++;
            }
            else
              wordVec.add(word, old + 1.0);
            totalWords++;
          }
        }
      }
    }
  }

  /**
   * Computes the angle in radians between this document and another.
   * @param bag the other word bag.
   * @return the cosine angle in radians, or pi/2 if either bag is empty.
   */
  public double getSimilarity(WordBag bag)
  {
    if (bag == null || isEmpty() || bag.isEmpty())
      return Math.PI / 2.0;
    double dot = 0.0;
    Object[] keys = wordVec.getKeys();
    for (Object keyObject : keys)
    {
      String key = (String) keyObject;
      Double other = bag.wordVec.getValue(key);
      if (other != null)
        dot += wordVec.getValue(key) * other;
    }
    double denominator = norm() * bag.norm();
    if (denominator == 0.0)
      return Math.PI / 2.0;
    double cosine = Math.max(-1.0, Math.min(1.0, dot / denominator));
    return Math.acos(cosine);
  }

  private double norm()
  {
    double sum = 0.0;
    for (Object keyObject : wordVec.getKeys())
    {
      double value = wordVec.getValue((String) keyObject);
      sum += value * value;
    }
    return Math.sqrt(sum);
  }

  /** Empties the word bag and resets its counters. */
  public void clear()
  {
    wordVec.clear();
    uniqueWords = 0;
    totalWords = 0;
    totalLines = 0;
  }

  /** @return true when no words are stored. */
  public boolean isEmpty()
  {
    return totalWords == 0;
  }

  /** @return a summary of the document. */
  @Override
  public String toString()
  {
    return totalLines + " Lines, " + totalWords + " words, " +
           uniqueWords + " unique words.";
  }
}

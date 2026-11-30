import java.io.FileNotFoundException;
import datastructures.dictionary.LinkedDictionary;
import datastructures.list.LinkedList;
import datastructures.tree.BinarySearchTree;

/**
 * A collection of movie synopsis documents.
 */
public class Corpus
{
  private LinkedDictionary<String, WordBag> collection;

  /** Creates an empty corpus. */
  public Corpus()
  {
    collection = new LinkedDictionary<>();
  }

  /**
   * Loads a document and adds it to the corpus under its title.
   * @param label the movie title.
   * @param fileName the synopsis file.
   * @throws FileNotFoundException if the synopsis cannot be opened.
   */
  public void addDocument(String label, String fileName)
      throws FileNotFoundException
  {
    WordBag bag = new WordBag();
    bag.loadDocument(fileName);
    collection.add(label, bag);
  }

  /**
   * Finds up to k other documents with the smallest cosine angle.
   * @param title the title to find recommendations for.
   * @param k maximum number of recommendations.
   * @return recommendations in order from most to least similar.
   */
  public LinkedList<Option> getTopKRecommendations(String title, int k)
  {
    LinkedList<Option> result = new LinkedList<>();
    if (k <= 0 || collection.isEmpty())
      return result;

    String matchedTitle = null;
    WordBag target = null;
    for (Object keyObject : collection.getKeys())
    {
      String key = (String) keyObject;
      if (key.equalsIgnoreCase(title))
      {
        matchedTitle = key;
        target = collection.getValue(key);
        break;
      }
    }
    if (target == null)
      return result;

    BinarySearchTree<Option> ranking = new BinarySearchTree<>();
    for (Object keyObject : collection.getKeys())
    {
      String key = (String) keyObject;
      if (!key.equals(matchedTitle))
      {
        double angle = target.getSimilarity(collection.getValue(key));
        ranking.add(new Option(key, angle));
      }
    }

    LinkedList<Option> sorted = ranking.sort();
    int count = Math.min(k, sorted.getLength());
    for (int i = 1; i <= count; i++)
      result.insert(result.getLength() + 1, sorted.getEntry(i));
    return result;
  }
}

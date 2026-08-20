import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;

/**
 * Loads generic-knowledge statements from a tab-separated file into an
 * {@link AVLTree}, and supports querying that tree by term. Also runs a
 * benchmark that measures insert/search operation counts across a range
 * of sample sizes (see {@link #arrayApp(String)}).
 */
public class DataBase {

    private static int[] sampleSizes = {5, 10, 50, 100, 500, 1000, 5000, 10000, 50000};
    private static int[] searchCounts = new int[sampleSizes.length];
    private static int[] insertCounts = new int[sampleSizes.length];
    private static Statements[] word = new Statements[50000];
    private static int n = 0;
    private static AVLTree<Statements> leaf = null;

    private DataBase() {
    }

    /**
     * Reads a tab-separated knowledge base file (term, sentence, confidence
     * score per line) and inserts every entry into a fresh AVL tree.
     * @param file path to the knowledge base file
     * @return the populated tree
     */
    public static AVLTree<Statements> populate(String file) {
        AVLTree<Statements> tree = new AVLTree<Statements>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] statements = line.split("\t");
                String term = statements[0];
                String sentence = statements[1];
                float score = Float.parseFloat(statements[2]);
                Statements branch = new Statements(term, sentence, score);
                tree.insert(branch);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        leaf = tree;
        return leaf;
    }

    /**
     * Looks up each term in the given query file (one term per line) against
     * the most recently populated tree, printing the matching statement or a
     * not-found message for every query.
     * @param query path to a file containing one search term per line
     */
    public static void queryData(String query) {
        try (BufferedReader reader = new BufferedReader(new FileReader(query))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Statements word = new Statements(line, null, 0);
                BinaryTreeNode<Statements> nodeSearch = leaf.find(word);
                if (nodeSearch != null)
                {
                    Statements nodeData = nodeSearch.data;
                    System.out.println("Term: "+nodeData.getTerm()+", Sentence: "+nodeData.getSentence()+", Score: "+nodeData.getScore());
                } else
                {
                    System.out.println("Term: "+line+" was not found in the data set.");
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Same lookup as {@link #queryData(String)} but silent (no console
     * output), used by {@link #arrayApp(String)} so that per-term results
     * don't flood the console during benchmarking.
     * @param query path to a file containing one search term per line
     */
    public static void QueryData(String query) {
        try (BufferedReader reader = new BufferedReader(new FileReader(query))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Statements word = new Statements(line, null, 0);
                leaf.find(word);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Benchmarks {@link AVLTree} insert/search cost across the sample sizes
     * in {@link #sampleSizes}: for each size, builds a tree from that many
     * (randomly shuffled) entries, queries it against every entry in the
     * knowledge base, and reports average insert/search counts per
     * operation. Results are printed to stdout for {@code REPORT.pdf}.
     * @param file path to the knowledge base file used both as the entry
     *             pool and as the query source
     */
    public static void arrayApp(String file) {
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] statements = line.split("\t");
                String term = statements[0];
                String sentence = statements[1];
                float score = Float.parseFloat(statements[2]);
                Statements branch = new Statements(term, sentence, score);
                word[n] = branch;
                n++;
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        System.out.println("SAMPLE SIZES");
        System.out.println(Arrays.toString(sampleSizes) + "\n");

        for (int i = 0; i < sampleSizes.length; i++) {
            AVLTree<Statements> tree = new AVLTree<>();
            for (int j = 0; j < sampleSizes[i]; j++) {
                tree.insert(word[j]);
            }
            leaf = tree;
            QueryData("GenericsKB.txt");
            insertCounts[i] = AVLTree.getX() / sampleSizes[i];
            searchCounts[i] = AVLTree.getI() / 50000;
            System.out.println("Sample Size: " + sampleSizes[i]);
            System.out.println("Insert Count: " + insertCounts[i]);
            System.out.println("Search Count: " + searchCounts[i] + " "+"\n");
            AVLTree.setI();
            AVLTree.setX();
            Collections.shuffle(Arrays.asList(word));
        }
    }
}

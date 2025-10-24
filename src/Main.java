import java.util.HashMap;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;

/**
 * @author  Matt Rueben
 */
public class Main
{
    public static void main(String[] args)
    {
        int highestStartingNumber = 20;

        /*
        At first, we don't know where the distribution will be non-zero.
        Letting a SortedMap handle that.
         */
        SortedMap<Integer, Integer> counts = new TreeMap<>(); // Or ConcurrentSkipListMap.

        int collatzNumber;
        for (int startingNumber = 1; startingNumber <= highestStartingNumber; startingNumber++)
        {
            collatzNumber = startingNumber;
            updateCounts(counts, startingNumber);
            while (collatzNumber != 1)
            {
                collatzNumber = doCollatzStep(collatzNumber);
                updateCounts(counts, collatzNumber);
            }
        }
        // Traverse and print.
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            Integer number = entry.getKey();
            Integer count = entry.getValue();
            System.out.println("Number: " + number + ", Count: " + count);
        }
    }


    private static void updateCounts(SortedMap<Integer, Integer> counts, int key)
    {
        Integer currentCount = counts.get(key);
        if (currentCount == null)
        {
            currentCount = 0;
        }
        counts.put(key, currentCount + 1);
    }


    private static int doCollatzStep(int before)
    {
        int after;
        if (before % 2 == 0) // If even.
        {
            after = before / 2;
        }
        else // If odd.
        {
            after = (before * 3) + 1;
        }
        return after;
    }
}

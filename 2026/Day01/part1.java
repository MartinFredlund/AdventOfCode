import java.io.FileReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.List;
import java.io.FileNotFoundException;

public class part1 {
    public static void main(String[] args) throws FileNotFoundException{
        Scanner in = new Scanner(new FileReader("input.txt"));

        Map<String, Integer> map = new HashMap<>();
        while(in.hasNext()){
            String nexVal = in.next();

            map.put(nexVal, map.getOrDefault(nexVal, 0) +1);
        }
        List<Map.Entry<String, Integer>> top3 = map.entrySet().stream()
        .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
        .limit(3).toList();
        int ans = 1;
        for (Map.Entry<String, Integer> e : top3) {
            ans *= Integer.parseInt(e.getKey());
        }
        System.out.println("Answer: " + ans);
    }
}
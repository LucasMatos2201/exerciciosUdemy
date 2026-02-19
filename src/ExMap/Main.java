package ExMap;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(System.in);
        Map<String,Integer> candidates = new HashMap<>();
        System.out.print("Enter file full path:");
        String url = sc.nextLine();
        try (BufferedReader br = new BufferedReader(new FileReader(url))){
            String line;
            while ((line = br.readLine()) != null) {
                String[] all = br.readLine().split(",");
                String name = all[0];
                Integer votes = Integer.parseInt(all[1]);
                if (candidates.containsKey(name)){
                    Integer pastVotes = candidates.get(name);
                    candidates.put(name, pastVotes+votes);
                }
                else{
                    candidates.put(name,votes);
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Alex Blue:"+candidates.get("Alex Blue"));
        System.out.println("Maria Green:"+candidates.get("Maria Green"));
        System.out.println("Bob Brown:"+candidates.get("Bob Brown"));
        sc.close();
    }
}

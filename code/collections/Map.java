import java.util.Map;
import java.util.HashMap;

class Main {

  public static void main(String[] args) { 
    Map<Integer,Integer> map = new HashMap<>();

    map.put(1,1);
    map.put(1,map.getOrDefault(1,0)+1);
    map.remove(1);
    if(map.containsKey(1)) {
      System.out.println("Key is present");
    } else {
      System.out.println("Key is not present");
    }
    for(Map.Entry<Integer,Integer> it: map.entrySet()) {
      int key = it.getKey();
      int value = it.getValue();

      System.out.println("Key: " + key + " " + "Value: " + value);
    }
  }
}

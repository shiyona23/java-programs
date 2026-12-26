// Character Frequency Counting 
// eg: programming, banana,....
// count the character frq 
//Hashmap -->key = character, Value = frequency /count
//banana
// key  value
// a   = 3
// b   = 1
// n   = 2
// put = add key and value
// get =return key value 
//contains = check key is already exist 
//keySet = return all keys 

import java.util.HashMap;
import java.util.Map;
class Hash{
    public static void main(String[]args){
        String s = "banana";
        HashMap<Character, Integer>map = new HashMap<>();
        // access string character 
        // access each character 
        for (int i =0;i<s.length();i++) {
            //access currect character 
            char ch = s.charAt(i);
            // check hashmap have the character 
            if (map.containsKey(ch)) {
                //if hashmap have the key take existing count 
                map.put(ch,map.get(ch)+1);
            } else {
                //if character come first time , store count as 1
                map.put(ch,1);
            }
        }
        for (char key : map.keySet()){
            System.out.println(key+"="+map.get(key));
        }
    }
}

public class Javareverse {
    public static void main(String[] args) {
        String str="Java is very easy";
        String[] words=str.split(" ");
        System.out.print("Reverse:");
        for (int i = 0; i < words.length; i++) {
       StringBuilder sb = new StringBuilder(words[i]);
            System.out.print(sb.reverse() + " ");
}
}
}

      
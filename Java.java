//StringBuilder 
class Stringbuilder{
    public static void main(String[]args){
        StringBuilder sb = new StringBuilder("Java");
        //append - ending add
        sb.append(" Programming");
        System.out.println("Append:"+sb);
        //insert  add given index 
        sb.insert(4," Language");
        System.out.println("Insert:"+sb);
        //delete 
        sb.delete(4,13);
        System.out.println("Delete:"+sb);
        //reverse 
        sb.reverse();
        System.out.println("Reverse:"+sb);
        //replace
        sb.replace(0,4,"Code");
        System.out.println("Replace:"+sb);
        //length
        System.out.println("Length:"+sb.length());
    }
}
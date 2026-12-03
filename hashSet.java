import java.util.HashSet;

public class hashSet {  
    public static void main(String[] args){
        HashSet<Integer> set = new HashSet<>();
        // as their is no repetaion of elements and no fix place of element , we do all the things on the basis of value not index .
        set.add(10);
        set.add(550);
        set.add(60);
        set.add(10);        // repetation of element is not allowed .
        set.add(90);
        set.remove(550);    

        System.out.println(set);
    }

}

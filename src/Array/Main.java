package Array;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Arrayss arr=new Arrayss();
//        int []numbers=new int[5];
//        numbers[0]=9;
//        numbers[1]=4;
        int []numbers2={2,6,38,7,9};
        //arr.input(numbers);
        //arr.update(numbers2,6,99);
        arr.delete(numbers2,2);



        //  numbers[2]=9;
       // arr.traversal(numbers2);
        arr.reverse_traversal(numbers2);

       // System.out.println(Arrays.toString(numbers));

    }
}

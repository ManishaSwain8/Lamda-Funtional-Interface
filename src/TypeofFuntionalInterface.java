import java.util.function.*;
public class TypeofFuntionalInterface {
    public static void main(String[] args) {
        Function<Integer,Integer> square=x->x*x;
        System.out.print(square.apply(7));

        Consumer<Integer> prints=x->System.out.print(x);
                prints.accept(9);

         Supplier<Double> sup=()-> Math.random();
         System.out.print(sup.get());
    }

}

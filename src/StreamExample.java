import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamExample {
    public static void main(String[] args) {
        //practice-------------------------------------
        /*
        List<Integer> numbers=new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        numbers.add(4);

        numbers.stream()
                .filter((x)->x>1)
                .map((x)->x+1)
                .forEach(System.out::print);

       Stream.iterate(2,(z->z+2))
               .limit(10)
               .forEach(System.out::print);
        IntStream s = IntStream.of(1, 2, 3, 4, 5);
                s.forEach(System.out::print);

                */
        //intermediate funtion----------------------------
        List<Integer> list=new ArrayList<>();
        list=List.of(7,9,6,8,5,1);

        list.stream()
                .filter((x)->(x>0))
                .filter((x)->x%2==0)
                .map((x)->x+2)
                .forEach(System.out::println);
        System.out.println("----");
        List<List<Integer>> list1=List.of(List.of(3,6),List.of(5,9));
        list1.stream()
                .flatMap(x->x.stream())
                .map((x)->x+2)
                .forEach(System.out::println);
        System.out.println("---p-");
        list.stream()
                .peek(System.out::println) //hepls in debugging to check how the stream looks after certain oprtaion
                .sorted((a,b)->b-a) //dcending (statefull) it needs all element t osort. So elemt stays in sorted till end of retirval then sorts it
                .distinct() //gives unique value (stateful)
                .forEach(System.out::println);
        System.out.println("----");
        Stream.iterate(9,x->x+1)//infinite
                .skip(2) //skip 2 element form first
                .limit(5)
                .forEach(x->System.out.println(x));
        System.out.println("----");
        //mapToInt() ,mapToLong ,mapToDouble

        //terminal oprtaion

        //forEach
        //toList
        //collector: it says we can collect streams in multiple ways
        List<Integer> list3=List.of(7,8,8,9,10,6,5,1);
        List<Integer> list4=list.stream()
                .map(x->x*2)
                .collect(Collectors.toList());
        /*Set<Integer> list4=list.stream()
                .map(x->x*2)
                .collect(Collectors.toSet());
        list4.add(0);*/ //(mutuable )as earlier with onlytoList ,we cannot add any next value due to immutablility
        System.out.println(list4);

        //reduce() -conevrt stream to single value,takes binary oprator
        Optional<Integer> sum=list3.stream()
                .reduce((a,b)->a+b);
        System.out.println(sum);
        //IF dont want optional
        int sum3=list3.stream()
                .reduce(1,(a,b)->a+b); //identity says to start that point 1
        System.out.println(sum3);

        //count

        long num=list.stream()
                .filter(x->x%2==0)
                .count();
        System.out.println(num);

        //findFirst()- sort circuting
        Optional<Integer> num9=list.stream()
                .filter(x->x%2==0)
                //.findFirst();
                        .findAny(); //benofit is when we use parallel stream
        System.out.println(num9);

        //anMatch()
        boolean num7=list.stream()
                .filter(x->x>1)
                //.anyMatch(x->x%2==0);
                       .allMatch(x->x%2==0);
                               //.noneMatch(x->x%2==0);//no elemt that full fills the condition
        System.out.println(num7);
        //premitive stream methods-SUM ,MAX,AVERAGE,MIN these are not avaliable in streams but premitive stream
        System.out.println("----");
        //mapToInt

        int sum7=list3.stream()
                .filter(x->x>1)
                .mapToInt(x->x)
                .sum();
        System.out.println(sum7);

        OptionalInt sum9=list3.stream()
                .mapToInt(x->x)
                        .max();
        System.out.println(sum9);

        OptionalDouble sum6=list3.stream()
                .mapToInt(x->x)
                        .average();
        System.out.println(sum6);

        //Collector interface-collect stream and perform action
        //Collectors utility class-it has methods that gives collector methods
        //toList,toSet,toMap

        List<Integer> list8=new ArrayList<>(List.of(1,2,4,6));
        Set<Integer> list9=list8.stream()
                .map(x->x+1)
                .collect(Collectors.toSet());
        System.out.println(list9);

        List<String> list11=new ArrayList<>(List.of("k","jj","jh","2","lll"));
        Map<Integer,List<String>> list12=list11.stream()
                //.collect(Collectors.toMap(x->x.length(),x->x));
                        .collect(Collectors.groupingBy(x->x.length()));
        System.out.println(list12);

        //groupingBy() groups based on key--^
        //partionBy
        List<Integer> lis=new ArrayList<>(List.of(1,2,4,6,9));
        Map<Boolean,List<Integer> >liss=lis.stream()
                .collect(Collectors.partitioningBy(x->x%2==0));
        System.out.println(liss);

        Map<Integer,List<String>> mp=list11.stream()

                .collect(Collectors.groupingBy(x->x.length(),Collectors.mapping(x->x.toUpperCase(),Collectors.toList())));
        System.out.println(mp);
        //delimiter/joining
        String result=list11.stream()
                .collect(Collectors.joining("-"));
        System.out.println(result);
        }



}

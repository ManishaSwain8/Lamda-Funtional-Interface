import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComapretorComaprable {
//for way one add this- implements Comparable<Student>
    public static class Student {
        private Integer roll;
        private String name;
        private Integer mark;

        public Student(Integer roll,String name,Integer mark){
            this.roll=roll;
            this.name=name;
            this.mark=mark;
        }
        //way1
        /*public int compareTo(Student s){
             return s.mark-this.mark; //descending
        }*/

    }
    //way 2
    /*static class SortByName implements Comparator<Student>{
        @Override
        public int compare(Student s1,Student s2){
            return(s1.name.compareTo(s2.name));
        }

    }
    static class SortByMark implements Comparator<Student>{
        @Override
        public int compare(Student s1,Student s2){
            return(s1.mark.compareTo(s2.mark));
        }

    }
    static class SortByroll implements Comparator<Student>{
        @Override
        public int compare(Student s1,Student s2){
            return(s1.roll.compareTo(s2.roll));
        }

    }
*/

    public static void main(String []args){
        List<Student> list=new ArrayList<>();
        Student stu=new Student(1,"Ujumi",3);
        list.add(stu);
        list.add(new Student(2,"hyjax",70));
        list.add(new Student(8,"Kyomi",80));

        //way2
        //Comparator<Student> c1=new SortByMark();
        //Comparator<Student> c2=new SortByroll();
        //Comparator<Student> c3=new SortByName();

        ///Collections.sort(list,c3);

        Collections.sort(list,(s1,s2)->(s1.mark-s2.mark));
        //to print list
        for(Student s:list){
            System.out.println(s.name+","+s.roll+","+s.mark);
        }

    }
}

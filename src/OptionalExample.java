import java.util.Optional;

public class OptionalExample {
    public static void main(String arg[]){
        String name=null;
        //System.out.print(name.length());

        Optional<String> s1=Optional.of("manto moon"); //add
        Optional<String> s2=Optional.ofNullable(null); //if want both null and value
        Optional<String> s3=Optional.empty(); //if sure value will be null
        //cannot print s1,2,3 using system.out.print
        //use get
        s1.get(); //if null found it would give exceprion nosuchelemet , so its not recoomeded to use directly
        System.out.println(s1.get());
        //----------------

        Optional<String> s=example();

        //System.out.println(s.get());

        /*if(s.isPresent()){
            System.out.print(s);
        }*/
        //s.ifPresent(System.out::print);

        //System.out.print(s.orElse("unknown"));

        //System.out.print(s.orElseGet(()->"unknown")); //if value is there then it will not exexute further like sort circute

        //System.out.print(s.orElseThrow());

        //s.ifPresentOrElse(System.out::println,()->{System.out.println("unkown");});


        //optional i
        /*User user=getUser();
        if(user!=null){
            Address address=user.address;
            if(address!=null){
                String city=address.city;
                if(city!=null){
                    System.out.println(city);
                }
            }
        }*/
        Optional<User> u= getUser();
        u.map(x->x.address)
                .map(y->y.city)
                .ifPresent(System.out::println);

    }
    public static Optional<String> example(){
        //return Optional.of("hi");
        return Optional.empty();

    }

    //optional i
    public static Optional<User> getUser(){
        Address address=new Address();
        address.city="delhi";

        User user=new User();
        user.address=address;
        return Optional.of(user);
    }
}
 class User{
    public Address address;
}

 class Address{
    String city;
}

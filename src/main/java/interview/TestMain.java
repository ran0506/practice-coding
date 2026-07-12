package interview;

//Create a list of integers, filter list with even number
//multiply by 3
//Finally give sum of those -> all by Java stream API


//Implement the method int result(int a, int b, Method operation) -> such that ->
//result(3,4,sum) = 7
//result(3,4,mul) = 12

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class TestMain {
    public static void main(String[] args) {

        System.out.println(null == null);

        Optional<String> optionalStr = Optional.ofNullable(null);

        String whoAreYou = """
                Hi,
                    My Name is %s .
                    I live in %s .
                    I am working as %s.
                    Nice to meet you , Sir !
                """.formatted("Randhir Singh","Noida","Lead Technology in IRIS Software");
        System.out.println(whoAreYou);

        Method add = (x, y) -> x+y ;
        Method multiply = (x, y) -> x*y ;

        System.out.println(add.operation(3,4));
        System.out.println(multiply.operation(3,4));

        System.out.println();

    }

}

@FunctionalInterface
interface  Method {
    int operation(int x , int y );
}


class  AbstractMethod {
    int result(int x, int y, Method operation){
        return operation.operation(x,y);
    }
}

class Add extends AbstractMethod {
    @Override
    int result(int x, int y, Method operation) {
        return x+y;
    }
}

class Multiply extends AbstractMethod {
    @Override
    int result(int x, int y, Method operation) {
        return x*y;
    }
}


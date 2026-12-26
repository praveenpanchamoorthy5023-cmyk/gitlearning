import java.io.*;
abstract class One{
abstract public void add(int a,int b);
}
class Two extends One{
int c;
public void add(int a,int b){
c = a+b ;
System.out.println(c);
}

}

class Abstract{
public static void main(String[] args){
One t1 = new Two();
t1.add(10,20);
}
}
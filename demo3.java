import java.io.*;//no parameter no return type

class student
{
   public void add()
   {
     int a=10;
     if(a%2!=0)
     {
        System.out.println("Odd");
     }
     else
     {
        System.out.println("Even");
     }
   }
}
class demo3
{
  public static void main(String []args)
  {
    student s1=new student();
    s1.add();
  }
}
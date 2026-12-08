import java.io.*;//with parameter no return type

class student
{
   public String add(int a)
   {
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
class demo1
{
  public static void main(String []args)
  {
    student s1=new student();
    s1.add(10);
  }
}

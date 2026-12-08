import java.io.*;//no parameter with return type

class student
{
   public String add()
   {
     int a=10;
     if(a%2!=0)
     {
        return("Odd");
     }
     else
     {
        return("Even");
     }
   }
}
class demo2
{
  public static void main(String []args)
  {
    student s1=new student();
    String result=s1.add();
    System.out.println(result);
  }
}
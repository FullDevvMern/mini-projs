import java.util.*;
class erp
{
    public static void main (String args[])
    {
        System.out.println(welcome to erp");
        int pre=0,abs=0,total=0;
        Scanner k=new Scanner(System.in);
        String name[]=new String[10];
        String roll[]=new String[10];
        String up="";
        for(int i=0;i<10;i++)
    {  
        System.out.println("enter the student name");
        name[i]=k.nextLine();
    }
        System.out.println("enter p for present and enter a for abzent");
        for(int i=0;i<10;i++)
    {
        roll[i]=k.next();
    }
        for(inti=0;i<10;i++)
    {
        total=total+1;
        if(roll[i].equals("p"))
        {
            pre=pre+1;
        }
        else if(roll[i].equals("a"))
        {
            abs=abs+1;
        }
            System.out.println("total number of students"+total);
            System.out.println("number of present students"+pre);
            System.out.println("number of abzent students"+abs);
            System.out.println("want to up)
    }
}
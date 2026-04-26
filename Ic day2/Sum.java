import java.util.Scanner;
public class Sum
{
    public static void main(String args[]){
Scanner sc=new Scanner(System.in);
String line=sc.nextLine();
int sum=0;
String[]parts=line.split(regex:",");
int n=parts.length;
int sum=0;
int[] arr=new int[n];
int index=0;
for(String i:parts){
    i=i.trim();
    arr[index]=Integer.parseInt(i);
    index++;
}
for(int j=0;j<arr.length;j++)
{
    sum=sum+arr[i];
}
System.out.println(Arrays.toString(arr));
System.out.println(sum);
Arrays.sort(arr);
int z=arr.length-1;
System.out.println()
sc.close();
    }
    }

import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
	Scanner sc=new Scanner(System.in);
	int t=sc.nextInt();
	while(t-- > 0){
	    int dsa1=sc.nextInt();
	    int toc1=sc.nextInt();
	    int dm1=sc.nextInt();
	    
	    int dsa2=sc.nextInt();
	    int toc2=sc.nextInt();
	    int dm2=sc.nextInt();
	    
	    int d1=dsa1+toc1+dm1;
	    int s1=dsa2+toc2+dm2;
	    
	    if(d1 != s1){
	        if(d1 > s1){
	            System.out.println("Dragon");
	        }else{
	            System.out.println("Sloth");
	        }
	    }else if(dsa1 != dsa2){
	        if(dsa1 > dsa2){
	            System.out.println("Dragon");
	        }else{
	            System.out.println("Sloth");
	        }
	    }else if(toc1 != toc2){
	        if(toc1 > toc2){
	            System.out.println("Dragon");
	        }else{
	            System.out.println("Sloth");
	        }
	    }else{
	        System.out.println("Tie");
	    }
	}

	}
}

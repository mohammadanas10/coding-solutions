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
	    int n=sc.nextInt();
	    int[] p=new int[2*n];
	    
	    for(int i=0;i<2*n;i++){
	        p[i]=sc.nextInt();
	    }
	    Arrays.sort(p);
	    boolean isValid=true;
	    
	    for(int i=0;i<2*n-2;i++){
	        
	        if(p[i]==p[i+2]){
	            isValid=false;
	            break;
	        }
	    }
	    if(isValid){
	        System.out.println("Yes");
	        
	    }else{
	        System.out.println("No");
	    }
	}

	}
}

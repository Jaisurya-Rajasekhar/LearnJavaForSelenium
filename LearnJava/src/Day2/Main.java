package Day2;
import java.util.*;



public class Main {

	public static void main(String[] args) {
		//declare
		
		//Approach 1
		int []a=new int[5];
		
		//add value
		a[0]=1;
		a[1]=2;
		a[2]=3;
		a[3]=4;
		a[4]=5;
//		for(int i=0;i<a.length;i++) {
//			System.out.println(a[i]);
//		} 
		
//		for (int z:a) {
//			System.out.println(z);
//		}
		
//		System.out.println(Arrays.toString(a));
		//Approach 2
		
		int b[]= {1,2,4,5};
//		for(int i=0;i<a.length;i++) {
//		System.out.println(a[i]);
//	} 
	
//	for (int z:a) {
//		System.out.println(z);
//	}
	
//	System.out.println(Arrays.toString(a));
		
		//length
//		System.out.println(a.length);
		
		//Read single value
		
		System.out.println(b[2]);
		
		//Print Mutiple values
		
//		for(int i=0;i<a.length;i++) {
//		System.out.println(a[i]);
//	} 
	
//	for (int z:a) {
//		System.out.println(z);
//	}
	
//	System.out.println(Arrays.toString(a));
		
		//2-D array
		
		int c[][]=new int[3][2];
		
		//Approach 1
		c[0][0]=1;
		c[0][1]=2;
		c[1][0]=3;
		c[1][1]=4;
		c[2][0]=5;
		c[2][1]=6;
		
		//length
		int len=c.length;
		int len2=c[0].length;
		System.out.println("row"+ len + "and" + "column"+len2);
		
		//Print
		
//		for(int row=0;row<c.length;row++) {
//			for (int col=0;col<c[0].length;col++) {
//				System.out.print(c[row][col]+" ");
//			}
//			System.out.println();
//		}
		
//		for(int arr[]:c) {
//			for (int m:arr) {
//				System.out.print(m+ " ");
//			}
//			System.out.println();
//		}
		
		System.out.println(Arrays.deepToString(c));
		
		//Approach 2
		
//		int q[][]= {{1,2},{3,4},{5,6}};
		
		System.out.println(c[2][1]);
		
		
		//Object
		Object i[]= {1,1.2,'A',"Str",true};
		
		for(Object n:i) {
			System.out.println(n);
		}
		

	}

}

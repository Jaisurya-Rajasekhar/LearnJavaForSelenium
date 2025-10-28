package Day2;

import java.util.Arrays;

public class problem {

	public static void main(String[] args) {
		//linear search
		
//		int a[]= {1,2,3,56,78};
//		
//		int target=56;
//		
//		for(int i=0;i<a.length;i++) {
//			if(a[i]==target) {
//				System.out.println("Target Found: "+ a[i]);
//			}
//		}

		//Freq finder
//		int b[]= {1,1,4,5,1,7,8};
//		int freq=5;
//		int count=0;
//		
//		for (int i=0;i<b.length;i++) {
//			if(freq==b[i]) {
//				count++;
//			}
//		}
//		System.out.println(count);
//
		
		
	//sorting  --> before starting this solve swap of two numbers
		int c[]= {56,1,45,2,10}; //1,2,10,45,56 
		
//		Arrays.sort(c);
//		System.out.println(Arrays.toString(c));
		
		for (int i=0;i<c.length;i++) {
			for (int j=i+1;j<c.length;j++) {
				if(c[i]>c[j]) {
					int temp=c[i];
					c[i]=c[j];
					c[j]=temp;
					System.out.println(c[i]+" "+c[j]);
				}
			}
		}
		System.out.println(Arrays.toString(c));
		
		
//		temp =56;
//		0=1
//		1=56
//		
//		1,56,45,2,10  i=56, j=45
//		
//		1, 45 ,56,2,10
//		1,45,2,56,10
//		1,45,2,10,56
//		
		
		
		
		
		
	
	}

}
